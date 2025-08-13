<script setup>
import { ref, onMounted, nextTick, reactive } from 'vue'

const API_BASE = 'http://localhost:8080/api/ai'
const input = ref('')
const messages = ref([])
const loading = ref(false)
const chatContainer = ref(null)

function scrollToBottom() {
  nextTick(() => {
    if (chatContainer.value) {
      chatContainer.value.scrollTop = chatContainer.value.scrollHeight
    }
  })
}

function sendMessage() {
  if (!input.value.trim()) return
  const prompt = `你应该使用 Windows 支持的命令来完成任务。${input.value}`
  const userMsg = { role: 'user', content: input.value }
  messages.value.push(userMsg)
  loading.value = true
  input.value = ''
  // 用 reactive 创建响应式对象
  const aiMsg = reactive({ role: 'ai', content: '' })
  messages.value.push(aiMsg)
  scrollToBottom()
  const eventSource = new EventSource(`${API_BASE}/chat?message=${encodeURIComponent(prompt)}`)
  eventSource.onmessage = (event) => {
    console.log('收到', event.data)
    aiMsg.content += event.data
    scrollToBottom()
  }
  eventSource.onerror = () => {
    loading.value = false
    eventSource.close()
  }
}

onMounted(() => {
  scrollToBottom()
})
</script>

<template>
  <div class="chat-app">
    <div class="chat-container" ref="chatContainer">
      <div v-for="(msg, idx) in messages" :key="idx" :class="['chat-message', msg.role]">
        <div class="avatar">{{ msg.role === 'user' ? '👤' : '🤖' }}</div>
        <div class="bubble">
          <div v-if="msg.role === 'user'">{{ msg.content }}</div>
          <div v-else>{{ msg.content }}</div>
        </div>
      </div>
    </div>
    <div class="input-area">
      <input
        v-model="input"
        @keyup.enter="sendMessage"
        :disabled="loading"
        placeholder="请输入你的编程问题..."
      />
      <button @click="sendMessage" :disabled="loading || !input.trim()">发送</button>
    </div>
  </div>
</template>

<style scoped>
.chat-app {
  display: flex;
  flex-direction: column;
  height: 100vh;
  background: #f5f6fa;
}
.chat-container {
  flex: 1;
  overflow-y: auto;
  padding: 24px 0 12px 0;
  display: flex;
  flex-direction: column;
  gap: 16px;
}
.chat-message {
  display: flex;
  align-items: flex-end;
  max-width: 80%;
}
.chat-message.user {
  flex-direction: row;
  align-self: flex-start;
}
.chat-message.ai {
  flex-direction: row-reverse;
  align-self: flex-end;
}
.avatar {
  width: 36px;
  height: 36px;
  background: #fff;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 20px;
  margin: 0 8px;
  box-shadow: 0 2px 8px #e0e0e0;
}
.bubble {
  background: #fff;
  border-radius: 12px;
  padding: 12px 16px;
  font-size: 16px;
  box-shadow: 0 2px 8px #e0e0e0;
  word-break: break-word;
  max-width: 100%;
}
.chat-message.ai .bubble {
  background: #e6f7ff;
}
.input-area {
  display: flex;
  padding: 16px;
  background: #fff;
  border-top: 1px solid #eee;
}
.input-area input {
  flex: 1;
  padding: 10px 14px;
  border: 1px solid #ddd;
  border-radius: 8px;
  font-size: 16px;
  outline: none;
  margin-right: 12px;
}
.input-area button {
  padding: 10px 24px;
  border: none;
  border-radius: 8px;
  background: #1677ff;
  color: #fff;
  font-size: 16px;
  cursor: pointer;
  transition: background 0.2s;
}
.input-area button:disabled {
  background: #b3d1ff;
  cursor: not-allowed;
}
</style>

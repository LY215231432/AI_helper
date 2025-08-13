package com.example.aicodehelper.ly.aicodehelper.ai.rag;
// LangChain4j 的 Document
import dev.langchain4j.data.document.Document;


import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;
import dev.langchain4j.data.document.splitter.DocumentByParagraphSplitter;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * 加载rag
 */
@Configuration
public class RagConfig {
    @Resource
    private EmbeddingModel qwenEmbeddingModel;
    @Resource
    private EmbeddingStore<TextSegment> EmbeddingStore;
    @Bean
    public ContentRetriever contentRetriever(EmbeddingStore<TextSegment> embeddingStore) {
        //RAG
        //1.加载文档
        List<Document> documents=FileSystemDocumentLoader.loadDocuments("src/main/resources/doc");
        //2.文档分割，按段落分割，最多1000字符，每次最多重叠200字符
        DocumentByParagraphSplitter documentByParagraphSplitter=new DocumentByParagraphSplitter(1000,200);
        //3.自定义文件加载器
        EmbeddingStoreIngestor ingestor=EmbeddingStoreIngestor.builder()
                .documentSplitter(documentByParagraphSplitter)
                // 为了提高文档质量，为每个切割后的文档碎片，TextSegment添加文档名称作为元信息
                .textSegmentTransformer(textSegment ->
                    TextSegment.from(textSegment.metadata().getString("filename")+"\n"+textSegment.text(),textSegment.metadata()))
                .embeddingModel(qwenEmbeddingModel)
                .embeddingStore(EmbeddingStore)
                .build();
        //加载文档
        ingestor.ingest(documents);
        //自定义向量模型
        EmbeddingStoreContentRetriever contentRetriever=EmbeddingStoreContentRetriever.builder()
                .embeddingStore(embeddingStore)
                .embeddingModel(qwenEmbeddingModel)
                .maxResults(5)
                .minScore(0.75)
                .build();
        return contentRetriever;
    }
}

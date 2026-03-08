package com.sap.demo;

import com.sap.cds.ql.Upsert;
import com.sap.cds.services.persistence.PersistenceService;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class BatchConfig {

    @Bean
    public FlatFileItemReader<BookText> reader() {
        return new FlatFileItemReaderBuilder<BookText>()
                .name("bookReader")
                .resource(new FileSystemResource("../db/data/demo-Books_texts.csv"))
                // .linesToSkip(1) // 跳过第一行的列名
                .delimited()
                .names("ID", "locale", "title", "descr")
                .targetType(BookText.class)
                .build();
    }

    @Bean
    public ItemWriter<BookText> writer(PersistenceService db) {
        return items -> {
            for (BookText item : items) {
                Map<String, Object> data = new HashMap<>();
                data.put("ID", item.id); // 注意这里改用 public 字段或手动写 getter
                data.put("locale", item.locale);
                data.put("title", item.title);
                data.put("descr", item.descr);
                db.run(Upsert.into("demo.Books_texts").entry(data));
            }
        };
    }

    @Bean
    public Step importStep(JobRepository jobRepository, PlatformTransactionManager transactionManager, 
                          FlatFileItemReader<BookText> reader, ItemWriter<BookText> writer) {
        return new StepBuilder("importStep", jobRepository)
                .<BookText, BookText>chunk(10, transactionManager)
                .reader(reader)
                .writer(writer)
                .build();
    }

    @Bean
    public Job importJob(JobRepository jobRepository, Step importStep) {
        return new JobBuilder("importBooksJob", jobRepository)
                .start(importStep)
                .build();
    }
}
package customer.my_cap_app.batch;

import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import org.springframework.beans.factory.annotation.Qualifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
public class BookBatchScheduler {

    private static final Logger logger = LoggerFactory.getLogger(BookBatchScheduler.class);

    @Autowired
    private JobLauncher jobLauncher;

/**
     * 关键点：
     * 1. 变量名 myJob 必须与 BatchConfig 中的 @Bean 方法名一致。
     * 2. 或者使用 @Qualifier("myJob") 显式指定，防止项目中有多个 Job Bean 时报错。
     */
    @Autowired
    @Qualifier("myJob") 
    private Job myJob;

    // 示例：每 5 分钟执行一次
    // Cron 格式: 秒 分 时 天 月 周
    @Scheduled(cron = "0 0/5 * * * ?")
    public void runMonthlyJob() {
        try {
            System.out.println("--- 定时 Batch 任务开始执行 ---");
            // 必须添加唯一参数，否则 Spring Batch 会因为 Instance Already Exists 拒绝第二次执行
            JobParameters params = new JobParametersBuilder()
                    .addLong("time", System.currentTimeMillis())
                    .toJobParameters();
            
            // 注意：你需要定义一个名为 'myJob' 的 Bean，或者这里先打印日志测试
            jobLauncher.run(myJob, params); 
            
            logger.info(">>> 定时任务提交成功");
        } catch (Exception e) {
            logger.error(">>> 定时任务执行失败: {}", e.getMessage());
            e.printStackTrace();
        }
    }
}
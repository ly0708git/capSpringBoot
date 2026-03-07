package customer.my_cap_app.handler;

import com.sap.cds.services.handler.EventHandler;
import com.sap.cds.services.handler.annotations.On;
import com.sap.cds.services.handler.annotations.ServiceName;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.batch.core.JobParameters;
import org.springframework.batch.core.JobParametersBuilder;
import org.springframework.batch.core.launch.JobLauncher;
import cds.gen.adminservice.AdminService_;
import cds.gen.adminservice.TriggerBatchContext;

@Component
@ServiceName(AdminService_.CDS_NAME)
public class AdminServiceHandler implements EventHandler {

    @Autowired
    private JobLauncher jobLauncher;

    @On(event = "triggerBatch")
    public void onTriggerBatch(TriggerBatchContext context) {
        try {
            JobParameters params = new JobParametersBuilder()
                    .addString("triggerBy", "Manual_Post_Request")
                    .addLong("time", System.currentTimeMillis())
                    .toJobParameters();

            // 执行任务
            System.out.println("--- 收到 POST 请求，手动触发 Batch ---");
            //jobLauncher.run(myJob, params);

            context.setResult("Batch Job 成功启动");
        } catch (Exception e) {
            context.getMessages().error("启动失败: " + e.getMessage());
        }
    }
}
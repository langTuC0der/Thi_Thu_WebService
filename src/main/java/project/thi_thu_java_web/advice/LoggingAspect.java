package project.thi_thu_java_web.advice;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    // Định vị Pointcut vào mọi method Thêm mới (create) hoặc Cập nhật (update) trong lớp Service
    @Pointcut("execution(* project.thi_thu_java_web.service.impl.MedicationServiceImpl.create(..)) || " +
            "execution(* project.thi_thu_java_web.service.impl.MedicationServiceImpl.update*(..))")
    public void medicationWriteMethods() {}

    // Advice tự động kích hoạt trước khi phương thức chạy nhằm ghi log Method Name ra Console
    @Before("medicationWriteMethods()")
    public void logBeforeMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        logger.info(">>> AOP LOG: Có luồng dữ liệu chuẩn bị gọi vào hệ thống tại Method: {}()", methodName);
    }
}

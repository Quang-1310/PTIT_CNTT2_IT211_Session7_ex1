package ra.edu.ptit_cntt2_it211_session7_ex1.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class TransactionAspect {
    @Around("execution(* ra.edu.ptit_cntt2_it211_session7_ex1.service.*.*(..))")
    public Object aroundProcess(ProceedingJoinPoint pjp) throws Throwable {
        Long startTime = System.currentTimeMillis();
        Object object = pjp.proceed();
        Long endTime = System.currentTimeMillis();
        System.out.println("LOG: processPayment chạy trong " + (endTime - startTime) + "ms");
        return object;
    }
}

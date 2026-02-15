package com.example.demo.anno;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import com.example.demo.validation.StateValidation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target({FIELD})
@Retention(RUNTIME)
@Documented
@Constraint(validatedBy = {StateValidation.class})
public @interface State {
    //提供校验失败后的提示信息
    String message() default "state参数只能是已发布或者草稿";
    //指定该校验注解应用在哪些校验组上
	Class<?>[] groups() default { };
    //指定该校验注解的有效负载
	Class<? extends Payload>[] payload() default { };

}

package com.RealMadrid.Futbol.Config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.RealMadrid.Futbol.Filter.JwtValidationFilter;

@Configuration
public class FilterConfig {
    
    @Bean
    public FilterRegistrationBean<JwtValidationFilter> disableDefaultRegistration(JwtValidationFilter filter) {
        FilterRegistrationBean<JwtValidationFilter> registrationBean = new FilterRegistrationBean<>(filter);
        registrationBean.setEnabled(false);
        return registrationBean;
    }

    @Bean
    public FilterRegistrationBean<JwtValidationFilter> customJwtFilter(JwtValidationFilter filter) {
        FilterRegistrationBean<JwtValidationFilter> registrationBean = new FilterRegistrationBean<>(filter);
        registrationBean.setFilter(filter);
        // Solo protege estos endpoints, auth queda público
        registrationBean.addUrlPatterns("/api/trainings/*");
        registrationBean.setOrder(1);
        return registrationBean;
    }
}

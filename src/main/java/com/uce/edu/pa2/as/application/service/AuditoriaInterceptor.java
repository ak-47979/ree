package com.uce.edu.pa2.as.application.service;

import java.time.LocalDateTime;
import java.util.Arrays;

import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
@Auditable
@Interceptor
public class AuditoriaInterceptor {


    @Inject
    private AuditableService auditoriaService;


    @AroundInvoke
    public Object auditar(InvocationContext context) throws Exception {

        long inicio = System.currentTimeMillis();
        String clase = context.getTarget().getClass().getSimpleName();
        String metodo = context.getMethod().getName();
        String parametros = Arrays.toString(context.getParameters());
        String estado = "EXITOSO";

        try {
            Object resultado = context.proceed();
            return resultado;

        } catch (Exception e) {
            estado = "FALLIDO";
            throw e;
        } finally {
            long fin = System.currentTimeMillis();

            auditoriaService.guardar(clase,metodo,parametros,LocalDateTime.now(),fin - inicio,estado);
        }
    }
}
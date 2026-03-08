package com.github.ulwx.aka.dbutils.springboot.resttemplate;

import org.apache.hc.client5.http.config.RequestConfig;
import org.apache.hc.client5.http.protocol.HttpClientContext;
import org.apache.hc.core5.http.protocol.HttpContext;
import org.springframework.http.HttpMethod;

import java.net.URI;
import java.util.concurrent.TimeUnit;
import java.util.function.BiFunction;

public class HttpContextFactory implements BiFunction<HttpMethod, URI, HttpContext> {
    @Override
    public HttpContext apply(HttpMethod httpMethod, URI uri) {
        AkaRestContext.TimeOut timeOut=AkaRestContext.getTimeout();
        if (timeOut!=null) {
            RequestConfig requestConfig=RequestConfig.custom()
                     .setResponseTimeout(timeOut.getSocketTimeout(), TimeUnit.SECONDS).
                    setConnectionRequestTimeout(timeOut.getConnectTimeout(), TimeUnit.SECONDS).
                    setConnectTimeout(timeOut.getConnectTimeout(), TimeUnit.SECONDS).build();
            HttpContext context = HttpClientContext.create();
            context.setAttribute(HttpClientContext.REQUEST_CONFIG, requestConfig);
            return context;
        }
        return null;
    }
}

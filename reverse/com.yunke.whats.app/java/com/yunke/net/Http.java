package com.yunke.net;
public class Http {
    private retrofit2.Retrofit mRetrofit;
    private Object mService;

    public Http()
    {
        return;
    }

    private Object createService(Class p2)
    {
        if (this.mRetrofit == null) {
            this.mRetrofit = com.yunke.net.Http.getRetrofit();
        }
        return this.mRetrofit.create(p2);
    }

    private static retrofit2.Retrofit getRetrofit()
    {
        return new retrofit2.Retrofit$Builder().baseUrl(com.yunke.net.YunkeNet.getInstance().getmHost()).addConverterFactory(retrofit2.converter.gson.GsonConverterFactory.create()).client(new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(20, java.util.concurrent.TimeUnit.SECONDS).readTimeout(20, java.util.concurrent.TimeUnit.SECONDS).writeTimeout(20, java.util.concurrent.TimeUnit.SECONDS).addInterceptor(com.yunke.net.YunkeNet.getInstance().getmInterceptor()).addInterceptor(new okhttp3.logging.HttpLoggingInterceptor(new com.yunke.net.Http$1()).setLevel(okhttp3.logging.HttpLoggingInterceptor$Level.BODY)).build()).build();
    }

    public Object with(Class p2)
    {
        if (this.mService == null) {
            this.mService = this.createService(p2);
        }
        return this.mService;
    }
}

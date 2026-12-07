package com.yunke.whats4b.net;
public class H {
    private static com.yunke.whats4b.net.HttpService httpService;

    private H()
    {
        return;
    }

    public static com.yunke.whats4b.net.HttpService with()
    {
        if (com.yunke.whats4b.net.H.httpService == null) {
            com.yunke.whats4b.net.H.httpService = ((com.yunke.whats4b.net.HttpService) new com.yunke.net.Http().with(com.yunke.whats4b.net.HttpService));
        }
        return com.yunke.whats4b.net.H.httpService;
    }
}

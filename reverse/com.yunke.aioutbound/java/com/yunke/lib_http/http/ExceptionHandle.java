package com.yunke.lib_http.http;
public final class ExceptionHandle {
    public static final com.yunke.lib_http.http.ExceptionHandle INSTANCE;

    static ExceptionHandle()
    {
        com.yunke.lib_http.http.ExceptionHandle.INSTANCE = new com.yunke.lib_http.http.ExceptionHandle();
        return;
    }

    private ExceptionHandle()
    {
        return;
    }

    public final com.yunke.lib_http.bean.ApiException handleException(Throwable p2)
    {
        if (p2 == null) {
            com.yunke.lib_http.bean.ApiException v1_0 = new com.yunke.lib_http.bean.ApiException;
            v1_0(com.yunke.lib_http.bean.Error.UNKNOWN, p2);
            return v1_0;
        } else {
            if (!(p2 instanceof retrofit2.HttpException)) {
                if ((!(p2 instanceof com.google.gson.JsonParseException)) && ((!(p2 instanceof org.json.JSONException)) && ((!(p2 instanceof android.net.ParseException)) && (!(p2 instanceof com.google.gson.stream.MalformedJsonException))))) {
                    if (!(p2 instanceof java.net.ConnectException)) {
                        if (!(p2 instanceof javax.net.ssl.SSLException)) {
                            if (!(p2 instanceof org.apache.http.conn.ConnectTimeoutException)) {
                                if (!(p2 instanceof java.net.SocketTimeoutException)) {
                                    if (!(p2 instanceof java.net.UnknownHostException)) {
                                        if (!(p2 instanceof com.yunke.lib_http.bean.ApiException)) {
                                            com.yunke.lib_http.bean.ApiException v1_9 = new com.yunke.lib_http.bean.ApiException;
                                            v1_9(com.yunke.lib_http.bean.Error.UNKNOWN, p2);
                                            return v1_9;
                                        } else {
                                            return ((com.yunke.lib_http.bean.ApiException) p2);
                                        }
                                    } else {
                                        com.yunke.lib_http.bean.ApiException v1_10 = new com.yunke.lib_http.bean.ApiException;
                                        v1_10(com.yunke.lib_http.bean.Error.NETWORK_ERROR, p2);
                                        return v1_10;
                                    }
                                } else {
                                    com.yunke.lib_http.bean.ApiException v1_11 = new com.yunke.lib_http.bean.ApiException;
                                    v1_11(com.yunke.lib_http.bean.Error.TIMEOUT_ERROR, p2);
                                    return v1_11;
                                }
                            } else {
                                com.yunke.lib_http.bean.ApiException v1_12 = new com.yunke.lib_http.bean.ApiException;
                                v1_12(com.yunke.lib_http.bean.Error.TIMEOUT_ERROR, p2);
                                return v1_12;
                            }
                        } else {
                            com.yunke.lib_http.bean.ApiException v1_13 = new com.yunke.lib_http.bean.ApiException;
                            v1_13(com.yunke.lib_http.bean.Error.SSL_ERROR, p2);
                            return v1_13;
                        }
                    } else {
                        com.yunke.lib_http.bean.ApiException v1_14 = new com.yunke.lib_http.bean.ApiException;
                        v1_14(com.yunke.lib_http.bean.Error.NETWORK_ERROR, p2);
                        return v1_14;
                    }
                } else {
                    com.yunke.lib_http.bean.ApiException v1_16 = new com.yunke.lib_http.bean.ApiException;
                    v1_16(com.yunke.lib_http.bean.Error.PARSE_ERROR, p2);
                    return v1_16;
                }
            } else {
                com.yunke.lib_http.bean.ApiException v1_17 = new com.yunke.lib_http.bean.ApiException;
                v1_17(com.yunke.lib_http.bean.Error.NETWORK_ERROR, p2);
                return v1_17;
            }
        }
    }
}

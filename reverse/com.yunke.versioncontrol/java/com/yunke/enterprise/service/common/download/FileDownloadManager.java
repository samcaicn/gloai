package com.yunke.enterprise.service.common.download;
public class FileDownloadManager {
    private static final int BUFFER_SIZE = 8192;
    private static final int DEFAULT_CONNECT_TIMEOUT_MS = 15000;
    private static final int DEFAULT_READ_TIMEOUT_MS = 20000;
    private final int connectTimeoutMs;
    private final int readTimeoutMs;

    public FileDownloadManager()
    {
        this(15000, 20000);
        return;
    }

    public FileDownloadManager(int p1, int p2)
    {
        this.connectTimeoutMs = p1;
        this.readTimeoutMs = p2;
        return;
    }

    private static void closeQuietly(java.io.Closeable p0)
    {
        try {
            if (p0 != null) {
                p0.close();
            }
        } catch (Throwable) {
        }
        return;
    }

    private static void fallbackCopy(java.io.File p3, java.io.File p4)
    {
        int v0_0 = 0;
        try {
            java.io.FileInputStream v1_1 = new java.io.FileInputStream(p3);
            try {
                int v3_1 = new java.io.FileOutputStream(p4);
            } catch (java.io.FileDescriptor v4_3) {
                v3_1 = 0;
                v0_0 = v1_1;
                com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v0_0);
                com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v3_1);
                throw v4_3;
            }
            java.io.FileDescriptor v4_1 = new byte[8192];
            while(true) {
                int v0_1 = v1_1.read(v4_1);
                if (v0_1 <= 0) {
                    break;
                }
                v3_1.write(v4_1, 0, v0_1);
            }
            v3_1.getFD().sync();
            com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v1_1);
            com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v3_1);
            return;
        } catch (java.io.FileDescriptor v4_3) {
            v3_1 = 0;
        }
    }

    public boolean downloadSync(String p20, java.io.File p21, com.yunke.enterprise.service.common.download.FileDownloadManager$DownloadListener p22, java.util.concurrent.atomic.AtomicBoolean p23)
    {
        if ((p20 != null) && (!p20.isEmpty())) {
            if (p21 != null) {
                if ((p21.getParentFile() != null) && (!p21.getParentFile().exists())) {
                    p21.getParentFile().mkdirs();
                }
                long v11;
                long v8_4 = p21.getParentFile();
                long v9_4 = new StringBuilder();
                v9_4.append(p21.getName());
                v9_4.append(".download");
                String v7_7 = new java.io.File(v8_4, v9_4.toString());
                long v9_2 = 0;
                if (!v7_7.exists()) {
                    v11 = 0;
                } else {
                    v11 = v7_7.length();
                }
                try {
                    int v13_0 = ((java.net.HttpURLConnection) new java.net.URL(p20).openConnection());
                    try {
                        v13_0.setConnectTimeout(this.connectTimeoutMs);
                        v13_0.setReadTimeout(this.readTimeoutMs);
                        v13_0.setUseCaches(0);
                        int v0_21 = v11 cmp 0;
                        try {
                            if (v0_21 > 0) {
                                java.io.RandomAccessFile v15_3 = new StringBuilder("bytes=");
                                v15_3.append(v11);
                                v15_3.append("-");
                                v13_0.setRequestProperty("Range", v15_3.toString());
                            }
                        } catch (int v0_2) {
                            long v8_1 = v13_0;
                            java.io.InputStream v14_0 = 0;
                            int v16_0 = 0;
                            if (p22 != null) {
                                try {
                                    p22.onError(v0_2);
                                } catch (int v0_1) {
                                    v13_0 = v8_1;
                                    long v8_0 = v16_0;
                                    com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v8_0);
                                    com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v14_0);
                                    if (v13_0 != 0) {
                                        v13_0.disconnect();
                                    }
                                    throw v0_1;
                                }
                            }
                            com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v16_0);
                            com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v14_0);
                            if (v8_1 != 0) {
                                v8_1.disconnect();
                            }
                            return 0;
                        } catch (int v0_1) {
                            v8_0 = 0;
                            v14_0 = 0;
                        }
                        long v4_2;
                        int v5_3 = v13_0.getResponseCode();
                        if (v5_3 != 200) {
                            if (v5_3 != 206) {
                                v16_0 = 0;
                                String v2_7 = new StringBuilder("Unexpected HTTP response: ");
                                v2_7.append(v5_3);
                                throw new java.io.IOException(v2_7.toString());
                            } else {
                                long v4_1 = v13_0.getContentLengthLong();
                                if (v4_1 < 0) {
                                    v4_2 = -1;
                                } else {
                                    v4_2 = (v4_1 + v11);
                                }
                            }
                        } else {
                            if (v0_21 > 0) {
                                v7_7.delete();
                                v11 = 0;
                            }
                            v4_2 = v13_0.getContentLengthLong();
                        }
                        if (p22 != null) {
                            p22.onStart(v4_2, v11);
                        }
                        v14_0 = v13_0.getInputStream();
                        try {
                            java.io.RandomAccessFile v15_1 = new java.io.RandomAccessFile(v7_7, "rw");
                        } catch (int v0_2) {
                            v16_0 = 0;
                            v8_1 = v13_0;
                        } catch (int v0_1) {
                            v16_0 = 0;
                        }
                        if (v11 <= 0) {
                            v15_1.setLength(0);
                        } else {
                            v15_1.seek(v11);
                        }
                        int v0_6 = new byte[8192];
                        v16_0 = 0;
                        while(true) {
                            long v8_2 = v14_0.read(v0_6);
                            long v17 = v9_2;
                            if (v8_2 == -1) {
                                if (v4_2 >= v17) {
                                    if (v11 != v4_2) {
                                        String v2_1 = new StringBuilder();
                                        v2_1.append("Downloaded size mismatch: ");
                                        v2_1.append(v11);
                                        v2_1.append(" != ");
                                        v2_1.append(v4_2);
                                        throw new java.io.IOException(v2_1.toString());
                                    } else {
                                    }
                                }
                                if (p21.exists()) {
                                    p21.delete();
                                }
                                com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v15_1);
                                try {
                                    com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v14_0);
                                } catch (int v0_2) {
                                } catch (int v0_1) {
                                }
                                if (!v7_7.renameTo(p21)) {
                                    com.yunke.enterprise.service.common.download.FileDownloadManager.fallbackCopy(v7_7, p21);
                                    v7_7.delete();
                                }
                                if (p22 != null) {
                                    p22.onComplete(p21);
                                }
                                com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(0);
                                com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(0);
                                v13_0.disconnect();
                                return 1;
                            } else {
                                if ((p23 != null) && (p23.get())) {
                                    break;
                                }
                                v15_1.write(v0_6, 0, v8_2);
                                v11 += ((long) v8_2);
                                if (p22 != null) {
                                    p22.onProgress(v11, v4_2);
                                }
                                v9_2 = v17;
                            }
                        }
                        if (p22 != null) {
                            p22.onCanceled(v11, v4_2);
                        }
                        com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v15_1);
                        com.yunke.enterprise.service.common.download.FileDownloadManager.closeQuietly(v14_0);
                        v13_0.disconnect();
                        return 0;
                    } catch (int v0_2) {
                        v16_0 = 0;
                        v8_1 = v13_0;
                        v14_0 = v16_0;
                    } catch (int v0_1) {
                        v16_0 = 0;
                        v8_0 = v16_0;
                        v14_0 = v8_0;
                    }
                } catch (int v0_2) {
                    v16_0 = 0;
                    v8_1 = 0;
                    v14_0 = 0;
                } catch (int v0_1) {
                    v8_0 = 0;
                    v13_0 = 0;
                    v14_0 = 0;
                }
            } else {
                if (p22 != null) {
                    p22.onError(new IllegalArgumentException("targetFile is null"));
                }
                return 0;
            }
        } else {
            if (p22 != null) {
                p22.onError(new IllegalArgumentException("url is empty"));
            }
            return 0;
        }
    }

    public boolean downloadSync(String p2, String p3, com.yunke.enterprise.service.common.download.FileDownloadManager$DownloadListener p4, java.util.concurrent.atomic.AtomicBoolean p5)
    {
        return this.downloadSync(p2, new java.io.File(p3), p4, p5);
    }
}

package com.yunke.whats4b;
 class WhatsAppService$7 extends android.os.Handler {
    final synthetic com.yunke.whats4b.WhatsAppService this$0;

    WhatsAppService$7(com.yunke.whats4b.WhatsAppService p1)
    {
        this.this$0 = p1;
        return;
    }

    public void handleMessage(android.os.Message p12)
    {
        if (p12.what != 1) {
            if (p12.what != 7) {
                if (p12.what != 1009) {
                    if (p12.what != 1010) {
                        if (p12.what != 8) {
                            if (p12.what != 1008) {
                                if (p12.what != 616) {
                                    if (p12.what != 210) {
                                        if (p12.what != 213) {
                                            if (p12.what != 1011) {
                                                if (p12.what != 1012) {
                                                    if (p12.what != 1014) {
                                                        if (p12.what != 1015) {
                                                            if (p12.what != 1200) {
                                                                if (p12.what != 1201) {
                                                                    if (p12.what != 1206) {
                                                                        if (p12.what != 1205) {
                                                                            if (p12.what != 8881126) {
                                                                                if (p12.what != 8881127) {
                                                                                    if (p12.what != 8881128) {
                                                                                        if (p12.what != 8881142) {
                                                                                            if (p12.what != 8881129) {
                                                                                                if (p12.what != 8881143) {
                                                                                                    if (p12.what != 8881130) {
                                                                                                        if (p12.what != 8881131) {
                                                                                                            if (p12.what != 8881132) {
                                                                                                                if (p12.what != 8881133) {
                                                                                                                    if (p12.what != 320) {
                                                                                                                        if (p12.what != 317) {
                                                                                                                            if (p12.what != 700) {
                                                                                                                                if (p12.what == 856) {
                                                                                                                                    com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "HANDLE_DESTROY_SERVICE");
                                                                                                                                    this.this$0.onDestroy();
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "CONTINUE_UPLOAD_WHATS_APP_MEDIA");
                                                                                                                                com.yunke.whats4b.WhatsAppService.access$1200(this.this$0).sendEmptyMessage(1);
                                                                                                                                com.yunke.whats4b.WhatsAppService.access$200(this.this$0).sendEmptyMessage(13);
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "got HANDLE_COPY_TIME_UP：");
                                                                                                                            com.yunke.whats4b.WhatsAppService.access$2500(this.this$0);
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        this.this$0.init();
                                                                                                                        com.yunke.whats4b.WhatsAppService.access$000(this.this$0).sendEmptyMessage(8881128);
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "备份WhatsApp多开头像：");
                                                                                                                    com.yunke.whats4b.WhatsAppService.access$2400(this.this$0, 1, "/files/Avatars", 8881133);
                                                                                                                }
                                                                                                            } else {
                                                                                                                com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "备份WhatsApp头像：");
                                                                                                                com.yunke.whats4b.WhatsAppService.access$2400(this.this$0, 0, "/files/Avatars", 8881132);
                                                                                                            }
                                                                                                        } else {
                                                                                                            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "备份WhatsApp多开联系人数据库：");
                                                                                                            com.yunke.whats4b.WhatsAppService.access$2400(this.this$0, 1, "/databases/", 8881131);
                                                                                                        }
                                                                                                    } else {
                                                                                                        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "备份WhatsApp联系人数据库：");
                                                                                                        com.yunke.whats4b.WhatsAppService.access$2400(this.this$0, 0, "/databases/", 8881130);
                                                                                                    }
                                                                                                } else {
                                                                                                    com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "备份多开WhatsApp的用户ID文件1：");
                                                                                                    com.yunke.whats4b.WhatsAppService.access$2400(this.this$0, 1, "/shared_prefs/", 8881143);
                                                                                                }
                                                                                            } else {
                                                                                                com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "备份多开WhatsApp的用户ID文件：");
                                                                                                com.yunke.whats4b.WhatsAppService.access$2400(this.this$0, 1, "/shared_prefs/", 8881129);
                                                                                            }
                                                                                        } else {
                                                                                            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "备份WhatsApp的用户ID文件1：");
                                                                                            com.yunke.whats4b.WhatsAppService.access$2400(this.this$0, 0, "/shared_prefs/", 8881142);
                                                                                        }
                                                                                    } else {
                                                                                        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "备份WhatsApp的用户ID文件：");
                                                                                        com.yunke.whats4b.WhatsAppService.access$2400(this.this$0, 0, "/shared_prefs/", 8881128);
                                                                                    }
                                                                                } else {
                                                                                    com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "备份WhatsApp多开数据库：");
                                                                                    com.yunke.whats4b.WhatsAppService.access$2400(this.this$0, 1, "/databases/", 8881127);
                                                                                }
                                                                            } else {
                                                                                com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "备份WhatsApp数据库：");
                                                                                com.yunke.whats4b.WhatsAppService.access$2400(this.this$0, 0, "/databases/", 8881126);
                                                                            }
                                                                        } else {
                                                                            com.yunke.whats4b.WhatsAppService.access$2302(this.this$0, 0);
                                                                            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "接着上传图片");
                                                                            com.yunke.whats4b.WhatsAppService.access$100(this.this$0).sendEmptyMessage(12);
                                                                        }
                                                                    } else {
                                                                        com.yunke.whats4b.WhatsAppService v12_38 = this.this$0;
                                                                        com.yunke.whats4b.WhatsAppService.access$2302(v12_38, (com.yunke.whats4b.WhatsAppService.access$2300(v12_38) + 1));
                                                                        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("接着上传图片：").append(com.yunke.whats4b.WhatsAppService.access$2300(this.this$0)).toString());
                                                                        if (com.yunke.whats4b.WhatsAppService.access$2300(this.this$0) <= 4) {
                                                                            com.yunke.whats4b.WhatsAppService.access$100(this.this$0).sendEmptyMessage(12);
                                                                        }
                                                                    }
                                                                } else {
                                                                    com.yunke.whats4b.WhatsAppService.access$2102(this.this$0, 0);
                                                                    com.yunke.whats4b.WhatsAppService.access$2202(this.this$0, ((Boolean) p12.obj).booleanValue());
                                                                    com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("继续上传WhatsApp头像数据 hasUploadLoginUserHead:").append(com.yunke.whats4b.WhatsAppService.access$2200(this.this$0)).toString());
                                                                    com.yunke.whats4b.WhatsAppService.access$800(this.this$0).sendEmptyMessage(9);
                                                                }
                                                            } else {
                                                                com.yunke.whats4b.WhatsAppService v12_58 = this.this$0;
                                                                com.yunke.whats4b.WhatsAppService.access$2102(v12_58, (com.yunke.whats4b.WhatsAppService.access$2100(v12_58) + 1));
                                                                com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("接着上传WhatsApp头像数据：").append(com.yunke.whats4b.WhatsAppService.access$2100(this.this$0)).toString());
                                                                if ((1 <= com.yunke.whats4b.WhatsAppService.access$2100(this.this$0)) && (4 >= com.yunke.whats4b.WhatsAppService.access$2100(this.this$0))) {
                                                                    com.yunke.whats4b.WhatsAppService.access$800(this.this$0).sendEmptyMessage(9);
                                                                }
                                                            }
                                                        } else {
                                                            com.yunke.whats4b.WhatsAppService v12_70 = this.this$0;
                                                            com.yunke.whats4b.WhatsAppService.access$2002(v12_70, (com.yunke.whats4b.WhatsAppService.access$2000(v12_70) + 1));
                                                            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("接着上传WhatsApp文件：").append(com.yunke.whats4b.WhatsAppService.access$2000(this.this$0)).toString());
                                                            if (com.yunke.whats4b.WhatsAppService.access$2000(this.this$0) <= 4) {
                                                                com.yunke.whats4b.WhatsAppService.access$200(this.this$0).sendEmptyMessage(14);
                                                            }
                                                        }
                                                    } else {
                                                        com.yunke.whats4b.WhatsAppService.access$2002(this.this$0, 0);
                                                        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "接着上传WhatsApp文件");
                                                        com.yunke.whats4b.WhatsAppService.access$200(this.this$0).sendEmptyMessage(14);
                                                    }
                                                } else {
                                                    com.yunke.whats4b.WhatsAppService v12_84 = this.this$0;
                                                    com.yunke.whats4b.WhatsAppService.access$1902(v12_84, (com.yunke.whats4b.WhatsAppService.access$1900(v12_84) + 1));
                                                    com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("接着上传WhatsApp视频：").append(com.yunke.whats4b.WhatsAppService.access$1900(this.this$0)).toString());
                                                    if (com.yunke.whats4b.WhatsAppService.access$1900(this.this$0) <= 4) {
                                                        com.yunke.whats4b.WhatsAppService.access$200(this.this$0).sendEmptyMessage(13);
                                                    }
                                                }
                                            } else {
                                                com.yunke.whats4b.WhatsAppService.access$1902(this.this$0, 0);
                                                com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "接着上传WhatsApp视频");
                                                com.yunke.whats4b.WhatsAppService.access$200(this.this$0).sendEmptyMessage(13);
                                            }
                                        } else {
                                            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "handle WhatsApp normal type");
                                            this.this$0.handleNormalType();
                                        }
                                    } else {
                                        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "send beat alive");
                                        com.yunke.whats4b.App.c.sendBroadcast(com.yunke.whats4b.WhatsAppService.access$1800(this.this$0));
                                        if (android.text.TextUtils.isEmpty(com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(com.yunke.whats4b.App.c, 0, "whatsAppInfo", "whatsAppDomainUrl", ""))) {
                                            com.yunke.whats4b.WhatsAppService v12_107 = com.yunke.whats4b.WhatsAppService.access$000(this.this$0).obtainMessage();
                                            v12_107.what = 2;
                                            v12_107.obj = Boolean.valueOf(0);
                                            com.yunke.whats4b.WhatsAppService.access$800(this.this$0).sendMessage(v12_107);
                                        }
                                    }
                                } else {
                                    com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "处理上传聊天信息");
                                    com.yunke.whats4b.WhatsAppService.access$800(this.this$0).sendEmptyMessage(4);
                                }
                            } else {
                                com.yunke.whats4b.WhatsAppService.access$1700(this.this$0, ((java.util.List) p12.obj));
                            }
                        } else {
                            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("接着上传文本，是否有更多WhatsApp消息数据:").append(com.yunke.whats4b.WhatsAppService.access$1300(this.this$0)).toString());
                            com.yunke.whats4b.WhatsAppService.access$902(this.this$0, 0);
                            com.yunke.whats4b.WhatsAppService.access$1400();
                            com.yunke.whats4b.WhatsAppService.access$1500(this.this$0);
                            if (!com.yunke.whats4b.WhatsAppService.access$1300(this.this$0)) {
                                com.yunke.whats4b.WhatsAppService.access$1602(this.this$0, 1);
                                com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "接着上传语音");
                                com.yunke.whats4b.WhatsAppService.access$800(this.this$0).sendEmptyMessage(9);
                                com.yunke.whats4b.WhatsAppService.access$1200(this.this$0).sendEmptyMessage(1);
                                com.yunke.whats4b.WhatsAppService.access$200(this.this$0).sendEmptyMessage(13);
                            } else {
                                com.yunke.whats4b.WhatsAppService.access$1002(this.this$0, 0);
                                com.yunke.whats4b.WhatsAppService.access$800(this.this$0).sendEmptyMessage(4);
                                com.yunke.whats4b.WhatsAppService.access$1200(this.this$0).sendEmptyMessage(1);
                                com.yunke.whats4b.WhatsAppService.access$200(this.this$0).sendEmptyMessage(13);
                            }
                        }
                    } else {
                        com.yunke.whats4b.WhatsAppService.access$1102(this.this$0, 0);
                        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "接着上传语音");
                        com.yunke.whats4b.WhatsAppService.access$1200(this.this$0).sendEmptyMessage(1);
                    }
                } else {
                    com.yunke.whats4b.WhatsAppService v12_139 = this.this$0;
                    com.yunke.whats4b.WhatsAppService.access$1102(v12_139, (com.yunke.whats4b.WhatsAppService.access$1100(v12_139) + 1));
                    com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("接着上传语音：").append(com.yunke.whats4b.WhatsAppService.access$1100(this.this$0)).toString());
                    com.yunke.whats4b.WhatsAppService.access$1200(this.this$0).sendEmptyMessage(1);
                }
            } else {
                com.yunke.whats4b.WhatsAppService.access$902(this.this$0, 0);
                com.yunke.whats4b.WhatsAppService v12_148 = this.this$0;
                com.yunke.whats4b.WhatsAppService.access$1002(v12_148, (com.yunke.whats4b.WhatsAppService.access$1000(v12_148) + 1));
                com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("接着上传WhatsApp聊天消息数据：").append(com.yunke.whats4b.WhatsAppService.access$1000(this.this$0)).toString());
                if ((1 <= com.yunke.whats4b.WhatsAppService.access$1000(this.this$0)) && (4 >= com.yunke.whats4b.WhatsAppService.access$1000(this.this$0))) {
                    com.yunke.whats4b.WhatsAppService.access$800(this.this$0).sendEmptyMessage(8);
                }
            }
        } else {
            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "get data and upload");
            com.yunke.whats4b.WhatsAppService.access$800(this.this$0).sendEmptyMessage(3);
        }
        return;
    }
}

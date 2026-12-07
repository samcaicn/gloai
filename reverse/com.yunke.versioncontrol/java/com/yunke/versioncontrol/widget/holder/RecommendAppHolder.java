package com.yunke.versioncontrol.widget.holder;
public class RecommendAppHolder extends com.yunke.versioncontrol.widget.holder.BaseHolder implements com.yunke.versioncontrol.download.DownloadObserver, android.view.View$OnClickListener, com.yunke.versioncontrol.install.InstallStateObserver {
    private android.widget.FrameLayout flDownload;
    private android.widget.ImageView ivIcon;
    private com.yunke.versioncontrol.manager.ApKInstallManager mApKInstallManager;
    private int mCurrentState;
    private com.yunke.versioncontrol.model.DownloadInfo mDownloadInfo;
    private float mProgress;
    private com.yunke.versioncontrol.manager.YunkeDownloadManager mYunkeDownloadManager;
    private com.yunke.versioncontrol.widget.ProgressArc pbProgress;
    private android.view.View rootView;
    private android.widget.TextView tvDesc;
    private android.widget.TextView tvName;
    private android.widget.TextView tvServerVersion;
    private android.widget.TextView tvs_download;

    public RecommendAppHolder(android.content.Context p1)
    {
        super(p1);
        return;
    }

    public static synthetic void a(com.yunke.versioncontrol.widget.holder.RecommendAppHolder p0)
    {
        p0.lambda$onClick$0();
        return;
    }

    public static synthetic com.yunke.versioncontrol.model.DownloadInfo access$000(com.yunke.versioncontrol.widget.holder.RecommendAppHolder p0)
    {
        return p0.mDownloadInfo;
    }

    public static synthetic void access$100(com.yunke.versioncontrol.widget.holder.RecommendAppHolder p0, com.yunke.versioncontrol.model.DownloadInfo p1)
    {
        p0.refreshInstallStateOnMainThread(p1);
        return;
    }

    public static synthetic void access$200(com.yunke.versioncontrol.widget.holder.RecommendAppHolder p0)
    {
        p0.refreshUI();
        return;
    }

    public static synthetic void access$300(com.yunke.versioncontrol.widget.holder.RecommendAppHolder p0)
    {
        p0.refreshProgress();
        return;
    }

    public static synthetic void b(com.yunke.versioncontrol.widget.holder.RecommendAppHolder p0, Void p1)
    {
        p0.lambda$onClick$1(p1);
        return;
    }

    private void initDefaultIcon(String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(this.context).load(p3).placeholder(2131558410)).centerCrop()).into(this.ivIcon);
            return;
        } else {
            this.ivIcon.setImageResource(2131558410);
            return;
        }
    }

    private synthetic void lambda$onClick$0()
    {
        String v0_0 = this.mDownloadInfo;
        String v1_0 = v0_0.path;
        if ((v1_0 != null) && ((v0_0.name != null) && (this.mCurrentState == 101))) {
            com.yunke.versioncontrol.utils.FileUtils.deleteFile(v1_0.concat(java.io.File.separator).concat(this.mDownloadInfo.name));
        }
        return;
    }

    private synthetic void lambda$onClick$1(Void p2)
    {
        this.mYunkeDownloadManager.download(this.mDownloadInfo);
        return;
    }

    private void loadAppIcon(String p2)
    {
        android.widget.ImageView v2_1 = com.yunke.versioncontrol.utils.PhoneUtil.getAppIcon(this.context, p2);
        if (v2_1 == null) {
            this.ivIcon.setImageResource(2131558410);
            return;
        } else {
            this.ivIcon.setImageDrawable(v2_1);
            return;
        }
    }

    private void refreshInstallStateOnMainThread(com.yunke.versioncontrol.model.DownloadInfo p3)
    {
        if ((p3 != null) && (p3.pkg.equals(this.mDownloadInfo.pkg))) {
            this.mDownloadInfo = p3;
            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.widget.holder.RecommendAppHolder$4(this));
        }
        return;
    }

    private void refreshProgress()
    {
        this.mCurrentState = this.mDownloadInfo.currentState;
        com.yunke.versioncontrol.widget.ProgressArc v0_13 = this.tvs_download.getText().toString();
        if ((android.text.TextUtils.isEmpty(v0_13)) || (!v0_13.equals(this.context.getString(2131755355)))) {
            this.mProgress = this.mDownloadInfo.getProgress();
            this.pbProgress.setVisibility(0);
            this.pbProgress.setBackgroundResource(2131165354);
            this.pbProgress.setStyle(0);
            this.pbProgress.setProgress(this.mProgress, 0);
            return;
        } else {
            this.pbProgress.setVisibility(8);
            this.pbProgress.setStyle(-1);
            return;
        }
    }

    private declared_synchronized void refreshUI()
    {
        if (com.yunke.versioncontrol.manager.VersionManager.compareVersionToInstalledAk(this.mDownloadInfo) == -1) {
            this.pbProgress.setVisibility(0);
            this.pbProgress.setBackgroundResource(2131165339);
            this.pbProgress.setStyle(-1);
            this.tvs_download.setText("");
        } else {
            this.pbProgress.setVisibility(8);
            this.tvs_download.setText(this.context.getString(2131755110));
            this.mDownloadInfo.currentState = 103;
        }
        android.widget.TextView v0_41 = this.mDownloadInfo;
        if (v0_41 != null) {
            this.mCurrentState = v0_41.currentState;
            this.mProgress = v0_41.getProgress();
            android.widget.TextView v0_43 = this.mCurrentState;
            if (v0_43 == null) {
                this.pbProgress.setVisibility(0);
                this.pbProgress.setBackgroundResource(2131165339);
                this.pbProgress.setStyle(-1);
                this.tvs_download.setText("");
            } else {
                if (v0_43 == 1) {
                    this.pbProgress.setVisibility(8);
                    this.pbProgress.setStyle(1);
                    this.tvs_download.setText("");
                } else {
                    if (v0_43 == 2) {
                        this.pbProgress.setVisibility(0);
                        this.pbProgress.setBackgroundResource(2131165354);
                        this.pbProgress.setStyle(0);
                        this.pbProgress.setProgress(this.mProgress, 0);
                    } else {
                        if (v0_43 == 3) {
                            this.pbProgress.setVisibility(0);
                            this.pbProgress.setBackgroundResource(2131165339);
                            this.pbProgress.setStyle(-1);
                            this.tvs_download.setText("");
                        } else {
                            if (v0_43 == 4) {
                                this.pbProgress.setVisibility(0);
                                this.pbProgress.setBackgroundResource(2131165339);
                                this.pbProgress.setStyle(-1);
                                this.tvs_download.setText(this.context.getString(2131755044));
                            } else {
                                if (v0_43 == 5) {
                                    this.pbProgress.setVisibility(0);
                                    this.pbProgress.setBackgroundResource(2131165342);
                                    this.pbProgress.setStyle(-1);
                                    this.tvs_download.setText(this.context.getString(2131755043));
                                } else {
                                    if (v0_43 == 404) {
                                        this.pbProgress.setVisibility(0);
                                        this.pbProgress.setBackgroundResource(2131165339);
                                        this.pbProgress.setStyle(-1);
                                        this.tvs_download.setText(this.context.getString(2131755049));
                                    } else {
                                        if (v0_43 == 741) {
                                            this.pbProgress.setVisibility(0);
                                            this.pbProgress.setBackgroundResource(2131165339);
                                            this.pbProgress.setStyle(-1);
                                            this.tvs_download.setText(this.context.getString(2131755050));
                                        } else {
                                            switch (v0_43) {
                                                case 100:
                                                    this.pbProgress.setVisibility(8);
                                                    this.tvs_download.setText(this.context.getString(2131755046));
                                                    break;
                                                case 101:
                                                    this.pbProgress.setVisibility(0);
                                                    this.pbProgress.setBackgroundResource(2131165339);
                                                    this.pbProgress.setStyle(-1);
                                                    this.tvs_download.setText(this.context.getString(2131755045));
                                                    break;
                                                case 102:
                                                    this.pbProgress.setVisibility(8);
                                                    this.tvs_download.setText(this.context.getString(2131755041));
                                                    this.tvs_download.postDelayed(new com.yunke.versioncontrol.widget.holder.RecommendAppHolder$1(this), 10000);
                                                    break;
                                                case 103:
                                                    this.pbProgress.setVisibility(8);
                                                    this.tvs_download.setText(this.context.getString(2131755110));
                                                    this.loadAppIcon(this.mDownloadInfo.pkg);
                                                    break;
                                                case 104:
                                                    this.pbProgress.setVisibility(0);
                                                    this.pbProgress.setBackgroundResource(2131165339);
                                                    this.pbProgress.setStyle(-1);
                                                    this.tvs_download.setText(this.context.getString(2131755040));
                                                    break;
                                                case 105:
                                                    this.pbProgress.setVisibility(8);
                                                    this.tvs_download.setText(this.context.getString(2131755048));
                                                    break;
                                                case 106:
                                                    this.pbProgress.setVisibility(0);
                                                    this.pbProgress.setBackgroundResource(2131165339);
                                                    this.pbProgress.setStyle(-1);
                                                    this.tvs_download.setText(this.context.getString(2131755047));
                                                    break;
                                                default:
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return;
        } else {
            return;
        }
    }

    public String getPkgName()
    {
        return this.mDownloadInfo.pkg;
    }

    public android.view.View initView()
    {
        android.view.View v0_2 = android.view.LayoutInflater.from(this.context).inflate(2131427399, 0);
        this.rootView = v0_2.findViewById(2131231000);
        this.ivIcon = ((android.widget.ImageView) v0_2.findViewById(2131231009));
        this.tvName = ((android.widget.TextView) v0_2.findViewById(2131231319));
        android.widget.FrameLayout$LayoutParams v1_8 = ((android.widget.TextView) v0_2.findViewById(2131231328));
        this.tvServerVersion = v1_8;
        v1_8.setVisibility(8);
        this.tvDesc = ((android.widget.TextView) v0_2.findViewById(2131231299));
        this.tvs_download = ((android.widget.TextView) v0_2.findViewById(2131231342));
        this.flDownload = ((android.widget.FrameLayout) v0_2.findViewById(2131230956));
        this.tvs_download.setOnClickListener(this);
        this.flDownload.setOnClickListener(this);
        this.rootView.setOnClickListener(this);
        android.widget.FrameLayout$LayoutParams v1_23 = new com.yunke.versioncontrol.widget.ProgressArc(this.context);
        this.pbProgress = v1_23;
        v1_23.setArcDiameter(com.yunke.versioncontrol.utils.UIUtils.dip2px(1104150528));
        this.pbProgress.setProgressColor(com.yunke.versioncontrol.utils.UIUtils.getColor(2131034146));
        this.flDownload.addView(this.pbProgress, new android.widget.FrameLayout$LayoutParams(com.yunke.versioncontrol.utils.UIUtils.dip2px(1105199104), com.yunke.versioncontrol.utils.UIUtils.dip2px(1105199104)));
        return v0_2;
    }

    public void onClick(android.view.View p3)
    {
        com.yunke.versioncontrol.manager.ApKInstallManager v3_1 = p3.getId();
        if ((v3_1 == 2131230956) || (v3_1 == 2131231000)) {
            com.yunke.versioncontrol.manager.ApKInstallManager v3_8 = this.mCurrentState;
            if ((v3_8 != null) && ((v3_8 != 3) && ((v3_8 != 4) && ((v3_8 != 741) && (v3_8 != 404))))) {
                if ((v3_8 != 101) && ((v3_8 != 106) && (v3_8 != 104))) {
                    if ((v3_8 != 2) && (v3_8 != 1)) {
                        if (v3_8 == 5) {
                            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().checkMD5Apk(this.mDownloadInfo);
                        }
                    } else {
                        this.mYunkeDownloadManager.pause(this.mDownloadInfo);
                        return;
                    }
                } else {
                    this.mDownloadInfo.currentState = 1;
                    com.yunke.versioncontrol.utils.VUiKit.defer().when(new D.a(this, 10)).done(new com.yunke.versioncontrol.widget.holder.b(this, 1));
                    return;
                }
            } else {
                this.mYunkeDownloadManager.download(this.mDownloadInfo);
                return;
            }
        }
        return;
    }

    public void onDownloadProgressChanged(com.yunke.versioncontrol.model.DownloadInfo p3)
    {
        boolean v0_0 = this.mDownloadInfo;
        if ((v0_0) && (p3.pkg.equals(v0_0.pkg))) {
            this.mDownloadInfo = p3;
            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.widget.holder.RecommendAppHolder$3(this));
        }
        return;
    }

    public void onDownloadStateChanged(com.yunke.versioncontrol.model.DownloadInfo p3)
    {
        boolean v0_0 = this.mDownloadInfo;
        if ((v0_0) && (p3.pkg.equals(v0_0.pkg))) {
            this.mDownloadInfo = p3;
            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.widget.holder.RecommendAppHolder$2(this));
        }
        return;
    }

    public void onInstallResult(com.yunke.versioncontrol.model.DownloadInfo p1)
    {
        this.refreshInstallStateOnMainThread(p1);
        return;
    }

    public declared_synchronized void refreshView(com.yunke.versioncontrol.model.DownloadInfo p4)
    {
        if (p4 != null) {
            this.mDownloadInfo = p4;
            android.widget.TextView v4_12 = com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance();
            this.mYunkeDownloadManager = v4_12;
            v4_12.registerObserver(this);
            android.widget.TextView v4_18 = com.yunke.versioncontrol.manager.ApKInstallManager.getInstance();
            this.mApKInstallManager = v4_18;
            v4_18.registerObserver(this);
            this.refreshUI();
            android.widget.TextView v4_1 = this.mDownloadInfo;
            if (v4_1 != null) {
                if (com.yunke.versioncontrol.manager.VersionManager.mInstalledApkVersinCodeMap.get(v4_1.pkg) == null) {
                    this.initDefaultIcon(this.mDownloadInfo.webAppIcon);
                } else {
                    this.loadAppIcon(this.mDownloadInfo.pkg);
                }
                this.tvName.setText(this.mDownloadInfo.title);
                android.widget.TextView v4_9 = this.tvServerVersion;
                String v1_4 = new StringBuilder("V:");
                v1_4.append(this.mDownloadInfo.version);
                v4_9.setText(v1_4.toString());
                if (android.text.TextUtils.isEmpty(this.mDownloadInfo.desc)) {
                    this.tvDesc.setVisibility(8);
                } else {
                    this.tvDesc.setVisibility(0);
                    this.tvDesc.setText(android.text.Html.fromHtml(this.mDownloadInfo.desc, 0, 0, 0));
                }
            }
            return;
        } else {
            return;
        }
    }

    public bridge synthetic void refreshView(Object p1)
    {
        this.refreshView(((com.yunke.versioncontrol.model.DownloadInfo) p1));
        return;
    }
}

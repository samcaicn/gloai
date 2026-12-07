package com.yunke.versioncontrol.widget.holder;
public class AppHolder extends com.yunke.versioncontrol.widget.holder.BaseHolder implements com.yunke.versioncontrol.download.DownloadObserver, android.view.View$OnClickListener, com.yunke.versioncontrol.install.InstallStateObserver {
    private static final long INSTALL_PROGRESS_UI_TIMEOUT_MS = 180000;
    private android.widget.FrameLayout flDownload;
    private com.makeramen.roundedimageview.RoundedImageView ivIcon;
    private int mCurrentState;
    private com.yunke.versioncontrol.model.DownloadInfo mDownloadInfo;
    private long mInstallProgressStartElapsed;
    private float mProgress;
    private com.yunke.versioncontrol.widget.ProgressArc pbProgress;
    private android.view.View rootView;
    private android.widget.TextView tvDesc;
    private android.widget.TextView tvInstallVersion;
    private android.widget.TextView tvName;
    private android.widget.TextView tvServerVersion;
    private android.widget.TextView tvs_download;

    public AppHolder(android.content.Context p3)
    {
        super(p3);
        super.mInstallProgressStartElapsed = 0;
        return;
    }

    public static synthetic void a(com.yunke.versioncontrol.widget.holder.AppHolder p0)
    {
        p0.lambda$refreshViewAsync$0();
        return;
    }

    public static synthetic void access$000(com.yunke.versioncontrol.widget.holder.AppHolder p0)
    {
        p0.performProgressRefresh();
        return;
    }

    public static synthetic com.yunke.versioncontrol.model.DownloadInfo access$100(com.yunke.versioncontrol.widget.holder.AppHolder p0)
    {
        return p0.mDownloadInfo;
    }

    public static synthetic void access$200(com.yunke.versioncontrol.widget.holder.AppHolder p0, com.yunke.versioncontrol.model.DownloadInfo p1)
    {
        p0.refreshInstallStateOnMainThread(p1);
        return;
    }

    public static synthetic void access$300(com.yunke.versioncontrol.widget.holder.AppHolder p0)
    {
        p0.refreshUI();
        return;
    }

    public static synthetic void access$400(com.yunke.versioncontrol.widget.holder.AppHolder p0)
    {
        p0.refreshProgress();
        return;
    }

    public static synthetic void access$500(com.yunke.versioncontrol.widget.holder.AppHolder p0)
    {
        p0.updateUIOnMainThread();
        return;
    }

    public static synthetic void b(com.yunke.versioncontrol.widget.holder.AppHolder p0)
    {
        p0.lambda$onClick$1();
        return;
    }

    public static synthetic void c(com.yunke.versioncontrol.widget.holder.AppHolder p0, Void p1)
    {
        p0.lambda$onClick$2(p1);
        return;
    }

    private void initDefaultIcon(String p4)
    {
        if (!android.text.TextUtils.isEmpty(p4)) {
            p4.getClass();
            int v1 = -1;
            switch (p4.hashCode()) {
                case -2022312257:
                    if (p4.equals("com.nirenr.talkman")) {
                        v1 = 0;
                    } else {
                    }
                    break;
                case -88804714:
                    if (p4.equals("com.android.mydb")) {
                        v1 = 1;
                    } else {
                    }
                    break;
                case 21830063:
                    if (p4.equals("com.little.easy.helper")) {
                        v1 = 2;
                    } else {
                    }
                    break;
                case 75792193:
                    if (p4.equals("com.yunke.safecamera")) {
                        v1 = 3;
                    } else {
                    }
                    break;
                case 100341228:
                    if (p4.equals("com.yunke.dialer")) {
                        v1 = 4;
                    } else {
                    }
                    break;
                case 206433694:
                    if (p4.equals("com.yunke.enterprisep.miui")) {
                        v1 = 5;
                    } else {
                    }
                    break;
                case 211495293:
                    if (p4.equals("com.yunke.helper")) {
                        v1 = 6;
                    } else {
                    }
                    break;
                case 285500553:
                    if (p4.equals("com.android.dialer")) {
                        v1 = 7;
                    } else {
                    }
                    break;
                case 386269063:
                    if (p4.equals("com.yunke.enterprisep.service")) {
                        v1 = 8;
                    } else {
                    }
                    break;
                case 509667520:
                    if (p4.equals("com.yunke.enterprisep")) {
                        v1 = 9;
                    } else {
                    }
                    break;
                case 550296211:
                    if (p4.equals("com.wxz.service")) {
                        v1 = 10;
                    } else {
                    }
                    break;
                case 826419019:
                    if (p4.equals("com.android.wework")) {
                        v1 = 11;
                    } else {
                    }
                    break;
                case 1345685446:
                    if (p4.equals("com.wxz.sw")) {
                        v1 = 12;
                    } else {
                    }
                    break;
                case 1926405437:
                    if (p4.equals("com.little.easy.assistant")) {
                        v1 = 13;
                    } else {
                    }
                    break;
                default:
            }
            switch (v1) {
                case 0:
                case 2:
                case 10:
                    this.ivIcon.setImageResource(2131558402);
                    return;
                case 1:
                    this.ivIcon.setImageResource(2131558406);
                    return;
                case 3:
                    this.ivIcon.setImageResource(2131558400);
                    return;
                case 4:
                case 7:
                    this.ivIcon.setImageResource(2131558401);
                    return;
                case 5:
                case 8:
                    this.ivIcon.setImageResource(2131558404);
                    return;
                case 6:
                    this.ivIcon.setImageResource(2131558407);
                    return;
                case 9:
                    this.ivIcon.setImageResource(2131558403);
                    return;
                case 11:
                    this.ivIcon.setImageResource(2131558410);
                    return;
                case 12:
                case 13:
                    this.ivIcon.setImageResource(2131558405);
                    return;
                default:
                    this.ivIcon.setImageResource(2131558410);
                    return;
            }
        } else {
            return;
        }
    }

    private synthetic void lambda$onClick$1()
    {
        String v0_0 = this.mDownloadInfo;
        String v1_0 = v0_0.path;
        if ((v1_0 != null) && ((v0_0.name != null) && (this.mCurrentState == 101))) {
            com.yunke.versioncontrol.utils.FileUtils.deleteFile(v1_0.concat(java.io.File.separator).concat(this.mDownloadInfo.name));
        }
        return;
    }

    private synthetic void lambda$onClick$2(Void p2)
    {
        com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().download(this.mDownloadInfo);
        return;
    }

    private synthetic void lambda$refreshViewAsync$0()
    {
        try {
            this.processDataInBackground();
            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.widget.holder.AppHolder$1(this));
            return;
        } catch (Exception v0_2) {
            com.elvishew.xlog.XLog$Log.e("AppHolder", "Error in refreshViewAsync", v0_2);
            return;
        }
    }

    private void loadIcon()
    {
        com.makeramen.roundedimageview.RoundedImageView v0_0 = com.yunke.versioncontrol.manager.VersionManager.mInstalledApkVersinCodeMap;
        if ((v0_0 == null) || ((v0_0.get(this.mDownloadInfo.pkg) == null) || (((com.yunke.versioncontrol.model.InstalledApkInfo) com.yunke.versioncontrol.manager.VersionManager.mInstalledApkVersinCodeMap.get(this.mDownloadInfo.pkg)).icon == null))) {
            this.initDefaultIcon(this.mDownloadInfo.pkg);
            return;
        } else {
            this.ivIcon.setImageDrawable(((com.yunke.versioncontrol.model.InstalledApkInfo) com.yunke.versioncontrol.manager.VersionManager.mInstalledApkVersinCodeMap.get(this.mDownloadInfo.pkg)).icon);
            return;
        }
    }

    private void performProgressRefresh()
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

    private void processDataInBackground()
    {
        String v0_0 = this.mDownloadInfo;
        if ((v0_0 != null) && (!android.text.TextUtils.isEmpty(v0_0.desc))) {
            this.mDownloadInfo.processedDesc = android.text.Html.fromHtml(this.mDownloadInfo.desc, 0, 0, 0).toString();
        }
        return;
    }

    private void refreshInstallStateOnMainThread(com.yunke.versioncontrol.model.DownloadInfo p3)
    {
        if ((p3 != null) && (p3.pkg.equals(this.mDownloadInfo.pkg))) {
            this.mDownloadInfo = p3;
            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.widget.holder.AppHolder$8(this));
        }
        return;
    }

    private void refreshProgress()
    {
        com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.widget.holder.AppHolder$2(this));
        return;
    }

    private declared_synchronized void refreshUI()
    {
        com.yunke.versioncontrol.widget.holder.AppHolder$3 v1_18 = new StringBuilder();
        v1_18.append(this.context.getString(2131755336));
        v1_18.append("V");
        v1_18.append(this.mDownloadInfo.version);
        this.tvServerVersion.setText(v1_18.toString());
        com.yunke.versioncontrol.widget.holder.AppHolder$3 v1_12 = "";
        long v2_10 = com.yunke.versioncontrol.manager.VersionManager.mInstalledApkVersinCodeMap;
        if ((v2_10 != 0) && (v2_10.get(this.mDownloadInfo.pkg) != null)) {
            com.yunke.versioncontrol.widget.holder.AppHolder$3 v1_29 = new StringBuilder("V");
            v1_29.append(((com.yunke.versioncontrol.model.InstalledApkInfo) com.yunke.versioncontrol.manager.VersionManager.mInstalledApkVersinCodeMap.get(this.mDownloadInfo.pkg)).version);
            v1_12 = v1_29.toString();
        }
        if (android.text.TextUtils.isEmpty(v1_12)) {
            this.tvInstallVersion.setText("");
        } else {
            this.tvInstallVersion.setText(v1_12);
        }
        com.yunke.versioncontrol.manager.YunkeThreadManager$ThreadPool v0_65 = com.yunke.versioncontrol.manager.VersionManager.compareVersionToInstalledAk(this.mDownloadInfo);
        if ((v0_65 == -1) || (v0_65 == null)) {
            this.pbProgress.setVisibility(0);
            this.pbProgress.setBackgroundResource(2131165339);
            this.pbProgress.setStyle(-1);
            this.tvs_download.setText("");
        } else {
            if (v0_65 == 1) {
                if (this.mDownloadInfo.update == 10) {
                    this.pbProgress.setVisibility(0);
                    this.pbProgress.setBackgroundResource(2131165339);
                    this.pbProgress.setStyle(-1);
                    com.yunke.versioncontrol.manager.YunkeThreadManager$ThreadPool v0_78 = this.mDownloadInfo.currentState;
                    this.mCurrentState = v0_78;
                    if (v0_78 != 102) {
                        this.mInstallProgressStartElapsed = 0;
                    }
                    if (v0_78 == null) {
                        this.pbProgress.setVisibility(0);
                        this.pbProgress.setBackgroundResource(2131165339);
                        this.pbProgress.setStyle(-1);
                        this.tvs_download.setText("");
                    } else {
                        if (v0_78 == 1) {
                            this.pbProgress.setVisibility(8);
                            this.pbProgress.setStyle(1);
                            this.tvs_download.setText("");
                        } else {
                            if (v0_78 == 2) {
                                this.pbProgress.setVisibility(0);
                                this.pbProgress.setBackgroundResource(2131165354);
                                this.pbProgress.setStyle(0);
                                this.pbProgress.setProgress(this.mProgress, 0);
                            } else {
                                if (v0_78 == 3) {
                                    this.pbProgress.setVisibility(0);
                                    this.pbProgress.setBackgroundResource(2131165339);
                                    this.pbProgress.setStyle(-1);
                                } else {
                                    if (v0_78 == 4) {
                                        this.pbProgress.setVisibility(0);
                                        this.pbProgress.setBackgroundResource(2131165339);
                                        this.pbProgress.setStyle(-1);
                                        this.tvs_download.setText(this.context.getString(2131755044));
                                    } else {
                                        if (v0_78 == 5) {
                                            this.pbProgress.setVisibility(0);
                                            this.pbProgress.setBackgroundResource(2131165342);
                                            this.pbProgress.setStyle(-1);
                                            this.tvs_download.setText(this.context.getString(2131755043));
                                        } else {
                                            if (v0_78 == 404) {
                                                this.pbProgress.setVisibility(0);
                                                this.pbProgress.setBackgroundResource(2131165339);
                                                this.pbProgress.setStyle(-1);
                                                this.tvs_download.setText(this.context.getString(2131755049));
                                            } else {
                                                if (v0_78 == 741) {
                                                    this.pbProgress.setVisibility(0);
                                                    this.pbProgress.setBackgroundResource(2131165339);
                                                    this.pbProgress.setStyle(-1);
                                                    this.tvs_download.setText(this.context.getString(2131755050));
                                                } else {
                                                    switch (v0_78) {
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
                                                            long v2_20 = this.mInstallProgressStartElapsed;
                                                            com.yunke.versioncontrol.manager.YunkeThreadManager$ThreadPool v0_44 = (android.os.SystemClock.elapsedRealtime() - v2_20);
                                                            if (v2_20 != 0) {
                                                                if (v0_44 >= 180000) {
                                                                    this.mInstallProgressStartElapsed = android.os.SystemClock.elapsedRealtime();
                                                                    com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.widget.holder.AppHolder$3(this));
                                                                }
                                                            } else {
                                                                this.mInstallProgressStartElapsed = android.os.SystemClock.elapsedRealtime();
                                                            }
                                                            this.tvs_download.postDelayed(new com.yunke.versioncontrol.widget.holder.AppHolder$4(this), 10000);
                                                            break;
                                                        case 103:
                                                            com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.widget.holder.AppHolder$5(this));
                                                            this.pbProgress.setVisibility(8);
                                                            this.tvs_download.setText(this.context.getString(2131755355));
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
                }
            } else {
                if (v0_65 != 3) {
                }
            }
            this.pbProgress.setVisibility(8);
            this.tvs_download.setText(this.context.getString(2131755355));
            return;
        }
    }

    private void refreshViewAsync()
    {
        com.yunke.versioncontrol.manager.YunkeThreadManager.getThreadPool().execute(new com.yunke.versioncontrol.widget.holder.a(this, 1));
        return;
    }

    private void updateUIOnMainThread()
    {
        if (this.mDownloadInfo != null) {
            this.refreshUI();
            this.loadIcon();
            this.tvName.setText(this.mDownloadInfo.title);
            if (android.text.TextUtils.isEmpty(this.mDownloadInfo.processedDesc)) {
                this.tvDesc.setVisibility(8);
            } else {
                this.tvDesc.setText(this.mDownloadInfo.processedDesc);
                this.tvDesc.setVisibility(0);
                return;
            }
        }
        return;
    }

    public String getPkgName()
    {
        return this.mDownloadInfo.pkg;
    }

    public android.view.View initView()
    {
        android.view.View v0_2 = android.view.LayoutInflater.from(this.context).inflate(2131427399, 0);
        this.rootView = v0_2.findViewById(2131231000);
        this.ivIcon = ((com.makeramen.roundedimageview.RoundedImageView) v0_2.findViewById(2131231009));
        this.tvName = ((android.widget.TextView) v0_2.findViewById(2131231319));
        this.tvServerVersion = ((android.widget.TextView) v0_2.findViewById(2131231328));
        this.tvInstallVersion = ((android.widget.TextView) v0_2.findViewById(2131231306));
        this.tvDesc = ((android.widget.TextView) v0_2.findViewById(2131231299));
        this.tvs_download = ((android.widget.TextView) v0_2.findViewById(2131231342));
        this.flDownload = ((android.widget.FrameLayout) v0_2.findViewById(2131230956));
        this.tvs_download.setOnClickListener(this);
        this.flDownload.setOnClickListener(this);
        this.rootView.setOnClickListener(this);
        android.widget.FrameLayout$LayoutParams v1_26 = new com.yunke.versioncontrol.widget.ProgressArc(com.yunke.versioncontrol.utils.UIUtils.getContext());
        this.pbProgress = v1_26;
        v1_26.setArcDiameter(com.yunke.versioncontrol.utils.UIUtils.dip2px(1104150528));
        this.pbProgress.setProgressColor(com.yunke.versioncontrol.utils.UIUtils.getColor(2131034146));
        this.flDownload.addView(this.pbProgress, new android.widget.FrameLayout$LayoutParams(com.yunke.versioncontrol.utils.UIUtils.dip2px(1105199104), com.yunke.versioncontrol.utils.UIUtils.dip2px(1105199104)));
        return v0_2;
    }

    public void onClick(android.view.View p3)
    {
        if (p3.getId() == 2131230956) {
            com.yunke.versioncontrol.manager.ApKInstallManager v3_6 = this.mCurrentState;
            if ((v3_6 != null) && ((v3_6 != 3) && ((v3_6 != 4) && ((v3_6 != 741) && (v3_6 != 404))))) {
                if ((v3_6 != 101) && ((v3_6 != 106) && (v3_6 != 104))) {
                    if ((v3_6 != 2) && (v3_6 != 1)) {
                        if (v3_6 == 5) {
                            com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().checkMD5Apk(this.mDownloadInfo);
                        }
                    } else {
                        com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().pause(this.mDownloadInfo);
                        return;
                    }
                } else {
                    this.mDownloadInfo.currentState = 1;
                    com.yunke.versioncontrol.utils.VUiKit.defer().when(new com.yunke.versioncontrol.widget.holder.a(this, 0)).done(new com.yunke.versioncontrol.widget.holder.b(this, 0));
                    return;
                }
            } else {
                com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().download(this.mDownloadInfo);
                return;
            }
        }
        return;
    }

    public void onDownloadProgressChanged(com.yunke.versioncontrol.model.DownloadInfo p3)
    {
        if ((p3 != null) && (p3.pkg.equals(this.mDownloadInfo.pkg))) {
            this.mDownloadInfo = p3;
            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.widget.holder.AppHolder$7(this));
        }
        return;
    }

    public void onDownloadStateChanged(com.yunke.versioncontrol.model.DownloadInfo p3)
    {
        if ((p3 != null) && (p3.pkg.equals(this.mDownloadInfo.pkg))) {
            this.mDownloadInfo = p3;
            com.yunke.versioncontrol.utils.UIUtils.runOnUiThread(new com.yunke.versioncontrol.widget.holder.AppHolder$6(this));
        }
        return;
    }

    public void onInstallResult(com.yunke.versioncontrol.model.DownloadInfo p1)
    {
        this.refreshInstallStateOnMainThread(p1);
        return;
    }

    public declared_synchronized void refreshView(com.yunke.versioncontrol.model.DownloadInfo p2)
    {
        com.yunke.versioncontrol.manager.YunkeDownloadManager.getInstance().registerObserver(this);
        com.yunke.versioncontrol.manager.ApKInstallManager.getInstance().registerObserver(this);
        this.mDownloadInfo = p2;
        this.refreshViewAsync();
        return;
    }

    public bridge synthetic void refreshView(Object p1)
    {
        this.refreshView(((com.yunke.versioncontrol.model.DownloadInfo) p1));
        return;
    }
}

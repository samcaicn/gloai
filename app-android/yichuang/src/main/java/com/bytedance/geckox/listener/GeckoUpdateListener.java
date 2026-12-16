package com.bytedance.geckox.listener;

import android.util.Pair;
import com.bytedance.geckox.model.LocalPackageModel;
import com.bytedance.geckox.model.UpdatePackage;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class GeckoUpdateListener {
    public void onActivateFail(UpdatePackage updatePackage, Throwable th) {
    }

    public void onActivateSuccess(UpdatePackage updatePackage) {
    }

    public void onCheckRequestIntercept(int i, Map<String, List<Pair<String, Long>>> map, Throwable th) {
    }

    public void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) {
    }

    public void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
    }

    public void onClean(String str) {
    }

    public void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
    }

    public void onDownloadProgress(UpdatePackage updatePackage, long j, long j2) {
    }

    public void onDownloadSuccess(UpdatePackage updatePackage) {
    }

    public void onLocalNewestVersion(LocalPackageModel localPackageModel) {
    }

    public void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
    }

    @Deprecated
    public void onUpdateFailed(String str, Throwable th) {
    }

    @Deprecated
    public void onUpdateFinish() {
    }

    public void onUpdateStart(UpdatePackage updatePackage) {
    }

    public void onUpdateSuccess(UpdatePackage updatePackage, long j) {
    }

    @Deprecated
    public void onUpdateSuccess(String str, long j) {
    }

    public void onUpdating(String str) {
    }
}

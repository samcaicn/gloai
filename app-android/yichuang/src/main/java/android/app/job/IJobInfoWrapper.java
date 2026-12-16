package android.app.job;

import android.app.job.IJobInfoExt;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IJobInfoWrapper {
    default IJobInfoExt getExtImpl() {
        return new IJobInfoExt() { // from class: android.app.job.IJobInfoWrapper.1
        };
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public interface IBuilderWrapper {
        default IJobInfoExt.JobBuilderExt getExtImpl() {
            return new IJobInfoExt.JobBuilderExt() { // from class: android.app.job.IJobInfoWrapper.IBuilderWrapper.1
            };
        }

        default IJobInfoExt.JobBuilderExt makeBuilderExt() {
            return new IJobInfoExt.JobBuilderExt() { // from class: android.app.job.IJobInfoWrapper.IBuilderWrapper.2
            };
        }
    }
}

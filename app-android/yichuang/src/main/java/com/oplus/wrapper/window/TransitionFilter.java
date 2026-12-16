package com.oplus.wrapper.window;

import android.content.ComponentName;
import android.window.TransitionFilter;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class TransitionFilter {
    public static final int CONTAINER_ORDER_TOP = getContainerOrderTop();
    private final android.window.TransitionFilter mTarget = new android.window.TransitionFilter();

    private static int getContainerOrderTop() {
        return 1;
    }

    public int getMNotFlags() {
        return this.mTarget.mNotFlags;
    }

    public void setMNotFlags(int notFlags) {
        this.mTarget.mNotFlags = notFlags;
    }

    public Requirement[] getMRequirements() {
        Requirement[] wrapperRequirements = new Requirement[this.mTarget.mRequirements.length];
        for (int i = 0; i < wrapperRequirements.length; i++) {
            wrapperRequirements[i] = new Requirement(this.mTarget.mRequirements[i]);
        }
        return wrapperRequirements;
    }

    public void setMRequirements(Requirement[] requirements) {
        TransitionFilter.Requirement[] internalRequirements = new TransitionFilter.Requirement[requirements.length];
        for (int i = 0; i < internalRequirements.length; i++) {
            internalRequirements[i] = requirements[i].getRequirement();
        }
        this.mTarget.mRequirements = internalRequirements;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static final class Requirement {
        private final TransitionFilter.Requirement mRequirement;

        public Requirement() {
            this.mRequirement = new TransitionFilter.Requirement();
        }

        public Requirement(TransitionFilter.Requirement requirement) {
            this.mRequirement = requirement;
        }

        public TransitionFilter.Requirement getRequirement() {
            return this.mRequirement;
        }

        public int getMActivityType() {
            return this.mRequirement.mActivityType;
        }

        public void setMActivityType(int activityType) {
            this.mRequirement.mActivityType = activityType;
        }

        public ComponentName getMTopActivity() {
            return this.mRequirement.mTopActivity;
        }

        public void setMTopActivity(ComponentName componentName) {
            this.mRequirement.mTopActivity = componentName;
        }

        public int[] getMModes() {
            return this.mRequirement.mModes;
        }

        public void setMModes(int[] modes) {
            this.mRequirement.mModes = modes;
        }

        public int getMOrder() {
            return this.mRequirement.mOrder;
        }

        public void setMOrder(int order) {
            this.mRequirement.mOrder = order;
        }
    }
}

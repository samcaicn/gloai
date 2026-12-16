package android.ss.com.vboost.c;

import android.content.Context;
import android.ss.com.vboost.CapabilityType;
import android.ss.com.vboost.b.e;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.ttcjpaysdk.base.statusbar.CJPayImmersedStatusBarUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PlatformCapabilityProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f extends a implements h {

    /* renamed from: a, reason: collision with root package name */
    private static final String f100a = "f";

    /* renamed from: b, reason: collision with root package name */
    private android.ss.com.vboost.a.a f101b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f102c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f102c = false;
        if (android.ss.com.vboost.b.d.a(context2)) {
            this.f102c = android.ss.com.vboost.b.j.a(context2);
            e();
            d();
            android.ss.com.vboost.e.c.b(f100a, "registered.");
        }
    }

    private boolean a() {
        e.a a2 = android.ss.com.vboost.b.e.a();
        return a2 == e.a.QCOM || a2 == e.a.MTK || a2 == e.a.CHRY;
    }

    private boolean b() {
        return android.ss.com.vboost.b.e.a() == e.a.QCOM;
    }

    private boolean c() {
        return this.f102c;
    }

    private void d(i iVar) {
        android.ss.com.vboost.i iVar2 = iVar.e;
        int i = iVar2.f166a;
        if (i == -1) {
            android.ss.com.vboost.b.j.b();
            return;
        }
        if (i == 0) {
            android.ss.com.vboost.b.j.a();
            return;
        }
        if (i == 1) {
            android.ss.com.vboost.b.j.a(iVar2.f167b, iVar2.f168c);
            return;
        }
        if (i == 2) {
            android.ss.com.vboost.b.j.a(iVar2.f167b, iVar2.f168c, iVar2.d);
        } else if (i == 3) {
            android.ss.com.vboost.b.j.a(iVar2.e);
        } else {
            android.ss.com.vboost.e.c.d(f100a, "unsupport vibrator scene !");
        }
    }

    private void d() {
        HashMap hashMap = new HashMap();
        hashMap.put(android.ss.com.vboost.f.LEVEL_9, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_9));
        hashMap.put(android.ss.com.vboost.f.LEVEL_8, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_8));
        hashMap.put(android.ss.com.vboost.f.LEVEL_7, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_7));
        hashMap.put(android.ss.com.vboost.f.LEVEL_6, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_6));
        hashMap.put(android.ss.com.vboost.f.LEVEL_5, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_5));
        hashMap.put(android.ss.com.vboost.f.LEVEL_4, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_4));
        hashMap.put(android.ss.com.vboost.f.LEVEL_3, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_3));
        hashMap.put(android.ss.com.vboost.f.LEVEL_2, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_2));
        hashMap.put(android.ss.com.vboost.f.LEVEL_1, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_1));
        hashMap.put(android.ss.com.vboost.f.LEVEL_0, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_0));
        k.a().a(g.PLATFORM, CapabilityType.CPU_FREQ_MIN, hashMap);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(android.ss.com.vboost.f.LEVEL_9, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_9));
        hashMap2.put(android.ss.com.vboost.f.LEVEL_8, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_8));
        hashMap2.put(android.ss.com.vboost.f.LEVEL_7, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_7));
        hashMap2.put(android.ss.com.vboost.f.LEVEL_6, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_6));
        hashMap2.put(android.ss.com.vboost.f.LEVEL_5, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_5));
        hashMap2.put(android.ss.com.vboost.f.LEVEL_4, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_4));
        hashMap2.put(android.ss.com.vboost.f.LEVEL_3, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_3));
        hashMap2.put(android.ss.com.vboost.f.LEVEL_2, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_2));
        hashMap2.put(android.ss.com.vboost.f.LEVEL_1, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_1));
        hashMap2.put(android.ss.com.vboost.f.LEVEL_0, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_0));
        k.a().a(g.PLATFORM, CapabilityType.GPU_FREQ_MIN, hashMap2);
        HashMap hashMap3 = new HashMap();
        hashMap3.put(android.ss.com.vboost.f.LEVEL_9, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_9));
        hashMap3.put(android.ss.com.vboost.f.LEVEL_8, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_8));
        hashMap3.put(android.ss.com.vboost.f.LEVEL_7, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_7));
        hashMap3.put(android.ss.com.vboost.f.LEVEL_6, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_6));
        hashMap3.put(android.ss.com.vboost.f.LEVEL_5, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_5));
        hashMap3.put(android.ss.com.vboost.f.LEVEL_4, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_4));
        hashMap3.put(android.ss.com.vboost.f.LEVEL_3, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_3));
        hashMap3.put(android.ss.com.vboost.f.LEVEL_2, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_2));
        hashMap3.put(android.ss.com.vboost.f.LEVEL_1, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_1));
        hashMap3.put(android.ss.com.vboost.f.LEVEL_0, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_0));
        k.a().a(g.PLATFORM, CapabilityType.UFS_FREQ_MIN, hashMap3);
        HashMap hashMap4 = new HashMap();
        hashMap4.put(android.ss.com.vboost.f.LEVEL_9, new d(-20, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_9));
        hashMap4.put(android.ss.com.vboost.f.LEVEL_8, new d(-16, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_8));
        hashMap4.put(android.ss.com.vboost.f.LEVEL_7, new d(-12, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_7));
        hashMap4.put(android.ss.com.vboost.f.LEVEL_6, new d(-8, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_6));
        hashMap4.put(android.ss.com.vboost.f.LEVEL_5, new d(-4, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_5));
        hashMap4.put(android.ss.com.vboost.f.LEVEL_4, new d(0, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_4));
        hashMap4.put(android.ss.com.vboost.f.LEVEL_3, new d(4, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_3));
        hashMap4.put(android.ss.com.vboost.f.LEVEL_2, new d(8, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_2));
        hashMap4.put(android.ss.com.vboost.f.LEVEL_1, new d(12, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_1));
        hashMap4.put(android.ss.com.vboost.f.LEVEL_0, new d(19, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, g.PLATFORM, android.ss.com.vboost.f.LEVEL_0));
        k.a().a(g.PLATFORM, CapabilityType.TASK_PRIORITY, hashMap4);
    }

    private void e() {
        HashSet hashSet = new HashSet();
        if (a()) {
            hashSet.add(CapabilityType.CPU_FREQ_MIN);
            hashSet.add(CapabilityType.GPU_FREQ_MIN);
        }
        if (b()) {
            hashSet.add(CapabilityType.UFS_FREQ_MIN);
        }
        if (c()) {
            hashSet.add(CapabilityType.VIBRATE_ENHANCE);
        }
        hashSet.add(CapabilityType.PRESET_SCENE);
        hashSet.add(CapabilityType.TASK_PRIORITY);
        hashSet.add(CapabilityType.CPU_AFFINITY);
        a(hashSet);
        android.ss.com.vboost.a.a a2 = android.ss.com.vboost.a.a.a();
        this.f101b = a2;
        a2.a(hashSet);
        Iterator<CapabilityType> it = hashSet.iterator();
        while (it.hasNext()) {
            CapabilityType capabilityType = (CapabilityType) ZeusTransformUtils.preCheckCast(it.next(), CapabilityType.class, "com.byted.broadcast.lite");
            switch (AnonymousClass1.f103a[capabilityType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    android.ss.com.vboost.a.c cVar = new android.ss.com.vboost.a.c(false, 0, 0, true, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED, false, 0);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(cVar);
                    this.f101b.a(capabilityType, arrayList);
                    break;
                case 4:
                    this.f101b.a(new android.ss.com.vboost.a.d(-20, 19, 1));
                    break;
                case 5:
                    this.f101b.a(android.ss.com.vboost.a.b.BIND_CLUSTER);
                    break;
                case 6:
                case 7:
                    break;
                default:
                    android.ss.com.vboost.e.c.d(f100a, "PlatformProvider not support this capability " + capabilityType);
                    break;
            }
        }
    }

    @Override // android.ss.com.vboost.c.h
    public boolean b(CapabilityType capabilityType) {
        android.ss.com.vboost.a.a aVar = this.f101b;
        return aVar != null && aVar.b().contains(capabilityType);
    }

    @Override // android.ss.com.vboost.c.h
    public Object a(i iVar) {
        switch (AnonymousClass1.f103a[iVar.f108a.ordinal()]) {
            case 1:
                android.ss.com.vboost.b.d.a(iVar.f);
                break;
            case 2:
                android.ss.com.vboost.b.d.b(iVar.f);
                break;
            case 3:
                android.ss.com.vboost.b.d.c(iVar.f);
                break;
            case 4:
                if (iVar.f110c > 19 || iVar.f110c < -20) {
                    android.ss.com.vboost.e.c.c(f100a, "your request level is out of range:[-19,20]");
                }
                android.ss.com.vboost.e.c.a(f100a, "set tid:" + iVar.h + " to priority " + iVar.f110c);
                break;
            case 5:
                if (iVar.g == android.ss.com.vboost.c.GOLD || iVar.g == android.ss.com.vboost.c.SUPER) {
                    android.ss.com.vboost.e.c.a(f100a, "bind tid:" + iVar.h + " to big core");
                    break;
                } else if (iVar.g == android.ss.com.vboost.c.SILVER) {
                    android.ss.com.vboost.e.c.a(f100a, "bind tid:" + iVar.h + " to little core");
                    break;
                }
                break;
            case 6:
                d(iVar);
                break;
            case 7:
                c(iVar);
                break;
            default:
                android.ss.com.vboost.e.c.c(f100a, "Not implement this capability type by Platform provider!!!");
                break;
        }
        return 1;
    }

    @Override // android.ss.com.vboost.c.h
    public Object b(i iVar) {
        switch (AnonymousClass1.f103a[iVar.f108a.ordinal()]) {
            case 1:
            case 2:
            case 3:
                android.ss.com.vboost.b.d.b();
                break;
            case 4:
                android.ss.com.vboost.e.c.a(f100a, "reset tid:" + iVar.h + " priority");
                break;
            case 5:
                android.ss.com.vboost.e.c.a(f100a, "reset tid:" + iVar.h + " core bind");
                break;
            case 6:
                android.ss.com.vboost.b.j.a();
                break;
            case 7:
                android.ss.com.vboost.b.d.b();
                android.ss.com.vboost.e.c.b(f100a, "release boost for " + iVar.d.f111a.b());
                break;
            default:
                android.ss.com.vboost.e.c.c(f100a, "Not implement this capability type by Platform provider!!!");
                break;
        }
        return 1;
    }

    public int c(i iVar) {
        j jVar = iVar.d;
        String str = f100a;
        android.ss.com.vboost.e.c.b(str, "Platform provider process scene " + jVar.f111a.b());
        switch (AnonymousClass1.f104b[jVar.f111a.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_BIAS /* 30 */:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE /* 48 */:
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case 50:
            case CJPayImmersedStatusBarUtils.STATUS_BAR_ALPHA_20 /* 51 */:
            case 52:
            case 53:
            case 54:
            case 55:
                if (jVar.f112b == android.ss.com.vboost.h.BEGIN) {
                    android.ss.com.vboost.e.c.a(str, "begin boost for " + jVar.f111a.b());
                    android.ss.com.vboost.b.d.a();
                    return 1;
                }
                android.ss.com.vboost.e.c.a(str, "end boost for " + jVar.f111a.b());
                android.ss.com.vboost.b.d.b();
                return 1;
            default:
                android.ss.com.vboost.e.c.c(str, "this scene is not support!!!");
                return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlatformCapabilityProvider.java */
    /* renamed from: android.ss.com.vboost.c.f$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f103a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f104b;

        static {
            int[] iArr = new int[android.ss.com.vboost.e.values().length];
            f104b = iArr;
            try {
                iArr[android.ss.com.vboost.e.COMMON_APP_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f104b[android.ss.com.vboost.e.COMMON_WINDOW_SWITCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f104b[android.ss.com.vboost.e.COMMON_TAB_SWITCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f104b[android.ss.com.vboost.e.COMMON_CAMERA_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_GO_DUET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_GO_REACTION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_TAB_LIVING_LOAD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_TAB_NEARBY_LOAD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_TAB_FOLLOW_LOAD.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_TAB_SEARCH_LOAD.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_TAB_HOME_LOAD.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_TAB_FAMILIAR_LOAD.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_TAB_PUBLISH_LOAD.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_TAB_NOTIFICATION_LOAD.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_TAB_USER_LOAD.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_CONCURRENT_UPLOAD_COMPILE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_FEED_SCROLL.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_COMMENT_LOAD.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_TAB_MUSIC.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_15S_CAPTURE_START.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_LIVING_SCROLL.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_LIVING_ENTER_GIFT_PANEL.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f104b[android.ss.com.vboost.e.DY_LIVING_ENTER_GOODS_LIST.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f104b[android.ss.com.vboost.e.TO_FIRST_FRAME_DRAW.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f104b[android.ss.com.vboost.e.TO_TAB_SWITCH.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f104b[android.ss.com.vboost.e.TO_CLICK_NEWS.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f104b[android.ss.com.vboost.e.TO_SCROLL_NEWS.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f104b[android.ss.com.vboost.e.TO_VIDEO_FIRST_FRAME.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f104b[android.ss.com.vboost.e.TL_FIRST_FRAME_DRAW.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f104b[android.ss.com.vboost.e.TL_TAB_SWITCH.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f104b[android.ss.com.vboost.e.TL_CLICK_NEWS.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f104b[android.ss.com.vboost.e.TL_SCROLL_NEWS.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f104b[android.ss.com.vboost.e.DC_SCROLL_HOME.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f104b[android.ss.com.vboost.e.DC_TAB_SWITCH.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f104b[android.ss.com.vboost.e.DC_SCROLL_MOMENTS.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f104b[android.ss.com.vboost.e.DC_VIDEO_FIRST_DRAW.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_GO_DUET.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_GO_REACTION.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_TAB_LIVING_LOAD.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_TAB_NEARBY_LOAD.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_TAB_FOLLOW_LOAD.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_TAB_SEARCH_LOAD.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_TAB_HOME_LOAD.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_TAB_FAMILIAR_LOAD.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_TAB_PUBLISH_LOAD.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_TAB_NOTIFICATION_LOAD.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_TAB_USER_LOAD.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_CONCURRENT_UPLOAD_COMPILE.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_FEED_SCROLL.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_COMMENT_LOAD.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_TAB_MUSIC.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_15S_CAPTURE_START.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_LIVING_SCROLL.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_LIVING_ENTER_GIFT_PANEL.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f104b[android.ss.com.vboost.e.TT_LIVING_ENTER_GOODS_LIST.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            int[] iArr2 = new int[CapabilityType.values().length];
            f103a = iArr2;
            try {
                iArr2[CapabilityType.CPU_FREQ_MIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f103a[CapabilityType.GPU_FREQ_MIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f103a[CapabilityType.UFS_FREQ_MIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f103a[CapabilityType.TASK_PRIORITY.ordinal()] = 4;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f103a[CapabilityType.CPU_AFFINITY.ordinal()] = 5;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f103a[CapabilityType.VIBRATE_ENHANCE.ordinal()] = 6;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f103a[CapabilityType.PRESET_SCENE.ordinal()] = 7;
            } catch (NoSuchFieldError unused62) {
            }
        }
    }
}

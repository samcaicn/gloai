package com.bytedance.android.annie.c.fragment;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.byted.broadcast.lite.R;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.bridge.IShareInfoProvider;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.ICommonLifecycle;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.bridge.ICalendarProvider;
import com.bytedance.android.annie.bridge.method.InnerMethodCollection;
import com.bytedance.android.annie.c.dialog.BaseDialogFragment;
import com.bytedance.android.annie.c.fragment.flavor.AbsSubFragmentProxy;
import com.bytedance.android.annie.c.fragment.flavor.FlavorFactory;
import com.bytedance.android.annie.c.fragment.flavor.FlavorModel;
import com.bytedance.android.annie.c.fragment.flavor.fail.FailSubFragmentProxy;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.annie.card.base.IBaseLifecycleCallback;
import com.bytedance.android.annie.card.web.WebLifecycleCallback;
import com.bytedance.android.annie.card.web.base.ISecLinkHandler;
import com.bytedance.android.annie.param.AnnieContext;
import com.bytedance.android.annie.param.AnnieSchemeHelper;
import com.bytedance.android.annie.scheme.vo.BaseHybridParamVo;
import com.bytedance.android.annie.scheme.vo.CardParamVo;
import com.bytedance.android.annie.scheme.vo.FragmentParamVo;
import com.bytedance.android.annie.scheme.vo.PageType;
import com.bytedance.android.annie.scheme.vo.WebHybridParamVo;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.ability.AbilityService;
import com.bytedance.android.annie.service.ability.IScreenShotProvider;
import com.bytedance.android.annie.service.alog.ALogger;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.annie.service.share.IShareService;
import com.bytedance.android.annie.util.DigHoleScreenUtil;
import com.bytedance.android.annie.util.OrientationUtils;
import com.bytedance.android.annie.util.ResUtil;
import com.bytedance.android.annie.util.ScreenUtils;
import com.bytedance.android.annie.util.StatusBarUtils;
import com.bytedance.android.annie.view.ForceInterceptConstraintLayout;
import com.bytedance.android.annie.view.FullscreenVideoFrame;
import com.bytedance.android.annie.view.WebRiskHintView;
import com.bytedance.android.latch.Latch;
import com.bytedance.android.live.base.api.push.ILivePushWrapper;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.o;
import kotlin.ranges.RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AnnieFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0081\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0016*\u00013\b\u0016\u0018\u0000 \u008f\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u008f\u0002B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010r\u001a\u00020sH\u0002J\b\u0010t\u001a\u00020sH\u0002J\u0012\u0010u\u001a\u0004\u0018\u00010v2\u0006\u0010w\u001a\u00020,H\u0002J\b\u0010x\u001a\u00020sH\u0016J\b\u0010y\u001a\u00020sH\u0002J\b\u0010z\u001a\u00020sH\u0002J\b\u0010{\u001a\u00020sH\u0002J\b\u0010|\u001a\u00020sH\u0002J\b\u0010}\u001a\u00020sH\u0002J\b\u0010~\u001a\u00020sH\u0016J\b\u0010\u007f\u001a\u00020sH\u0016J\u001c\u0010\u0080\u0001\u001a\u00020v2\b\u0010\u0081\u0001\u001a\u00030\u0082\u00012\u0007\u0010\u0083\u0001\u001a\u00020,H\u0002J\u0012\u0010\u0084\u0001\u001a\u00020\u001b2\u0007\u0010\u0085\u0001\u001a\u00020\u001bH\u0002J\t\u0010\u0086\u0001\u001a\u00020sH\u0003J\t\u0010\u0087\u0001\u001a\u00020\tH\u0016J\u0010\u0010\u0088\u0001\u001a\u00020s2\u0007\u0010\u0089\u0001\u001a\u00020\tJ(\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u00142\u0007\u0010\u008b\u0001\u001a\u00020\u00142\u0014\u0010\u008c\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0\u008d\u0001J\u000b\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0014H\u0002J\u000b\u0010\u008f\u0001\u001a\u0004\u0018\u00010>H\u0016J\t\u0010\u0090\u0001\u001a\u00020\"H\u0002J\n\u0010\u0091\u0001\u001a\u00030\u0092\u0001H\u0002J\u0013\u0010\u0093\u0001\u001a\u00030\u0094\u00012\u0007\u0010\u0095\u0001\u001a\u00020\tH\u0002J\f\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0097\u0001H\u0002J\u0015\u0010\u0098\u0001\u001a\u00020s2\n\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u009a\u0001H\u0016J\u0012\u0010\u009b\u0001\u001a\u00020s2\u0007\u0010\u009c\u0001\u001a\u00020\u0014H\u0002J\u0012\u0010\u009d\u0001\u001a\u00020s2\u0007\u0010\u009e\u0001\u001a\u00020\"H\u0016J\u0013\u0010\u009f\u0001\u001a\u00020\t2\b\u0010 \u0001\u001a\u00030¡\u0001H\u0016J\u001c\u0010¢\u0001\u001a\u00020s2\u0007\u0010£\u0001\u001a\u00020\u00142\b\u0010¤\u0001\u001a\u00030¥\u0001H\u0002J\u0012\u0010¦\u0001\u001a\u00020s2\u0007\u0010£\u0001\u001a\u00020\u0014H\u0002J\u001c\u0010§\u0001\u001a\u00020s2\u0007\u0010£\u0001\u001a\u00020\u00142\b\u0010¤\u0001\u001a\u00030¥\u0001H\u0002J\u001c\u0010¨\u0001\u001a\u00020s2\u0007\u0010£\u0001\u001a\u00020\u00142\b\u0010¤\u0001\u001a\u00030¥\u0001H\u0002J\u001c\u0010©\u0001\u001a\u00020s2\u0007\u0010£\u0001\u001a\u00020\u00142\b\u0010¤\u0001\u001a\u00030¥\u0001H\u0002J\u001c\u0010ª\u0001\u001a\u00020s2\u0007\u0010£\u0001\u001a\u00020\u00142\b\u0010¤\u0001\u001a\u00030¥\u0001H\u0002J\u0015\u0010«\u0001\u001a\u00020s2\n\u0010¬\u0001\u001a\u0005\u0018\u00010¥\u0001H\u0002J\t\u0010\u00ad\u0001\u001a\u00020sH\u0002J\u001c\u0010®\u0001\u001a\u00020s2\u0007\u0010£\u0001\u001a\u00020\u00142\b\u0010¤\u0001\u001a\u00030¥\u0001H\u0002J\u0012\u0010¯\u0001\u001a\u00020s2\u0007\u0010£\u0001\u001a\u00020\u0014H\u0002J\u0014\u0010°\u0001\u001a\u00020s2\t\u0010±\u0001\u001a\u0004\u0018\u00010>H\u0016J\u0007\u0010²\u0001\u001a\u00020\tJ\t\u0010³\u0001\u001a\u00020\tH\u0002J\u0013\u0010´\u0001\u001a\u00020s2\b\u0010µ\u0001\u001a\u00030¶\u0001H\u0002J\u0011\u0010·\u0001\u001a\u00020s2\b\u0010µ\u0001\u001a\u00030¶\u0001J\t\u0010¸\u0001\u001a\u00020\tH\u0002J\t\u0010¹\u0001\u001a\u00020\tH\u0004J\u0015\u0010º\u0001\u001a\u00020s2\n\u0010»\u0001\u001a\u0005\u0018\u00010¼\u0001H\u0016J'\u0010½\u0001\u001a\u00020s2\u0007\u0010¾\u0001\u001a\u00020\"2\u0007\u0010¿\u0001\u001a\u00020\"2\n\u0010À\u0001\u001a\u0005\u0018\u00010Á\u0001H\u0016J\u0013\u0010Â\u0001\u001a\u00020s2\b\u0010Ã\u0001\u001a\u00030Ä\u0001H\u0016J\u0015\u0010Å\u0001\u001a\u00020s2\n\u0010»\u0001\u001a\u0005\u0018\u00010¼\u0001H\u0016J-\u0010Æ\u0001\u001a\u0004\u0018\u00010\u00142\b\u0010Ç\u0001\u001a\u00030È\u00012\n\u0010É\u0001\u001a\u0005\u0018\u00010Ê\u00012\n\u0010»\u0001\u001a\u0005\u0018\u00010¼\u0001H\u0016J\t\u0010Ë\u0001\u001a\u00020sH\u0016J\t\u0010Ì\u0001\u001a\u00020sH\u0016J\u0010\u0010Í\u0001\u001a\u00020s2\u0007\u0010\u009e\u0001\u001a\u00020\"J\u001a\u0010Î\u0001\u001a\u00020s2\u0007\u0010Ï\u0001\u001a\u00020\u00142\b\u0010Ð\u0001\u001a\u00030Ñ\u0001J\t\u0010Ò\u0001\u001a\u00020sH\u0002J\t\u0010Ó\u0001\u001a\u00020sH\u0016J5\u0010Ô\u0001\u001a\u00020s2\u0007\u0010¾\u0001\u001a\u00020\"2\u0011\u0010Õ\u0001\u001a\f\u0012\u0007\b\u0001\u0012\u00030\u0094\u00010Ö\u00012\b\u0010×\u0001\u001a\u00030Ø\u0001H\u0016¢\u0006\u0003\u0010Ù\u0001J\t\u0010Ú\u0001\u001a\u00020sH\u0016J\t\u0010Û\u0001\u001a\u00020sH\u0016J\t\u0010Ü\u0001\u001a\u00020sH\u0002J\t\u0010Ý\u0001\u001a\u00020\tH\u0016J\u0010\u0010Þ\u0001\u001a\u00020s2\u0007\u0010\u0095\u0001\u001a\u00020\tJ\t\u0010ß\u0001\u001a\u00020sH\u0016J\u0014\u0010à\u0001\u001a\u00020s2\t\u0010á\u0001\u001a\u0004\u0018\u00010\u0014H\u0002J\u0013\u0010â\u0001\u001a\u00020s2\b\u0010ã\u0001\u001a\u00030ä\u0001H\u0002J\u0014\u0010å\u0001\u001a\u00020s2\t\u0010á\u0001\u001a\u0004\u0018\u00010\u0014H\u0002J\u0010\u0010æ\u0001\u001a\u00020s2\u0007\u0010ç\u0001\u001a\u00020DJ\u0014\u0010è\u0001\u001a\u00020s2\t\u0010á\u0001\u001a\u0004\u0018\u00010\u0014H\u0002J\u0014\u0010é\u0001\u001a\u00020s2\t\u0010á\u0001\u001a\u0004\u0018\u00010\u0014H\u0002J\t\u0010ê\u0001\u001a\u00020sH\u0016J\t\u0010ë\u0001\u001a\u00020sH\u0002J\u001d\u0010ì\u0001\u001a\u00020s2\u0007\u0010í\u0001\u001a\u00020\t2\t\b\u0002\u0010î\u0001\u001a\u00020\"H\u0002J\u0012\u0010ï\u0001\u001a\u00020s2\u0007\u0010\u0095\u0001\u001a\u00020\tH\u0002J\u0010\u0010ð\u0001\u001a\u00020s2\u0007\u0010ñ\u0001\u001a\u00020\u0010J\u0012\u0010ò\u0001\u001a\u00020s2\t\u0010ó\u0001\u001a\u0004\u0018\u00010\u0012J\u0015\u0010ô\u0001\u001a\u00020s2\n\u0010õ\u0001\u001a\u0005\u0018\u00010¼\u0001H\u0016J\u0007\u0010ö\u0001\u001a\u00020sJ\u0012\u0010÷\u0001\u001a\u00020s2\u0007\u0010ø\u0001\u001a\u00020\tH\u0016J&\u0010÷\u0001\u001a\u00020s2\u0007\u0010\u0089\u0001\u001a\u00020\t2\b\u0010ù\u0001\u001a\u00030\u0094\u00012\b\u0010À\u0001\u001a\u00030ú\u0001H\u0002J\u0012\u0010û\u0001\u001a\u00020s2\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u001bJ\u0013\u0010ü\u0001\u001a\u00020s2\b\u0010ý\u0001\u001a\u00030\u0094\u0001H\u0016J\u0012\u0010þ\u0001\u001a\u00020s2\u0007\u0010ÿ\u0001\u001a\u00020<H\u0016J\u0011\u0010\u0080\u0002\u001a\u00020s2\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0012\u0010\u0081\u0002\u001a\u00020s2\u0007\u0010\u0082\u0002\u001a\u00020cH\u0016J\u0013\u0010\u0083\u0002\u001a\u00020s2\b\u0010\u0084\u0002\u001a\u00030Ñ\u0001H\u0016J1\u0010\u0083\u0002\u001a\u00020s2\b\u0010\u0085\u0002\u001a\u00030Ñ\u00012\b\u0010\u0086\u0002\u001a\u00030Ñ\u00012\b\u0010\u0087\u0002\u001a\u00030Ñ\u00012\b\u0010\u0088\u0002\u001a\u00030Ñ\u0001H\u0016J\u0010\u0010\u0089\u0002\u001a\u00020s2\u0007\u0010\u008a\u0002\u001a\u00020\tJ\u001f\u0010\u008b\u0002\u001a\u00020s2\t\u0010á\u0001\u001a\u0004\u0018\u00010\u00142\t\b\u0001\u0010\u008c\u0002\u001a\u00020\"H\u0002J\u0013\u0010\u008d\u0002\u001a\u00020s2\b\u0010\u008e\u0002\u001a\u00030Ñ\u0001H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\n \u000b*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001c\u0010+\u001a\u0004\u0018\u00010,X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020302X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000105X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010=\u001a\u0004\u0018\u00010>X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010A\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010B\u001a\b\u0012\u0004\u0012\u00020D0CX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010E\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010F\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010G\u001a\u00020\tX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\u0010\u0010L\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010N\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010O\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010P\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bQ\u0010RR\u0010\u0010U\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010V\u001a\u0004\u0018\u00010WX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010X\u001a\u0004\u0018\u00010YX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010Z\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010[\u001a\u0004\u0018\u00010\\X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010_\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010`\u001a\u0004\u0018\u00010aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010b\u001a\u0004\u0018\u00010cX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010d\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bg\u0010T\u001a\u0004\be\u0010fR\u0010\u0010h\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010i\u001a\u0004\u0018\u00010jX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010m\u001a\u0004\u0018\u00010nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020qX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0090\u0002"}, d2 = {"Lcom/bytedance/android/annie/container/fragment/AnnieFragment;", "Lcom/bytedance/android/annie/api/container/HybridFragment;", "Lcom/bytedance/android/annie/api/bridge/IShareInfoProvider;", "Lcom/bytedance/android/annie/container/fragment/bridge/ICancelLoadingListener;", "Lcom/bytedance/common/utility/collection/WeakHandler$IHandler;", "()V", "configModel", "Lcom/bytedance/android/annie/container/fragment/flavor/FlavorModel;", "containerVisible", "", "disableWebViewLoad", "kotlin.jvm.PlatformType", "Ljava/lang/Boolean;", "latchProcess", "Lcom/bytedance/android/latch/Latch$Process;", "mActionListener", "Lcom/bytedance/android/annie/api/container/HybridFragment$IActionListener;", "mAnnieContext", "Lcom/bytedance/android/annie/param/AnnieContext;", "mBaseBarBackView", "Landroid/view/View;", "mBaseBarCloseView", "mBaseBarShareView", "mCalendarMethodProvider", "Lcom/bytedance/android/annie/bridge/ICalendarProvider;", "mClearHistory", "mCommonLifecycle", "Lcom/bytedance/android/annie/api/monitor/ICommonLifecycle;", "mCustomLayout", "Lcom/bytedance/android/annie/view/FullscreenVideoFrame;", "mCustomView", "mCustomViewCallback", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "mExtraHeight", "", "mFailSubFragmentProxy", "Lcom/bytedance/android/annie/container/fragment/flavor/AbsSubFragmentProxy;", "mFloatView", "Landroid/widget/FrameLayout;", "getMFloatView", "()Landroid/widget/FrameLayout;", "setMFloatView", "(Landroid/widget/FrameLayout;)V", "mFragmentParams", "Lcom/bytedance/android/annie/scheme/vo/FragmentParamVo;", "getMFragmentParams", "()Lcom/bytedance/android/annie/scheme/vo/FragmentParamVo;", "setMFragmentParams", "(Lcom/bytedance/android/annie/scheme/vo/FragmentParamVo;)V", "mGlobalLayoutListener", "Lkotlin/Lazy;", "com/bytedance/android/annie/container/fragment/AnnieFragment$mGlobalLayoutListener$1$1", "mHandler", "Lcom/bytedance/common/utility/collection/WeakHandler;", "mHybridCardBgColor", "mHybridCardScrollY", "mIndicatorView", "mIsError", "mIsFullScreenPopup", "mJSBridgeListener", "Lcom/bytedance/android/annie/api/card/IHybridComponent$IJSBridgeListener;", "mJsbShareInfo", "Lcom/bytedance/android/annie/api/bridge/ShareInfo;", "mKeyboardShown", "mLastPaddingTop", "mLatchProcess", "mLifecycleListeners", "", "Lcom/bytedance/android/annie/api/container/HybridFragment$ILifeCycleListener;", "mLoadingLayout", "mLoadingSubFragmentProxy", "mModStatusBar", "getMModStatusBar", "()Z", "setMModStatusBar", "(Z)V", "mNavBar", "mNavBarBackView", "mNavBarCloseView", "mNavBarFragmentProxy", "mNavBarHeight", "getMNavBarHeight", "()I", "mNavBarHeight$delegate", "Lkotlin/Lazy;", "mNavBarShareView", "mNavBarTitleView", "Landroid/widget/TextView;", "mOnLayoutChangeListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "mParentView", "mPreDrawListener", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "mPreviousHeight", "mPullUpState", "mRootView", "mScreenShotProvider", "Lcom/bytedance/android/annie/service/ability/IScreenShotProvider;", "mScrollListenerI", "Lcom/bytedance/android/annie/api/card/IHybridComponent$IOnScrollChangeListener;", "mShareInfo", "getMShareInfo", "()Lcom/bytedance/android/annie/api/bridge/ShareInfo;", "mShareInfo$delegate", "mTitleBarContainer", "mWebRiskHintView", "Lcom/bytedance/android/annie/view/WebRiskHintView;", "preLength", "profileShown", "subscribe", "Lio/reactivex/disposables/Disposable;", "visibleChangeByApp", "visibleChangeDisposes", "Lio/reactivex/disposables/CompositeDisposable;", "adapterVo", "", "addCardAndBindEvent", "addHybridCard", "Lcom/bytedance/android/annie/card/AnnieCard;", "fragmentParamVo", "back", "bindCustomLayoutEvent", "bindEvent", "bindKeyboardEvent", "bindRetryEvent", "bindTitleEvent", "cancelLoading", ILivePushWrapper.ClickTypeWrapper.CLOSE, "createCard", "context", "Landroid/content/Context;", "paramVo", "createFragmentProxyCommonLifecycle", "commonLifecycle", "delaySafeRegisterScreenCaptureListener", "disableDragDown", "enableClose", "enable", "findViewRecursive", "v", "predicate", "Lkotlin/Function1;", "getParentView", "getShareInfo", "getSoftInputMode", "getUgPadSceneLayoutParams", "Landroid/widget/FrameLayout$LayoutParams;", "getVisibleChangeReason", "", "visible", "getWindow", "Landroid/view/Window;", "handleMsg", NotificationCompat.CATEGORY_MESSAGE, "Landroid/os/Message;", "handleNestedScrollWithVp", "lynxview", "handlePullStateChange", "state", "inIgnoreArea", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "initBaseTitleBar", "rootView", "baseHybridParamVo", "Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;", "initCustomLayout", "initFailView", "initIndicator", "initLoadingView", "initNavBar", "initRiskBanner", "it", "initStatusBar", "initTitleBar", "initUi", "injectShareInfo", "shareInfo", "isFullScreen", "isUgPadScene", "loadShareInfo", "webView", "Landroid/webkit/WebView;", "loadShareInfoSafely", "needAdapterKeyboard", "needAdapterStatusBarColor", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onDetach", "onDialogPullUpStateChange", "onDialogSlide", "bottomSheet", "slideOffset", "", "onHideCustomView", "onPause", "onRequestPermissionsResult", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onResume", "onStop", "parseArgs", "pullUpAdapterStatusBar", "realVisibleChange", "refreshFromShare", "registerBackEvent", "view", "registerBridge", "manager", "Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "registerCloseEvent", "registerLifecycleListener", "lifecycleListener", "registerNavBarShareEvent", "registerShareEvent", "release", "removeKeyboardListener", "sendKeyboardJsEvent", "isVisible", "keyboardHeight", "sendVisibleChangeEvent", "setActionListener", "actionListener", "setAnnieContext", "annieContext", "setArguments", "args", "setBackViewVisibility", "setCloseByGesture", "closeByGesture", "eventName", "Lorg/json/JSONObject;", "setCommonLifecycle", "setHybridTitle", "title", "setJSBridgeListener", "listener", "setLatchProcess", "setOnScrollChangeListener", "l", "setRadius", "radius", "topLeft", "topRight", "bottomRight", "bottomLeft", "setShowTopClose", "showClose", "setViewDrawable", "iconDrawableId", "updateTitleBarContainerUi", "percent", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.c.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class AnnieFragment extends HybridFragment implements IShareInfoProvider, WeakHandler.IHandler {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1275a = new a(null);
    private WebRiskHintView B;
    private Disposable C;
    private ShareInfo E;
    private HybridFragment.a F;
    private IHybridComponent.d H;
    private IHybridComponent.c I;
    private int J;
    private boolean K;
    private int L;
    private ICalendarProvider N;
    private ViewTreeObserver.OnGlobalLayoutListener O;
    private boolean P;
    private View Q;
    private IScreenShotProvider S;
    private View U;
    private int W;
    private int X;
    private FrameLayout Y;
    private boolean Z;
    private ViewTreeObserver.OnPreDrawListener aa;
    private final Boolean ab;
    private boolean ac;
    private boolean ad;
    private final CompositeDisposable ae;
    private HashMap af;

    /* renamed from: b, reason: collision with root package name */
    private FragmentParamVo f1276b;

    /* renamed from: c, reason: collision with root package name */
    private ICommonLifecycle f1277c;
    private Latch.d d;
    private AnnieContext e;
    private View f;
    private View g;
    private View h;
    private View i;
    private View j;
    private View k;
    private View l;
    private View m;
    private TextView n;
    private View o;
    private AbsSubFragmentProxy p;
    private boolean r;
    private int s;
    private AbsSubFragmentProxy t;
    private View u;
    private AbsSubFragmentProxy v;
    private FullscreenVideoFrame w;
    private View x;
    private WebChromeClient.CustomViewCallback y;
    private WeakHandler z;
    private FlavorModel q = new FlavorModel(false, false);
    private boolean A = true;
    private final kotlin.g D = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(u.f1327a, Function0.class, "com.byted.broadcast.lite"));
    private List<HybridFragment.b> G = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    private final kotlin.g<s.AnonymousClass1> M = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new s(), Function0.class, "com.byted.broadcast.lite"));
    private int R = -1;
    private int T = -1;
    private final kotlin.g V = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(t.f1326a, Function0.class, "com.byted.broadcast.lite"));

    /* JADX INFO: Access modifiers changed from: private */
    public final ShareInfo r() {
        return (ShareInfo) ZeusTransformUtils.preCheckCast(this.D.a(), ShareInfo.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int s() {
        return ((Number) ZeusTransformUtils.preCheckCast(this.V.a(), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    public boolean a(MotionEvent motionEvent) {
        kotlin.jvm.internal.l.d(motionEvent, NotificationCompat.CATEGORY_EVENT);
        return false;
    }

    public void b(int i2) {
    }

    public View c(int i2) {
        if (this.af == null) {
            this.af = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.af.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.af.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void handleMsg(Message msg) {
    }

    public boolean o() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        q();
    }

    public void q() {
        HashMap hashMap = this.af;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "kotlin.jvm.PlatformType", "invoke", "com/bytedance/android/annie/container/fragment/AnnieFragment$setCloseByGesture$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$ac */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class ac extends kotlin.jvm.internal.m implements Function1<KeyEvent, Boolean> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1286b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ JSONObject f1287c;
        final /* synthetic */ boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        ac(String str, JSONObject jSONObject, boolean z) {
            super(1);
            this.f1286b = str;
            this.f1287c = jSONObject;
            this.d = z;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a((KeyEvent) ZeusTransformUtils.preCheckCast(obj, KeyEvent.class, "com.byted.broadcast.lite")));
        }

        public final boolean a(KeyEvent keyEvent) {
            kotlin.jvm.internal.l.b(keyEvent, NotificationCompat.CATEGORY_EVENT);
            if (keyEvent.getKeyCode() != 4) {
                return false;
            }
            IHybridComponent g = AnnieFragment.this.getF955a();
            if (g != null) {
                g.a(this.f1286b, (String) this.f1287c);
            }
            return !this.d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d extends kotlin.jvm.internal.m implements Function0<kotlin.ab> {
        d() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return kotlin.ab.a;
        }

        public final void a() {
            IHybridComponent g = AnnieFragment.this.getF955a();
            if (g != null) {
                IHybridComponent.a.a(g, (String) null, (Map) null, 3, (Object) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class j<T> implements Consumer<Long> {
        j() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            IScreenShotProvider iScreenShotProvider = AnnieFragment.this.S;
            if (iScreenShotProvider != null) {
                iScreenShotProvider.a(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class k<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final k f1309a = new k();

        k() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            ALogger.f1693a.a("AnnieFragment", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class m extends kotlin.jvm.internal.m implements Function1<View, Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public static final m f1314a = new m();

        m() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return Boolean.valueOf(a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite")));
        }

        public final boolean a(View view) {
            kotlin.jvm.internal.l.d(view, "v");
            return ZeusTransformUtils.instanceOf(view, ViewPager.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "value", "", "kotlin.jvm.PlatformType", "onReceiveValue"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class o<T> implements ValueCallback<String> {
        o() {
        }

        @Override // android.webkit.ValueCallback
        public /* synthetic */ void onReceiveValue(String str) {
            a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }

        public final void a(String str) {
            AnnieFragment.this.r().a(AnnieFragmentHelper.a(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "value", "", "kotlin.jvm.PlatformType", "onReceiveValue"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class p<T> implements ValueCallback<String> {
        p() {
        }

        @Override // android.webkit.ValueCallback
        public /* synthetic */ void onReceiveValue(String str) {
            a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }

        public final void a(String str) {
            AnnieFragment.this.r().c(AnnieFragmentHelper.a(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "value", "", "kotlin.jvm.PlatformType", "onReceiveValue"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class q<T> implements ValueCallback<String> {
        q() {
        }

        @Override // android.webkit.ValueCallback
        public /* synthetic */ void onReceiveValue(String str) {
            a((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
        }

        public final void a(String str) {
            AnnieFragment.this.r().d(AnnieFragmentHelper.a(str));
        }
    }

    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class t extends kotlin.jvm.internal.m implements Function0<Integer> {

        /* renamed from: a, reason: collision with root package name */
        public static final t f1326a = new t();

        t() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            return Integer.valueOf(a());
        }

        public final int a() {
            return ResUtil.f1589a.a(44);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$w */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class w<T> implements Consumer<Integer> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f1331b;

        w(boolean z) {
            this.f1331b = z;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, "com.byted.broadcast.lite"));
        }

        public final void a(Integer num) {
            IHybridComponent g = AnnieFragment.this.getF955a();
            if (g != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("visible", this.f1331b);
                jSONObject.put("source", AnnieFragment.this.f(this.f1331b));
                g.a("pageVisibilityChange", (String) jSONObject);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$x */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class x<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final x f1332a = new x();

        x() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            ALogger.f1693a.a("AnnieFragment", th);
        }
    }

    public AnnieFragment() {
        com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.K;
        kotlin.jvm.internal.l.b(dVar, "AnnieConfigSettingKeys.D…E_WEB_VIEW_RETRY_RESOURCE");
        this.ab = (Boolean) ZeusTransformUtils.preCheckCast(dVar.a(), Boolean.class, "com.byted.broadcast.lite");
        this.ac = true;
        this.ae = new CompositeDisposable();
    }

    public static final /* synthetic */ void a(AnnieFragment annieFragment, WebChromeClient.CustomViewCallback customViewCallback) {
        annieFragment.y = (WebChromeClient.CustomViewCallback) ZeusTransformUtils.wrapperContextForParams(customViewCallback, WebChromeClient.CustomViewCallback.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ void a(AnnieFragment annieFragment, IJSBridgeManager iJSBridgeManager) {
        annieFragment.a((IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: k, reason: from getter */
    public final FragmentParamVo getF1276b() {
        return this.f1276b;
    }

    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/api/bridge/ShareInfo;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$u */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class u extends kotlin.jvm.internal.m implements Function0<ShareInfo> {

        /* renamed from: a, reason: collision with root package name */
        public static final u f1327a = new u();

        u() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ShareInfo invoke() {
            return new ShareInfo();
        }
    }

    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\t\n\u0000\n\u0002\b\u0003*\u0001\u0001\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "com/bytedance/android/annie/container/fragment/AnnieFragment$mGlobalLayoutListener$1$1", "invoke", "()Lcom/bytedance/android/annie/container/fragment/AnnieFragment$mGlobalLayoutListener$1$1;"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class s extends kotlin.jvm.internal.m implements Function0<AnonymousClass1> {
        s() {
            super(0);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.annie.c.b.a$s$1] */
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AnonymousClass1 invoke() {
            return new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.android.annie.c.b.a.s.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    int height;
                    ViewTreeObserver viewTreeObserver;
                    Resources resources;
                    Configuration configuration;
                    FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                    Integer num = null;
                    if ((fragmentActivity == null || (resources = ZeusTransformUtils.getResources(fragmentActivity, "com.byted.broadcast.lite")) == null || (configuration = resources.getConfiguration()) == null || configuration.orientation != 2) ? false : true) {
                        View view = AnnieFragment.this.getView();
                        if (view != null) {
                            height = view.getWidth();
                            num = Integer.valueOf(height);
                        }
                    } else {
                        View view2 = AnnieFragment.this.getView();
                        if (view2 != null) {
                            height = view2.getHeight();
                            num = Integer.valueOf(height);
                        }
                    }
                    int intValue = num != null ? num.intValue() : 0;
                    if (AnnieFragment.this.L == 0) {
                        AnnieFragment.this.L = intValue;
                        return;
                    }
                    if (AnnieFragment.this.L != intValue) {
                        AnnieFragment.this.K = true;
                        AbsSubFragmentProxy absSubFragmentProxy = AnnieFragment.this.t;
                        if (absSubFragmentProxy != null) {
                            absSubFragmentProxy.c();
                        }
                        View view3 = AnnieFragment.this.getView();
                        if (view3 == null || (viewTreeObserver = view3.getViewTreeObserver()) == null) {
                            return;
                        }
                        viewTreeObserver.removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast(this, ViewTreeObserver.OnGlobalLayoutListener.class, "com.byted.broadcast.lite"));
                    }
                }
            };
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        if (!AnnieEnv.f1249c.j()) {
            super.onCreate(savedInstanceState);
            return;
        }
        super.onCreate(savedInstanceState);
        this.z = new WeakHandler((WeakHandler.IHandler) ZeusTransformUtils.preCheckCast(this, WeakHandler.IHandler.class, "com.byted.broadcast.lite"));
        w();
        x();
        y();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        ViewTreeObserver viewTreeObserver;
        kotlin.jvm.internal.l.d(inflater, "inflater");
        View inflate = ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.annie_hybrid_fragment, "layout", "annie_hybrid_fragment"), container, false, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(inflate, "rootView");
        a(inflate);
        if (this.q.getIsLynx() && (viewTreeObserver = inflate.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast(this.M.a(), ViewTreeObserver.OnGlobalLayoutListener.class, "com.byted.broadcast.lite"));
        }
        this.g = inflate;
        this.Y = (FrameLayout) ZeusTransformUtils.preCheckCast(inflate.findViewById(ZeusTransformUtils.mapRes(R.id.float_window_layout, "id", "float_window_layout")), FrameLayout.class, "com.byted.broadcast.lite");
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        if (((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        FragmentParamVo fragmentParamVo = this.f1276b;
        if (fragmentParamVo != null) {
            a((IHybridComponent) ZeusTransformUtils.preCheckCast(a(fragmentParamVo), IHybridComponent.class, "com.byted.broadcast.lite"));
            AnnieFragmentManager.a(getF1344b(), this);
            a(fragmentParamVo.getF1566c());
            if (fragmentParamVo.getF1566c() != null) {
                a(!r0.getForbidRightBack());
            }
        }
        AbilityService.f1692a.a((HybridFragment) ZeusTransformUtils.preCheckCast(this, HybridFragment.class, "com.byted.broadcast.lite"));
        AbilityService.f1692a.b((HybridFragment) ZeusTransformUtils.preCheckCast(this, HybridFragment.class, "com.byted.broadcast.lite"));
        K();
    }

    private final int u() {
        BaseHybridParamVo f1566c;
        FragmentParamVo fragmentParamVo = this.f1276b;
        if (fragmentParamVo == null || (f1566c = fragmentParamVo.getF1566c()) == null) {
            return -1;
        }
        return f1566c.getO() >= 0 ? f1566c.getO() : f1566c.getN() ? 48 : -1;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        Window G;
        super.onActivityCreated(savedInstanceState);
        int u2 = u();
        if (u2 >= 0 && (G = G()) != null) {
            G.setSoftInputMode(u2);
        }
        com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.B;
        kotlin.jvm.internal.l.b(dVar, "AnnieConfigSettingKeys.ENABLE_FIX_SCREEN_HEIGHT");
        Boolean a2 = dVar.a();
        kotlin.jvm.internal.l.b(a2, "AnnieConfigSettingKeys.E…E_FIX_SCREEN_HEIGHT.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && p()) {
            View H = H();
            if (H != null) {
                this.aa = (ViewTreeObserver.OnPreDrawListener) ZeusTransformUtils.preCheckCast(new v(H, this), ViewTreeObserver.OnPreDrawListener.class, "com.byted.broadcast.lite");
                H.getViewTreeObserver().addOnPreDrawListener(this.aa);
                return;
            } else {
                t();
                return;
            }
        }
        t();
    }

    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004¸\u0006\u0000"}, d2 = {"com/bytedance/android/annie/container/fragment/AnnieFragment$onActivityCreated$2$1", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "onPreDraw", "", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$v */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class v implements ViewTreeObserver.OnPreDrawListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f1328a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AnnieFragment f1329b;

        v(View view, AnnieFragment annieFragment) {
            this.f1328a = view;
            this.f1329b = annieFragment;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.f1328a.getViewTreeObserver().removeOnPreDrawListener((ViewTreeObserver.OnPreDrawListener) ZeusTransformUtils.preCheckCast(this, ViewTreeObserver.OnPreDrawListener.class, "com.byted.broadcast.lite"));
            this.f1329b.t();
            return true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.G, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            ((HybridFragment.b) ZeusTransformUtils.preCheckCast(it.next(), HybridFragment.b.class, "com.byted.broadcast.lite")).a(requestCode, resultCode, data);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(Bundle args) {
        if ((args != null ? (FragmentParamVo) ZeusTransformUtils.preCheckCast(args.getParcelable("hybrid_common_vo"), FragmentParamVo.class, "com.byted.broadcast.lite") : null) != null) {
            super.setArguments(args);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public void b_() {
        super.b_();
        this.G.clear();
    }

    private final void v() {
        View view = this.Q;
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            kotlin.jvm.internal.l.b(viewTreeObserver, "it.viewTreeObserver");
            if (viewTreeObserver == null || !viewTreeObserver.isAlive() || this.O == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 16) {
                viewTreeObserver.removeOnGlobalLayoutListener(this.O);
            } else {
                viewTreeObserver.removeGlobalOnLayoutListener(this.O);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        View view;
        ViewTreeObserver viewTreeObserver;
        View view2;
        ViewTreeObserver viewTreeObserver2;
        super.onDestroy();
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.aa;
        if (onPreDrawListener != null && (view2 = this.Q) != null && (viewTreeObserver2 = view2.getViewTreeObserver()) != null) {
            viewTreeObserver2.removeOnPreDrawListener(onPreDrawListener);
        }
        if (this.q.getIsLynx() && (view = this.g) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener((ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast(this.M.a(), ViewTreeObserver.OnGlobalLayoutListener.class, "com.byted.broadcast.lite"));
        }
        if (n() && AnnieEnv.f1249c.j() && AnnieEnv.f1249c.e().getF981c() && this.Z) {
            com.bytedance.android.annie.util.g.b((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
            this.Z = false;
        }
        AnnieFragmentManager.c(getF1344b());
        v();
        b_();
    }

    private final void w() {
        BaseHybridParamVo f1566c;
        Bundle arguments = getArguments();
        FragmentParamVo fragmentParamVo = arguments != null ? (FragmentParamVo) ZeusTransformUtils.preCheckCast(arguments.getParcelable("hybrid_common_vo"), FragmentParamVo.class, "com.byted.broadcast.lite") : null;
        if (!ZeusTransformUtils.instanceOf(fragmentParamVo, FragmentParamVo.class)) {
            fragmentParamVo = null;
        }
        this.f1276b = fragmentParamVo;
        this.q = new FlavorModel((fragmentParamVo != null ? fragmentParamVo.getF1564a() : null) != null, AnnieEnv.f1249c.d().getF982a());
        FragmentParamVo fragmentParamVo2 = this.f1276b;
        if (fragmentParamVo2 == null || (f1566c = fragmentParamVo2.getF1566c()) == null) {
            return;
        }
        this.s = AnnieFragmentHelper.a(f1566c.getWebBgColor(), f1566c.getBundleWebBgColor(), Color.parseColor("#00000000"));
    }

    private final void a(View view) {
        BaseHybridParamVo f1566c;
        FragmentParamVo fragmentParamVo = this.f1276b;
        if (fragmentParamVo != null && (f1566c = fragmentParamVo.getF1566c()) != null) {
            c(view, f1566c);
            d(view, f1566c);
            e(view, f1566c);
            f(view, f1566c);
            b(view);
        }
        z();
    }

    private final void a(BaseHybridParamVo baseHybridParamVo) {
        com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.j;
        kotlin.jvm.internal.l.b(dVar, "AnnieConfigSettingKeys.L…_ENABLE_HYBRID_SEC_BANNER");
        Boolean a2 = dVar.a();
        kotlin.jvm.internal.l.b(a2, "AnnieConfigSettingKeys.L…E_HYBRID_SEC_BANNER.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            if (kotlin.jvm.internal.l.a(baseHybridParamVo != null ? baseHybridParamVo.getIsOutUrl() : null, true)) {
                IHybridComponent g2 = getF955a();
                if (ZeusTransformUtils.instanceOf(g2 != null ? g2.getHybridView() : null, ISecLinkHandler.class)) {
                    IHybridComponent g3 = getF955a();
                    View hybridView = g3 != null ? g3.getHybridView() : null;
                    if (hybridView == null) {
                        throw new kotlin.u("null cannot be cast to non-null type com.bytedance.android.annie.card.web.base.ISecLinkHandler");
                    }
                    ((ISecLinkHandler) ZeusTransformUtils.preCheckCast(hybridView, ISecLinkHandler.class, "com.byted.broadcast.lite")).setCallback((com.bytedance.e.c.a_.d) ZeusTransformUtils.preCheckCast(new n(), com.bytedance.e.c.a_.d.class, "com.byted.broadcast.lite"));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "webView", "Landroid/webkit/WebView;", "kotlin.jvm.PlatformType", "response", "Lcom/bytedance/webx/seclink/request/CheckUrlResponse;", "onGetSecLinkCheckResult"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class n implements com.bytedance.e.c.a_.d {
        n() {
        }

        public final void a(WebView webView, final com.bytedance.e.c.d.b bVar) {
            WeakHandler weakHandler = AnnieFragment.this.z;
            if (weakHandler != null) {
                weakHandler.post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.annie.c.b.a.n.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.bytedance.e.c.d.b bVar2 = bVar;
                        if (bVar2 == null || !bVar2.e() || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(bVar.f(), CharSequence.class, "com.byted.broadcast.lite"))) {
                            WebRiskHintView webRiskHintView = AnnieFragment.this.B;
                            if (webRiskHintView != null) {
                                webRiskHintView.post((Runnable) ZeusTransformUtils.preCheckCast(new Runnable() { // from class: com.bytedance.android.annie.c.b.a.n.1.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        WebRiskHintView webRiskHintView2 = AnnieFragment.this.B;
                                        if (webRiskHintView2 != null) {
                                            webRiskHintView2.setVisibility(8);
                                        }
                                    }
                                }, Runnable.class, "com.byted.broadcast.lite"));
                                return;
                            }
                            return;
                        }
                        WebRiskHintView webRiskHintView2 = AnnieFragment.this.B;
                        if (webRiskHintView2 != null) {
                            webRiskHintView2.setVisibility(0);
                        }
                        WebRiskHintView webRiskHintView3 = AnnieFragment.this.B;
                        if (webRiskHintView3 != null) {
                            String f = bVar.f();
                            kotlin.jvm.internal.l.b(f, "response.bannerText");
                            webRiskHintView3.a(f);
                        }
                    }
                }, Runnable.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final void x() {
        FragmentParamVo fragmentParamVo;
        BaseHybridParamVo f1566c;
        if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || (fragmentParamVo = this.f1276b) == null || (f1566c = fragmentParamVo.getF1566c()) == null || !f1566c.getSupportExchangeTheme()) {
            return;
        }
        f1566c.a(AnnieFragmentHelper.f1335a.a(f1566c.getStatusBarColor(), AnnieEnv.f1249c.e().getF981c()));
        f1566c.b(AnnieFragmentHelper.f1335a.a(f1566c.getStatusBarBgColor(), !AnnieEnv.f1249c.e().getF981c()));
        this.s = AnnieFragmentHelper.f1335a.a(this.s, AnnieEnv.f1249c.e().getF981c());
    }

    private final void y() {
        BaseHybridParamVo f1566c;
        FragmentParamVo fragmentParamVo = this.f1276b;
        if (fragmentParamVo == null || (f1566c = fragmentParamVo.getF1566c()) == null) {
            return;
        }
        if (f1566c.getSupportExchangeTheme()) {
            String statusBarColor = f1566c.getStatusBarColor();
            if (statusBarColor != null) {
                int hashCode = statusBarColor.hashCode();
                if (hashCode != 93818879) {
                    if (hashCode == 113101865 && statusBarColor.equals("white")) {
                        com.bytedance.android.annie.util.g.b((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
                    }
                } else if (statusBarColor.equals("black")) {
                    com.bytedance.android.annie.util.g.a((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
                }
            }
            com.bytedance.android.annie.util.g.c((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
            AnnieFragmentHelper.a((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), f1566c.getStatusBarBgColor());
        } else {
            AnnieFragmentHelper annieFragmentHelper = AnnieFragmentHelper.f1335a;
            String url = f1566c.getUrl();
            if (url == null) {
                url = "";
            }
            boolean z2 = annieFragmentHelper.b(url) && AnnieEnv.f1249c.e().getF981c();
            String statusBarColor2 = f1566c.getStatusBarColor();
            if (statusBarColor2 != null) {
                AnnieFragmentHelper.a((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), z2, statusBarColor2, f1566c.getStatusBarBgColor(), f1566c.getHideStatusBar(), f1566c.getV());
            }
        }
        if (f1566c.getIsFullScreen()) {
            if (f1566c.getHideStatusBar()) {
                if (DigHoleScreenUtil.a((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), false, false)) {
                    AnnieFragmentHelper.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), f1566c.getStatusBarColor());
                } else {
                    StatusBarUtils.f1598a.a((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
                }
            }
            if (f1566c.getV()) {
                AnnieFragmentHelper.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), f1566c.getStatusBarColor());
            }
        }
    }

    private final void a(View view, BaseHybridParamVo baseHybridParamVo) {
        View findViewById;
        View view2;
        View view3;
        View view4;
        View view5;
        this.k = view.findViewById(ZeusTransformUtils.mapRes(R.id.annie_title_bar_container, "id", "annie_title_bar_container"));
        this.h = view.findViewById(ZeusTransformUtils.mapRes(R.id.annie_activity_back, "id", "annie_activity_back"));
        if (baseHybridParamVo.getJ()) {
            findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.annie_activity_close, "id", "annie_activity_close"));
        } else {
            findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.annie_activity_close_left, "id", "annie_activity_close_left"));
        }
        this.i = findViewById;
        if (baseHybridParamVo.getK() == 1) {
            a(this.i, ZeusTransformUtils.mapRes(R.drawable.annie_title_bar_close_with_bg, "drawable", "annie_title_bar_close_with_bg"));
        }
        if (baseHybridParamVo.getT() && (view5 = this.i) != null) {
            view5.setAlpha(0.0f);
        }
        this.j = view.findViewById(ZeusTransformUtils.mapRes(R.id.annie_activity_share, "id", "annie_activity_share"));
        this.B = (WebRiskHintView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.annie_web_risk_banner, "id", "annie_web_risk_banner")), WebRiskHintView.class, "com.byted.broadcast.lite");
        if (baseHybridParamVo.getShowBack() && baseHybridParamVo.getIsFullScreen() && (view4 = this.h) != null) {
            view4.setVisibility(0);
        }
        if (baseHybridParamVo.getShowClose() && baseHybridParamVo.getIsFullScreen() && (view3 = this.i) != null) {
            view3.setVisibility(0);
        }
        if (baseHybridParamVo.getEnableShare() && (view2 = this.j) != null) {
            view2.setVisibility(0);
        }
        if (baseHybridParamVo.getIsFullScreen()) {
            a(1.0f);
        }
    }

    private final void b(View view, BaseHybridParamVo baseHybridParamVo) {
        AbsSubFragmentProxy absSubFragmentProxy;
        String str;
        View view2;
        int i2;
        String str2;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context != null) {
            FlavorModel flavorModel = this.q;
            if (baseHybridParamVo.getL()) {
                i2 = R.id.annie_popup_nav_bar;
                str2 = "annie_popup_nav_bar";
            } else {
                i2 = R.id.annie_nav_bar;
                str2 = "annie_nav_bar";
            }
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(i2, "id", str2)), FrameLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(frameLayout, "if (baseHybridParamVo.au…se rootView.annie_nav_bar");
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(frameLayout, ViewGroup.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "it");
            absSubFragmentProxy = FlavorFactory.a(flavorModel, viewGroup, context);
        } else {
            absSubFragmentProxy = null;
        }
        this.p = absSubFragmentProxy;
        View a2 = absSubFragmentProxy != null ? absSubFragmentProxy.a() : null;
        this.f = a2;
        this.l = a2 != null ? a2.findViewById(ZeusTransformUtils.mapRes(R.id.back, "id", "back")) : null;
        View view3 = this.f;
        this.n = view3 != null ? (TextView) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", "title")), TextView.class, "com.byted.broadcast.lite") : null;
        View view4 = this.f;
        this.o = view4 != null ? view4.findViewById(ZeusTransformUtils.mapRes(R.id.btn_share, "id", "btn_share")) : null;
        View view5 = this.f;
        this.m = view5 != null ? view5.findViewById(ZeusTransformUtils.mapRes(R.id.close, "id", ILivePushWrapper.ClickTypeWrapper.CLOSE)) : null;
        if (baseHybridParamVo.getL()) {
            View view6 = this.f;
            ViewGroup.LayoutParams layoutParams = view6 != null ? view6.getLayoutParams() : null;
            if (layoutParams != null) {
                layoutParams.height = this.W + ResUtil.f1589a.a(53.0f);
            }
            View view7 = this.f;
            if (view7 != null) {
                view7.setPadding(0, this.W + ResUtil.f1589a.a(9), 0, 0);
            }
            View view8 = this.f;
            if (view8 != null) {
                view8.setLayoutParams(layoutParams);
            }
            if (baseHybridParamVo.getEnableShare() && (view2 = this.o) != null) {
                view2.setVisibility(0);
            }
        } else {
            AbsSubFragmentProxy absSubFragmentProxy2 = this.p;
            if (absSubFragmentProxy2 != null) {
                absSubFragmentProxy2.d();
            }
            View view9 = this.l;
            if (view9 != null) {
                view9.setVisibility(0);
            }
        }
        if (AnnieEnv.f1249c.e().getF981c()) {
            AnnieFragmentHelper annieFragmentHelper = AnnieFragmentHelper.f1335a;
            if (baseHybridParamVo == null || (str = baseHybridParamVo.getUrl()) == null) {
                str = "";
            }
            if (annieFragmentHelper.b(str) || baseHybridParamVo.getL()) {
                View view10 = this.f;
                if (view10 != null) {
                    view10.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.annie_bg_titlebar_white, "drawable", "annie_bg_titlebar_white"));
                }
                TextView textView = this.n;
                if (textView != null) {
                    textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                }
                a(this.l, ZeusTransformUtils.mapRes(R.drawable.annie_bg_black_return_selector, "drawable", "annie_bg_black_return_selector"));
                a(this.m, ZeusTransformUtils.mapRes(R.drawable.annie_bg_top_close_light_selector, "drawable", "annie_bg_top_close_light_selector"));
                a(this.o, ZeusTransformUtils.mapRes(R.drawable.annie_web_btn_share_light, "drawable", "annie_web_btn_share_light"));
            }
        }
    }

    private final void a(View view, int i2) {
        if (ZeusTransformUtils.instanceOf(view, TextView.class)) {
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view, TextView.class, "com.byted.broadcast.lite");
            ResUtil resUtil = ResUtil.f1589a;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context == null) {
                kotlin.jvm.internal.l.a();
            }
            kotlin.jvm.internal.l.b(context, "context!!");
            textView.setCompoundDrawables(resUtil.a(i2, context), null, null, null);
            return;
        }
        if (!ZeusTransformUtils.instanceOf(view, ImageView.class)) {
            if (view != null) {
                view.setBackgroundResource(i2);
                return;
            }
            return;
        }
        ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(view, ImageView.class, "com.byted.broadcast.lite");
        if (imageView != null) {
            ResUtil resUtil2 = ResUtil.f1589a;
            Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            if (context2 == null) {
                kotlin.jvm.internal.l.a();
            }
            kotlin.jvm.internal.l.b(context2, "context!!");
            imageView.setImageDrawable(resUtil2.a(i2, context2));
        }
    }

    private final void c(View view, BaseHybridParamVo baseHybridParamVo) {
        if (baseHybridParamVo.getHideStatusBar() || baseHybridParamVo.getV()) {
            this.W = ScreenUtils.f1597a.a();
        }
        if (!baseHybridParamVo.getHideNavBar() || baseHybridParamVo.getL()) {
            b(view, baseHybridParamVo);
        }
        a(view, baseHybridParamVo);
    }

    private final void d(View view, BaseHybridParamVo baseHybridParamVo) {
        BaseHybridParamVo f1566c;
        if (baseHybridParamVo.getIsPopUp()) {
            if ((!baseHybridParamVo.getPullDownClose() && !baseHybridParamVo.getT()) || baseHybridParamVo.getPullDownIndicatorNotShow() || OrientationUtils.a((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"))) {
                return;
            }
            View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.pull_down_close_indicator_container, "id", "pull_down_close_indicator_container"));
            FragmentParamVo fragmentParamVo = this.f1276b;
            String indicatorColor = (fragmentParamVo == null || (f1566c = fragmentParamVo.getF1566c()) == null) ? null : f1566c.getIndicatorColor();
            this.U = view.findViewById(ZeusTransformUtils.mapRes(R.id.pull_down_close_indicator, "id", "pull_down_close_indicator"));
            if (findViewById != null) {
                findViewById.setVisibility(0);
            }
            if (kotlin.jvm.internal.l.a("white", indicatorColor)) {
                View view2 = this.U;
                if (view2 != null) {
                    view2.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.annie_bg_pull_down_close_indicator_light, "drawable", "annie_bg_pull_down_close_indicator_light"));
                    return;
                }
                return;
            }
            if (kotlin.jvm.internal.l.a("dark", indicatorColor)) {
                View view3 = this.U;
                if (view3 != null) {
                    view3.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.annie_bg_pull_down_close_indicator_dark, "drawable", "annie_bg_pull_down_close_indicator_dark"));
                    return;
                }
                return;
            }
            View view4 = this.U;
            if (view4 != null) {
                view4.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.annie_bg_pull_down_close_indicator_light, "drawable", "annie_bg_pull_down_close_indicator_light"));
            }
        }
    }

    private final void e(View view, BaseHybridParamVo baseHybridParamVo) {
        AbsSubFragmentProxy absSubFragmentProxy;
        if (baseHybridParamVo.getHideLoading() || AnnieEnv.f1249c.d().getF983b()) {
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context != null) {
            FlavorModel flavorModel = this.q;
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.loading_container, "id", "loading_container")), FrameLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(frameLayout, "rootView.loading_container");
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(frameLayout, ViewGroup.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "it");
            absSubFragmentProxy = FlavorFactory.b(flavorModel, viewGroup, context);
        } else {
            absSubFragmentProxy = null;
        }
        this.t = absSubFragmentProxy;
        if (absSubFragmentProxy != null) {
            this.u = absSubFragmentProxy.a();
        }
        AbsSubFragmentProxy absSubFragmentProxy2 = this.t;
        if (absSubFragmentProxy2 != null) {
            absSubFragmentProxy2.d();
        }
    }

    private final void f(View view, BaseHybridParamVo baseHybridParamVo) {
        AbsSubFragmentProxy absSubFragmentProxy;
        AbsSubFragmentProxy absSubFragmentProxy2;
        FrameLayout frameLayout = this.q.getIsDouyin() ? (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.hybrid_view_fail_douyin, "id", "hybrid_view_fail_douyin")), FrameLayout.class, "com.byted.broadcast.lite") : (FrameLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.hybrid_view_fail, "id", "hybrid_view_fail")), FrameLayout.class, "com.byted.broadcast.lite");
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context != null) {
            FlavorModel flavorModel = this.q;
            if (frameLayout == null) {
                kotlin.jvm.internal.l.a();
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(frameLayout, ViewGroup.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "it");
            absSubFragmentProxy = FlavorFactory.c(flavorModel, viewGroup, context);
        } else {
            absSubFragmentProxy = null;
        }
        this.v = absSubFragmentProxy;
        com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.O;
        kotlin.jvm.internal.l.b(dVar, "AnnieConfigSettingKeys.ENABLE_OPT_UI_CREATION");
        if (((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || (absSubFragmentProxy2 = this.v) == null) {
            return;
        }
        absSubFragmentProxy2.a();
    }

    private final void b(View view) {
        this.w = (FullscreenVideoFrame) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.custom_view_layout, "id", "custom_view_layout")), FullscreenVideoFrame.class, "com.byted.broadcast.lite");
    }

    private final void z() {
        A();
        B();
        C();
        J();
    }

    private final void A() {
        BaseHybridParamVo f1566c;
        c(this.h);
        c(this.l);
        e(this.j);
        FragmentParamVo fragmentParamVo = this.f1276b;
        if (fragmentParamVo != null && (f1566c = fragmentParamVo.getF1566c()) != null && f1566c.getL()) {
            e(this.o);
        } else {
            f(this.o);
        }
        d(this.i);
        d(this.m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$y */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class y implements View.OnClickListener {
        y() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (AnnieFragment.this.F != null) {
                HybridFragment.a aVar = AnnieFragment.this.F;
                if (aVar != null) {
                    aVar.a();
                    return;
                }
                return;
            }
            if (AnnieFragment.this.h()) {
                AnnieFragment.this.j();
            } else {
                AnnieFragment.this.d();
            }
        }
    }

    private final void c(View view) {
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new y(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$z */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class z implements View.OnClickListener {
        z() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseHybridParamVo f1566c;
            FragmentParamVo f1276b = AnnieFragment.this.getF1276b();
            if (f1276b == null || (f1566c = f1276b.getF1566c()) == null || !f1566c.getT() || AnnieFragment.this.T == 3) {
                AnnieFragment.this.d();
            }
        }
    }

    private final void d(View view) {
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new z(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$ab */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class ab implements View.OnClickListener {
        ab() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (AnnieFragment.this.F != null) {
                HybridFragment.a aVar = AnnieFragment.this.F;
                if (aVar != null) {
                    aVar.a(AnnieFragment.this.r());
                    return;
                }
                return;
            }
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity != null) {
                IShareService iShareService = (IShareService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IShareService.class), IShareService.class, "com.byted.broadcast.lite");
                ShareInfo r = AnnieFragment.this.r();
                kotlin.jvm.internal.l.b(fragmentActivity, "it");
                iShareService.a(r, (Activity) ZeusTransformUtils.preCheckCast(fragmentActivity, Activity.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final void e(View view) {
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new ab(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$aa */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class aa implements View.OnClickListener {
        aa() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ShareInfo shareInfo;
            if (((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null || (shareInfo = AnnieFragment.this.E) == null) {
                return;
            }
            AbilityService abilityService = AbilityService.f1692a;
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity == null) {
                kotlin.jvm.internal.l.a();
            }
            kotlin.jvm.internal.l.b(fragmentActivity, "activity!!");
            abilityService.a(shareInfo, (Activity) ZeusTransformUtils.preCheckCast(fragmentActivity, Activity.class, "com.byted.broadcast.lite"));
        }
    }

    private final void f(View view) {
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new aa(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    private final void B() {
        AbsSubFragmentProxy absSubFragmentProxy = this.v;
        if (!ZeusTransformUtils.instanceOf(absSubFragmentProxy, FailSubFragmentProxy.class)) {
            absSubFragmentProxy = null;
        }
        FailSubFragmentProxy failSubFragmentProxy = (FailSubFragmentProxy) ZeusTransformUtils.preCheckCast(absSubFragmentProxy, FailSubFragmentProxy.class, "com.byted.broadcast.lite");
        if (failSubFragmentProxy != null) {
            failSubFragmentProxy.a((Function0) ZeusTransformUtils.preCheckCast(new d(), Function0.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onHideFullscreenVideoFrame"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements FullscreenVideoFrame.a {
        b() {
        }

        @Override // com.bytedance.android.annie.view.FullscreenVideoFrame.a
        public final void a() {
            AnnieFragment.this.F();
        }
    }

    private final void C() {
        FullscreenVideoFrame fullscreenVideoFrame = this.w;
        if (fullscreenVideoFrame != null) {
            fullscreenVideoFrame.setListener((FullscreenVideoFrame.a) ZeusTransformUtils.preCheckCast(new b(), FullscreenVideoFrame.a.class, "com.byted.broadcast.lite"));
        }
    }

    private final boolean D() {
        FragmentParamVo fragmentParamVo;
        BaseHybridParamVo f1566c;
        return p() && AnnieEnv.f1249c.e().getF980b() && (fragmentParamVo = this.f1276b) != null && (f1566c = fragmentParamVo.getF1566c()) != null && f1566c.getP();
    }

    private final AnnieCard a(FragmentParamVo fragmentParamVo) {
        View hybridView;
        BaseHybridParamVo f1566c;
        String r2;
        kotlin.ab abVar;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (context == null) {
            return null;
        }
        kotlin.jvm.internal.l.b(context, "it");
        AnnieCard a2 = a(context, fragmentParamVo);
        if (D()) {
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.hybrid_view_container, "id", "hybrid_view_container")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout != null) {
                frameLayout.addView((View) ZeusTransformUtils.preCheckCast(a2, View.class, "com.byted.broadcast.lite"), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(E(), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            }
            FragmentParamVo fragmentParamVo2 = this.f1276b;
            if (fragmentParamVo2 != null && (f1566c = fragmentParamVo2.getF1566c()) != null && (r2 = f1566c.getR()) != null && !kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(r2, CharSequence.class, "com.byted.broadcast.lite"))) {
                try {
                    o.a aVar = kotlin.o.a;
                    int parseColor = Color.parseColor(r2);
                    FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.hybrid_view_container, "id", "hybrid_view_container")), FrameLayout.class, "com.byted.broadcast.lite");
                    if (frameLayout2 != null) {
                        frameLayout2.setBackgroundColor(parseColor);
                        abVar = kotlin.ab.a;
                    } else {
                        abVar = null;
                    }
                    kotlin.o.f(abVar);
                } catch (Throwable th) {
                    o.a aVar2 = kotlin.o.a;
                    kotlin.o.f(kotlin.p.a(th));
                }
            }
        } else {
            FrameLayout frameLayout3 = (FrameLayout) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.hybrid_view_container, "id", "hybrid_view_container")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout3 != null) {
                frameLayout3.addView((View) ZeusTransformUtils.preCheckCast(a2, View.class, "com.byted.broadcast.lite"));
            }
            if (a2 != null && (hybridView = a2.getHybridView()) != null) {
                hybridView.setBackgroundColor(this.s);
            }
        }
        if (a2 != null) {
            IHybridComponent.a.a(a2, (String) null, (Map) null, 3, (Object) null);
        }
        return a2;
    }

    private final FrameLayout.LayoutParams E() {
        int i2;
        BaseHybridParamVo f1566c;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        ScreenUtils screenUtils = ScreenUtils.f1597a;
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity == null) {
            kotlin.jvm.internal.l.a();
        }
        kotlin.jvm.internal.l.b(fragmentActivity, "activity!!");
        int a2 = screenUtils.a((Activity) ZeusTransformUtils.preCheckCast(fragmentActivity, Activity.class, "com.byted.broadcast.lite"));
        ScreenUtils screenUtils2 = ScreenUtils.f1597a;
        FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity2 == null) {
            kotlin.jvm.internal.l.a();
        }
        kotlin.jvm.internal.l.b(fragmentActivity2, "activity!!");
        int b2 = screenUtils2.b((Activity) ZeusTransformUtils.preCheckCast(fragmentActivity2, Activity.class, "com.byted.broadcast.lite"));
        float f2 = 1.0f;
        FragmentParamVo fragmentParamVo = this.f1276b;
        if (fragmentParamVo == null || (f1566c = fragmentParamVo.getF1566c()) == null) {
            i2 = 0;
        } else {
            f2 = f1566c.getQ();
            int a3 = !f1566c.getHideNavBar() ? ResUtil.f1589a.a(44) : 0;
            i2 = f1566c.getHideStatusBar() ? 0 : ResUtil.f1589a.c();
            r5 = a3;
        }
        int i3 = (a2 - r5) - i2;
        if (b2 / a2 > f2) {
            layoutParams.width = (int) (i3 * f2);
            layoutParams.height = i3;
            layoutParams.gravity = 17;
        } else {
            layoutParams.width = b2;
            layoutParams.height = i3;
        }
        return layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F() {
        if (this.x == null) {
            this.y = (WebChromeClient.CustomViewCallback) ZeusTransformUtils.preCheckCast((Object) null, WebChromeClient.CustomViewCallback.class, "com.byted.broadcast.lite");
            return;
        }
        TextView textView = this.n;
        if (textView != null) {
            textView.setVisibility(0);
        }
        FullscreenVideoFrame fullscreenVideoFrame = this.w;
        if (fullscreenVideoFrame != null) {
            fullscreenVideoFrame.setVisibility(0);
            fullscreenVideoFrame.removeView(this.x);
            this.x = (View) ZeusTransformUtils.preCheckCast((Object) null, View.class, "com.byted.broadcast.lite");
            UIUtils.requestOrienation((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), false);
            WebChromeClient.CustomViewCallback customViewCallback = this.y;
            if (customViewCallback != null) {
                customViewCallback.onCustomViewHidden();
            }
        }
    }

    public final View a(View view, Function1<? super View, Boolean> function1) {
        Function1<? super View, Boolean> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(view, "v");
        kotlin.jvm.internal.l.d(function12, "predicate");
        if (((Boolean) ZeusTransformUtils.preCheckCast(function12.invoke(view), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return view;
        }
        if (!ZeusTransformUtils.instanceOf(view, ViewGroup.class)) {
            return null;
        }
        int childCount = ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite")).getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = ((ViewGroup) ZeusTransformUtils.preCheckCast(view, ViewGroup.class, "com.byted.broadcast.lite")).getChildAt(i2);
            kotlin.jvm.internal.l.b(childAt, "v.getChildAt(i)");
            View a2 = a(childAt, function12);
            if (a2 != null) {
                return a2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(View view) {
        View a2 = a(view, (Function1<? super View, Boolean>) ZeusTransformUtils.preCheckCast(m.f1314a, Function1.class, "com.byted.broadcast.lite"));
        if (ZeusTransformUtils.instanceOf(a2, ViewPager.class)) {
            List list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            ViewPager viewPager = (ViewPager) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(a2, ViewPager.class) ? null : a2, ViewPager.class, "com.byted.broadcast.lite");
            if (viewPager != null) {
                viewPager.addOnPageChangeListener((ViewPager.OnPageChangeListener) ZeusTransformUtils.preCheckCast(new l(this, list, a2), ViewPager.OnPageChangeListener.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u000b"}, d2 = {"com/bytedance/android/annie/container/fragment/AnnieFragment$handleNestedScrollWithVp$1", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "onPageScrollStateChanged", "", "p0", "", "onPageScrolled", "p1", "", "p2", "onPageSelected", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class l implements ViewPager.OnPageChangeListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AnnieFragment f1310a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f1311b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f1312c;

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int p0) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int p0, float p1, int p2) {
        }

        /* compiled from: AnnieFragment.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.c.b.a$l$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class a extends kotlin.jvm.internal.m implements Function1<View, Boolean> {

            /* renamed from: a, reason: collision with root package name */
            public static final a f1313a = new a();

            a() {
                super(1);
            }

            public /* synthetic */ Object invoke(Object obj) {
                return Boolean.valueOf(a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite")));
            }

            public final boolean a(View view) {
                kotlin.jvm.internal.l.d(view, "v");
                return ZeusTransformUtils.instanceOf(view, RecyclerView.class);
            }
        }

        l(AnnieFragment annieFragment, List list, View view) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            this.f1310a = annieFragment;
            this.f1311b = list2;
            this.f1312c = view;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int p0) {
            if (this.f1311b.size() != ((ViewPager) ZeusTransformUtils.preCheckCast(this.f1312c, ViewPager.class, "com.byted.broadcast.lite")).getChildCount()) {
                this.f1311b.clear();
                int childCount = ((ViewPager) ZeusTransformUtils.preCheckCast(this.f1312c, ViewPager.class, "com.byted.broadcast.lite")).getChildCount();
                for (int i = 0; i < childCount; i++) {
                    List list = this.f1311b;
                    AnnieFragment annieFragment = this.f1310a;
                    View childAt = ((ViewPager) ZeusTransformUtils.preCheckCast(this.f1312c, ViewPager.class, "com.byted.broadcast.lite")).getChildAt(i);
                    kotlin.jvm.internal.l.b(childAt, "vp.getChildAt(i)");
                    View a2 = annieFragment.a(childAt, (Function1<? super View, Boolean>) ZeusTransformUtils.preCheckCast(a.f1313a, Function1.class, "com.byted.broadcast.lite"));
                    if (!ZeusTransformUtils.instanceOf(a2, RecyclerView.class)) {
                        a2 = null;
                    }
                    list.add((RecyclerView) ZeusTransformUtils.preCheckCast(a2, RecyclerView.class, "com.byted.broadcast.lite"));
                }
            }
            int i2 = 0;
            for (Object obj : (Iterable) ZeusTransformUtils.preCheckCast(this.f1311b, Iterable.class, "com.byted.broadcast.lite")) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kotlin.collections.s.b();
                }
                RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(obj, RecyclerView.class, "com.byted.broadcast.lite");
                if (recyclerView != null) {
                    recyclerView.setNestedScrollingEnabled(i2 == p0);
                }
                i2 = i3;
            }
        }
    }

    private final AnnieCard a(Context context, FragmentParamVo fragmentParamVo) {
        BaseHybridParamVo f1566c;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        AnnieContext annieContext = this.e;
        if (annieContext == null) {
            ICommonLifecycle iCommonLifecycle = this.f1277c;
            this.e = new AnnieContext(iCommonLifecycle != null ? b(iCommonLifecycle) : null, this.d, null, null, 12, null);
        } else {
            if (annieContext == null) {
                kotlin.jvm.internal.l.a();
            }
            ICommonLifecycle iCommonLifecycle2 = this.f1277c;
            annieContext.a(iCommonLifecycle2 != null ? b(iCommonLifecycle2) : null);
        }
        CardParamVo a2 = AnnieSchemeHelper.a(fragmentParamVo, (fragmentParamVo == null || (f1566c = fragmentParamVo.getF1566c()) == null || !f1566c.getIsPopUp()) ? PageType.FULLSCREEN : PageType.POPUP);
        AnnieContext annieContext2 = this.e;
        if (annieContext2 == null) {
            kotlin.jvm.internal.l.a();
        }
        AnnieCard annieCard = new AnnieCard(context2, a2, annieContext2);
        annieCard.setJSBridgeListener((IHybridComponent.c) ZeusTransformUtils.preCheckCast(new e(), IHybridComponent.c.class, "com.byted.broadcast.lite"));
        annieCard.b((IBaseLifecycleCallback) ZeusTransformUtils.preCheckCast(new f(), IBaseLifecycleCallback.class, "com.byted.broadcast.lite"));
        annieCard.a((IBaseLifecycleCallback) ZeusTransformUtils.preCheckCast(new g(annieCard, this), IBaseLifecycleCallback.class, "com.byted.broadcast.lite"));
        annieCard.setOnScrollChangeListener((IHybridComponent.d) ZeusTransformUtils.preCheckCast(new h(), IHybridComponent.d.class, "com.byted.broadcast.lite"));
        return annieCard;
    }

    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006¸\u0006\u0000"}, d2 = {"com/bytedance/android/annie/container/fragment/AnnieFragment$createCard$3$1", "Lcom/bytedance/android/annie/api/card/IHybridComponent$IJSBridgeListener;", "onJSBridgeCreated", "", "manager", "Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements IHybridComponent.c {
        e() {
        }

        @Override // com.bytedance.android.annie.api.card.IHybridComponent.c
        public void a(IJSBridgeManager iJSBridgeManager) {
            IJSBridgeManager iJSBridgeManager2 = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(iJSBridgeManager2, "manager");
            IHybridComponent.c cVar = AnnieFragment.this.I;
            if (cVar != null) {
                cVar.a(iJSBridgeManager2);
            }
            AnnieFragment.a(AnnieFragment.this, iJSBridgeManager2);
        }
    }

    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\b\n\u0002\b\b\n\u0002\b\b\n\u0002\b\b\n\u0002\b\b\n\u0002\b\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0005H\u0016J&\u0010\u0011\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007H\u0016J\u001c\u0010\u0013\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J.\u0010\u0014\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016¨\u0006\u001a¸\u0006\u0000"}, d2 = {"com/bytedance/android/annie/container/fragment/AnnieFragment$createCard$3$2", "Lcom/bytedance/android/annie/card/base/IBaseLifecycleCallback;", "onBeforeTemplateLoad", "", "view", "Landroid/view/View;", "url", "", "path", "onBridgeCallback", "data", "Lorg/json/JSONObject;", NotificationCompat.CATEGORY_CALL, "Lcom/bytedance/ies/web/jsbridge2/Js2JavaCall;", "onBridgeInvoke", "onFirstScreen", "lynxView", "onLoadFailed", "reason", "onPageFinished", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "isOffline", "", "onRelease", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements IBaseLifecycleCallback {
        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(View view, String str, Bitmap bitmap, boolean z) {
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(com.bytedance.ies.web.jsbridge2.x xVar) {
            kotlin.jvm.internal.l.d(xVar, NotificationCompat.CATEGORY_CALL);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(JSONObject jSONObject, com.bytedance.ies.web.jsbridge2.x xVar) {
            kotlin.jvm.internal.l.d(jSONObject, "data");
            kotlin.jvm.internal.l.d(xVar, NotificationCompat.CATEGORY_CALL);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void b(View view, String str, String str2) {
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void k() {
        }

        f() {
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a() {
            IBaseLifecycleCallback.a.h(this);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(View view) {
            kotlin.jvm.internal.l.d(view, "hybridView");
            IBaseLifecycleCallback.a.a(this, view);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(View view, Set<String> set) {
            Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(view, "hybridView");
            kotlin.jvm.internal.l.d(set2, "stateKeys");
            IBaseLifecycleCallback.a.a(this, view, (Set<String>) set2);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        @Deprecated(message = "使用 onTemplateLoaded(view: View?, isOffline: Boolean, resFrom: String) 替代")
        public void a(View view, boolean z) {
            IBaseLifecycleCallback.a.a(this, view, z);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(View view, boolean z, String str) {
            kotlin.jvm.internal.l.d(str, "resFrom");
            IBaseLifecycleCallback.a.a(this, view, z, str);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Object> map) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "url");
            kotlin.jvm.internal.l.d(annieResType, "resType");
            kotlin.jvm.internal.l.d(bVar, "type");
            IBaseLifecycleCallback.a.a(this, str, annieResType, bVar, map2);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(boolean z) {
            IBaseLifecycleCallback.a.a(this, z);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void b() {
            IBaseLifecycleCallback.a.i(this);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void b(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Long> map) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "url");
            kotlin.jvm.internal.l.d(annieResType, "resType");
            kotlin.jvm.internal.l.d(bVar, "type");
            kotlin.jvm.internal.l.d(map2, "performInfo");
            IBaseLifecycleCallback.a.b(this, str, annieResType, bVar, map2);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void c() {
            IBaseLifecycleCallback.a.j(this);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void d() {
            IBaseLifecycleCallback.a.a(this);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void e() {
            IBaseLifecycleCallback.a.b(this);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void f() {
            IBaseLifecycleCallback.a.c(this);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void g() {
            IBaseLifecycleCallback.a.d(this);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void h() {
            IBaseLifecycleCallback.a.e(this);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void i() {
            IBaseLifecycleCallback.a.f(this);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void j() {
            IBaseLifecycleCallback.a.g(this);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(View view, String str, String str2) {
            AbsSubFragmentProxy absSubFragmentProxy = AnnieFragment.this.v;
            if (absSubFragmentProxy != null) {
                absSubFragmentProxy.c();
            }
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(AnnieFragment.this.c(ZeusTransformUtils.mapRes(R.id.hybrid_view_container, "id", "hybrid_view_container")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void b(View view) {
            BaseHybridParamVo f1566c;
            kotlin.jvm.internal.l.d(view, "lynxView");
            FragmentParamVo f1276b = AnnieFragment.this.getF1276b();
            if (f1276b == null || (f1566c = f1276b.getF1566c()) == null || !f1566c.getPullDownClose()) {
                return;
            }
            AnnieFragment.this.g(view);
        }

        @Override // com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(View view, String str) {
            AbsSubFragmentProxy absSubFragmentProxy = AnnieFragment.this.t;
            if (absSubFragmentProxy != null) {
                absSubFragmentProxy.c();
            }
            AnnieFragment.this.e(true);
        }
    }

    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000i\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J&\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u001c\u0010\n\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J.\u0010\u000b\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J&\u0010\u0010\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u001c\u0010\u0016\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0016J\u001c\u0010\u0018\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0003H\u0002¨\u0006\u001c¸\u0006\u0000"}, d2 = {"com/bytedance/android/annie/container/fragment/AnnieFragment$createCard$3$3", "Lcom/bytedance/android/annie/card/web/WebLifecycleCallback;", "onHideCustomView", "", "onLoadFailed", "view", "Landroid/view/View;", "url", "", "reason", "onPageFinished", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "isOffline", "", "onReceivedSslError", "Landroid/webkit/WebView;", "handler", "Landroid/webkit/SslErrorHandler;", "error", "Landroid/net/http/SslError;", "onReceivedTitle", "title", "onShowCustomView", "callback", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "showWebError", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g extends WebLifecycleCallback {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AnnieCard f1302b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ AnnieFragment f1303c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(AnnieCard annieCard, AnnieFragment annieFragment) {
            super(null, 1, null);
            this.f1302b = annieCard;
            this.f1303c = annieFragment;
        }

        private final void n() {
            View view = this.f1303c.g;
            if (view != null) {
                view.setBackgroundColor(Color.parseColor("white"));
            }
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(this.f1303c.c(ZeusTransformUtils.mapRes(R.id.hybrid_view_container, "id", "hybrid_view_container")), FrameLayout.class, "com.byted.broadcast.lite");
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            AbsSubFragmentProxy absSubFragmentProxy = this.f1303c.v;
            if (absSubFragmentProxy != null) {
                absSubFragmentProxy.d();
            }
        }

        @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback, com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(View view, String str, Bitmap bitmap, boolean z) {
            this.f1303c.r = false;
            AbsSubFragmentProxy absSubFragmentProxy = this.f1303c.v;
            if (absSubFragmentProxy != null) {
                absSubFragmentProxy.c();
            }
            if (!kotlin.jvm.internal.l.a(str, "about:blank")) {
                FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(this.f1303c.c(ZeusTransformUtils.mapRes(R.id.hybrid_view_container, "id", "hybrid_view_container")), FrameLayout.class, "com.byted.broadcast.lite");
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                View view2 = this.f1303c.g;
                if (view2 != null) {
                    view2.setBackgroundColor(Color.parseColor("#00000000"));
                }
            }
        }

        @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback
        public void a(WebView webView, String str) {
            WebHybridParamVo f1565b;
            TextView textView;
            FragmentParamVo f1276b = this.f1303c.getF1276b();
            if (f1276b == null || (f1565b = f1276b.getF1565b()) == null || !f1565b.getUseReceivedTitle() || ((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f1303c.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
            if ((charSequence == null || charSequence.length() == 0) || !(!kotlin.jvm.internal.l.a(str, "about:blank")) || (textView = this.f1303c.n) == null) {
                return;
            }
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback, com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void b(View view, String str, String str2) {
            this.f1303c.r = true;
            ALogger.f1693a.a("Annie_Web-Lifecycle", str + " - " + str2);
            Boolean bool = this.f1303c.ab;
            kotlin.jvm.internal.l.b(bool, "disableWebViewLoad");
            if (bool.booleanValue()) {
                n();
            }
        }

        @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback, com.bytedance.android.annie.card.base.IBaseLifecycleCallback
        public void a(View view, String str) {
            BaseHybridParamVo f1566c;
            String title;
            TextView textView;
            String title2;
            TextView textView2;
            AbsSubFragmentProxy absSubFragmentProxy = this.f1303c.t;
            if (absSubFragmentProxy != null) {
                absSubFragmentProxy.c();
            }
            if (this.f1303c.r && !this.f1303c.ab.booleanValue()) {
                n();
            }
            this.f1303c.l();
            AnnieFragmentHelper.a((IHybridComponent) ZeusTransformUtils.preCheckCast(this.f1302b, IHybridComponent.class, "com.byted.broadcast.lite"), true);
            WebView webView = (WebView) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(view, WebView.class) ? null : view, WebView.class, "com.byted.broadcast.lite");
            if (webView != null && (title2 = webView.getTitle()) != null && (textView2 = this.f1303c.n) != null) {
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(title2, CharSequence.class, "com.byted.broadcast.lite"));
            }
            FragmentParamVo f1276b = this.f1303c.getF1276b();
            if (f1276b != null && (f1566c = f1276b.getF1566c()) != null && (title = f1566c.getTitle()) != null && (true ^ kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(title, CharSequence.class, "com.byted.broadcast.lite"))) && (textView = this.f1303c.n) != null) {
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(title, CharSequence.class, "com.byted.broadcast.lite"));
            }
            if (this.f1303c.A) {
                WebView webView2 = (WebView) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(view, WebView.class) ? view : null, WebView.class, "com.byted.broadcast.lite");
                if (webView2 != null) {
                    webView2.clearHistory();
                }
                this.f1303c.A = false;
            }
            if (this.f1303c.j == null || !ZeusTransformUtils.instanceOf(view, WebView.class)) {
                return;
            }
            this.f1303c.a((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback
        public void a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            this.f1303c.l();
        }

        @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback
        public void m() {
            this.f1303c.F();
        }

        @Override // com.bytedance.android.annie.card.web.WebLifecycleCallback
        public void a(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            WebChromeClient.CustomViewCallback customViewCallback2 = (WebChromeClient.CustomViewCallback) ZeusTransformUtils.wrapperContextForParams(customViewCallback, WebChromeClient.CustomViewCallback.class, "com.byted.broadcast.lite");
            if (AnnieEnv.f1249c.c().getF988c()) {
                if (this.f1303c.x != null) {
                    if (customViewCallback2 == null) {
                        kotlin.jvm.internal.l.a();
                    }
                    customViewCallback2.onCustomViewHidden();
                    return;
                }
                TextView textView = this.f1303c.n;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                AnnieFragment.a(this.f1303c, customViewCallback2);
                FullscreenVideoFrame fullscreenVideoFrame = this.f1303c.w;
                if (fullscreenVideoFrame != null) {
                    fullscreenVideoFrame.addView(view);
                }
                this.f1303c.x = view;
                UIUtils.requestOrienation((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f1303c.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), true);
                FullscreenVideoFrame fullscreenVideoFrame2 = this.f1303c.w;
                if (fullscreenVideoFrame2 != null) {
                    fullscreenVideoFrame2.setVisibility(0);
                }
                FullscreenVideoFrame fullscreenVideoFrame3 = this.f1303c.w;
                if (fullscreenVideoFrame3 != null) {
                    fullscreenVideoFrame3.requestFocus();
                }
            }
        }
    }

    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¨\u0006\u000b¸\u0006\u0000"}, d2 = {"com/bytedance/android/annie/container/fragment/AnnieFragment$createCard$3$4", "Lcom/bytedance/android/annie/api/card/IHybridComponent$IOnScrollChangeListener;", "onScrollChange", "", "component", "Lcom/bytedance/android/annie/api/card/IHybridComponent;", "scrollX", "", "scrollY", "oldScrollX", "oldScrollY", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h implements IHybridComponent.d {
        h() {
        }

        @Override // com.bytedance.android.annie.api.card.IHybridComponent.d
        public void a(IHybridComponent iHybridComponent, int i, int i2, int i3, int i4) {
            FragmentParamVo f1276b;
            BaseHybridParamVo f1566c;
            AbsSubFragmentProxy absSubFragmentProxy;
            FragmentParamVo f1276b2;
            BaseHybridParamVo f1566c2;
            BaseHybridParamVo f1566c3;
            IHybridComponent iHybridComponent2 = (IHybridComponent) ZeusTransformUtils.wrapperContextForParams(iHybridComponent, IHybridComponent.class, "com.byted.broadcast.lite");
            AnnieFragment.this.J = i2;
            if (i2 > 0 && (f1276b2 = AnnieFragment.this.getF1276b()) != null && (f1566c2 = f1276b2.getF1566c()) != null && f1566c2.getL()) {
                FragmentParamVo f1276b3 = AnnieFragment.this.getF1276b();
                if ((f1276b3 != null && (f1566c3 = f1276b3.getF1566c()) != null && f1566c3.getT() && AnnieFragment.this.T == 3) || AnnieFragment.this.p()) {
                    AbsSubFragmentProxy absSubFragmentProxy2 = AnnieFragment.this.p;
                    if (absSubFragmentProxy2 != null) {
                        absSubFragmentProxy2.d();
                    }
                    View view = AnnieFragment.this.f;
                    if (view != null) {
                        view.setAlpha(RangesKt.coerceAtMost(Math.abs(i2 / (AnnieFragment.this.s() + AnnieFragment.this.W)), 1.0f));
                    }
                }
            } else if (i2 == 0 && (f1276b = AnnieFragment.this.getF1276b()) != null && (f1566c = f1276b.getF1566c()) != null && f1566c.getL() && (absSubFragmentProxy = AnnieFragment.this.p) != null) {
                absSubFragmentProxy.c();
            }
            IHybridComponent.d dVar = AnnieFragment.this.H;
            if (dVar != null) {
                dVar.a(iHybridComponent2, i, i2, i3, i4);
            }
        }
    }

    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000Y\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0096\u0001J\u0011\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H\u0096\u0001J\t\u0010\f\u001a\u00020\u0003H\u0096\u0001J\t\u0010\r\u001a\u00020\u0003H\u0096\u0001J\t\u0010\u000e\u001a\u00020\u0003H\u0096\u0001J7\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00072\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0096\u0001J\u0011\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H\u0096\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u0096\u0001J\t\u0010\u001b\u001a\u00020\u0003H\u0096\u0001J#\u0010\u001c\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\tH\u0096\u0001J\t\u0010 \u001a\u00020\u0003H\u0096\u0001J\t\u0010!\u001a\u00020\u0003H\u0096\u0001J\u001f\u0010\"\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00052\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\t0$H\u0096\u0001J\t\u0010%\u001a\u00020\u0003H\u0096\u0001J\t\u0010&\u001a\u00020\u0003H\u0096\u0001J\u0018\u0010'\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\tH\u0016J\t\u0010(\u001a\u00020\u0003H\u0096\u0001J\u0015\u0010)\u001a\u00020\u00032\n\b\u0002\u0010*\u001a\u0004\u0018\u00010+H\u0096\u0001J\t\u0010,\u001a\u00020\u0003H\u0096\u0001J\u0019\u0010-\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\tH\u0096\u0001J\t\u0010.\u001a\u00020\u0003H\u0096\u0001J'\u0010/\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\b\u00100\u001a\u0004\u0018\u00010\tH\u0096\u0001J\u001b\u00101\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u00102\u001a\u00020\u0019H\u0096\u0001J\u0013\u00103\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0096\u0001J\t\u00104\u001a\u00020\u0003H\u0096\u0001J\b\u00105\u001a\u00020\u0003H\u0016J\b\u00106\u001a\u00020\u0003H\u0016J\t\u00107\u001a\u00020\u0003H\u0096\u0001J!\u00108\u001a\u00020\u00032\u0006\u00109\u001a\u00020\t2\u0006\u0010:\u001a\u00020\t2\u0006\u0010;\u001a\u00020\u0019H\u0096\u0001J\u0011\u0010<\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u0019H\u0096\u0001J\u0019\u0010<\u001a\u00020\u00032\u0006\u00102\u001a\u00020\u00192\u0006\u0010=\u001a\u00020\tH\u0096\u0001J\t\u0010>\u001a\u00020\u0003H\u0096\u0001J\t\u0010?\u001a\u00020\u0003H\u0096\u0001¨\u0006@"}, d2 = {"com/bytedance/android/annie/container/fragment/AnnieFragment$createFragmentProxyCommonLifecycle$1", "Lcom/bytedance/android/annie/api/monitor/ICommonLifecycle;", "onAttachView", "", "view", "Landroid/view/View;", "hybridType", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "pageType", "", "onBeforeCreateRenderData", "hybridView", "onBeforeGlobalPropsInitialize", "onBeforeInitialPropsInitialize", "onBeforeJsbRegister", "onBeforeLoadRequest", "url", "resType", "Lcom/bytedance/android/annie/api/resource/AnnieResType;", "type", "extraParam", "", "", "onBeforeLynxEnvInitialize", "coldInit", "", "onBeforeOpenContainer", "onCardLoadStart", "onContainerError", "errorCode", "", "errorMessage", "onContainerInitEnd", "onContainerInitStart", "onCreateRenderData", "stateKeys", "", "onEngineLoadEnd", "onEngineLoadStart", "onFallback", "onGlobalPropsInitialized", "onInit", "bundle", "Landroid/os/Bundle;", "onInitialPropsInitialized", "onInnerFallback", "onJsbRegistered", "onLoadFail", "reason", "onLoadStart", "isOffline", "onLoadSuccess", "onLynxEnvInitialized", "onPrepareComponentEnd", "onPrepareComponentStart", "onPrepareInitDataEnd", "onPrepareInitDataStart", "scheme", "fallbackUrl", "isFallback", "onPrepareTemplateEnd", "resFrom", "onPrepareTemplateStart", "onRelease", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class i implements ICommonLifecycle {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AnnieFragment f1305a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ICommonLifecycle f1306b;

        /* renamed from: c, reason: collision with root package name */
        private final /* synthetic */ ICommonLifecycle f1307c;

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a() {
            this.f1307c.a();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(int i, String str) {
            kotlin.jvm.internal.l.d(str, "errorMessage");
            this.f1307c.a(i, str);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(Bundle bundle) {
            this.f1307c.a(bundle);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(View view) {
            kotlin.jvm.internal.l.d(view, "hybridView");
            this.f1307c.a(view);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(View view, int i, String str) {
            kotlin.jvm.internal.l.d(str, "errorMessage");
            this.f1307c.a(view, i, str);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(View view, IHybridComponent.b bVar, String str) {
            kotlin.jvm.internal.l.d(view, "view");
            kotlin.jvm.internal.l.d(bVar, "hybridType");
            this.f1307c.a(view, bVar, str);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(View view, String str, String str2) {
            this.f1307c.a(view, str, str2);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(View view, Set<String> set) {
            Set<String> set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(view, "hybridView");
            kotlin.jvm.internal.l.d(set2, "stateKeys");
            this.f1307c.a(view, set2);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(View view, boolean z) {
            this.f1307c.a(view, z);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, Object> map) {
            Map<String, Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "url");
            kotlin.jvm.internal.l.d(annieResType, "resType");
            kotlin.jvm.internal.l.d(bVar, "type");
            this.f1307c.a(str, annieResType, bVar, map2);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(String str, String str2, boolean z) {
            kotlin.jvm.internal.l.d(str, "scheme");
            kotlin.jvm.internal.l.d(str2, "fallbackUrl");
            this.f1307c.a(str, str2, z);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(boolean z) {
            this.f1307c.a(z);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void a(boolean z, String str) {
            kotlin.jvm.internal.l.d(str, "resFrom");
            this.f1307c.a(z, str);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void b() {
            this.f1307c.b();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void b(View view) {
            this.f1307c.b(view);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void b(boolean z) {
            this.f1307c.b(z);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void c() {
            this.f1307c.c();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void d() {
            this.f1307c.d();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void g() {
            this.f1307c.g();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void h() {
            this.f1307c.h();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void i() {
            this.f1307c.i();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void j() {
            this.f1307c.j();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void k() {
            this.f1307c.k();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void l() {
            this.f1307c.l();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void m() {
            this.f1307c.m();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void n() {
            this.f1307c.n();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void o() {
            this.f1307c.o();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void p() {
            this.f1307c.p();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void q() {
            this.f1307c.q();
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void r() {
            this.f1307c.r();
        }

        i(AnnieFragment annieFragment, ICommonLifecycle iCommonLifecycle) {
            ICommonLifecycle iCommonLifecycle2 = (ICommonLifecycle) ZeusTransformUtils.wrapperContextForParams(iCommonLifecycle, ICommonLifecycle.class, "com.byted.broadcast.lite");
            this.f1305a = annieFragment;
            this.f1306b = iCommonLifecycle2;
            this.f1307c = iCommonLifecycle2;
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void e() {
            this.f1306b.e();
            AnnieFragmentManager.c(this.f1305a.getF1344b());
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public void f() {
            this.f1306b.f();
            AnnieFragmentManager.a(this.f1305a.getF1344b(), this.f1305a);
        }

        @Override // com.bytedance.android.annie.api.monitor.ICommonLifecycle
        public boolean b(int i, String str) {
            kotlin.jvm.internal.l.d(str, "errorMessage");
            boolean b2 = this.f1306b.b(i, str);
            if (!b2) {
                View view = this.f1305a.g;
                if (view != null) {
                    view.setBackgroundColor(Color.parseColor("white"));
                }
                AbsSubFragmentProxy absSubFragmentProxy = this.f1305a.t;
                if (absSubFragmentProxy != null) {
                    absSubFragmentProxy.c();
                }
                AbsSubFragmentProxy absSubFragmentProxy2 = this.f1305a.v;
                if (absSubFragmentProxy2 != null) {
                    absSubFragmentProxy2.d();
                }
                FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(this.f1305a.c(ZeusTransformUtils.mapRes(R.id.hybrid_view_container, "id", "hybrid_view_container")), FrameLayout.class, "com.byted.broadcast.lite");
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
            }
            return b2;
        }
    }

    private final ICommonLifecycle b(ICommonLifecycle iCommonLifecycle) {
        return (ICommonLifecycle) ZeusTransformUtils.preCheckCast(new i(this, (ICommonLifecycle) ZeusTransformUtils.wrapperContextForParams(iCommonLifecycle, ICommonLifecycle.class, "com.byted.broadcast.lite")), ICommonLifecycle.class, "com.byted.broadcast.lite");
    }

    public final void a(ICommonLifecycle iCommonLifecycle) {
        this.f1277c = (ICommonLifecycle) ZeusTransformUtils.wrapperContextForParams(iCommonLifecycle, ICommonLifecycle.class, "com.byted.broadcast.lite");
    }

    public final void a(Latch.d dVar) {
        this.d = (Latch.d) ZeusTransformUtils.wrapperContextForParams(dVar, Latch.d.class, "com.byted.broadcast.lite");
    }

    public final void a(AnnieContext annieContext) {
        this.e = annieContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(WebView webView) {
        BaseHybridParamVo f1566c;
        String str;
        FragmentParamVo fragmentParamVo = this.f1276b;
        if (fragmentParamVo == null || (f1566c = fragmentParamVo.getF1566c()) == null || !f1566c.getEnableShare()) {
            return;
        }
        ShareInfo r2 = r();
        String url = webView.getUrl();
        if (url == null || (str = url.toString()) == null) {
            str = "";
        }
        r2.b(str);
        if (Build.VERSION.SDK_INT >= 19) {
            webView.evaluateJavascript("document.title", (ValueCallback) ZeusTransformUtils.preCheckCast(new o(), ValueCallback.class, "com.byted.broadcast.lite"));
            webView.evaluateJavascript("document.getElementsByName('description')[0].content", (ValueCallback) ZeusTransformUtils.preCheckCast(new p(), ValueCallback.class, "com.byted.broadcast.lite"));
            webView.evaluateJavascript("document.getElementsByTagName('link')[0].href", (ValueCallback) ZeusTransformUtils.preCheckCast(new q(), ValueCallback.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(WebView webView) {
        kotlin.jvm.internal.l.d(webView, "webView");
        if (kotlin.jvm.internal.l.a(Looper.myLooper(), Looper.getMainLooper())) {
            b(webView);
            return;
        }
        IHybridComponent g2 = getF955a();
        if (!ZeusTransformUtils.instanceOf(g2, FrameLayout.class)) {
            g2 = null;
        }
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(g2, FrameLayout.class, "com.byted.broadcast.lite");
        if (frameLayout != null) {
            frameLayout.post((Runnable) ZeusTransformUtils.preCheckCast(new r(webView), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class r implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ WebView f1323b;

        r(WebView webView) {
            this.f1323b = webView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AnnieFragment.this.b(this.f1323b);
        }
    }

    public final void l() {
        BaseHybridParamVo f1566c;
        View view;
        View view2;
        FragmentParamVo fragmentParamVo = this.f1276b;
        if (fragmentParamVo == null || (f1566c = fragmentParamVo.getF1566c()) == null || getF955a() == null) {
            return;
        }
        IHybridComponent g2 = getF955a();
        boolean z2 = true;
        int i2 = 0;
        if ((g2 == null || !g2.e()) && !f1566c.getIsFullScreen()) {
            z2 = false;
        }
        int i3 = z2 ? 0 : 8;
        if (!f1566c.getT() || f1566c.getShowBack()) {
            if (!(f1566c.getJ() ? f1566c.getShowClose() : false) && z2) {
                i2 = 8;
            }
        }
        if (f1566c.getShowClose() && (view2 = this.i) != null) {
            view2.setVisibility(i2);
        }
        if (f1566c.getShowBack() && (view = this.h) != null) {
            view.setVisibility(i3);
        }
        if (f1566c.getL()) {
            View view3 = this.l;
            if (view3 != null) {
                view3.setVisibility(i3);
            }
            View view4 = this.m;
            if (view4 != null) {
                view4.setVisibility(i2);
            }
        }
    }

    static /* synthetic */ void a(AnnieFragment annieFragment, boolean z2, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendKeyboardJsEvent");
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        annieFragment.a(z2, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z2, int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", z2);
            jSONObject.put("height", i2);
            a("H5_keyboardStatusChange", (String) jSONObject);
            a("keyboardStatusChange", (String) jSONObject);
        } catch (JSONException unused) {
        }
    }

    private final Window G() {
        Dialog dialog;
        if (p()) {
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity != null) {
                return fragmentActivity.getWindow();
            }
            return null;
        }
        DialogFragment dialogFragment = (DialogFragment) ZeusTransformUtils.preCheckCast(getParentFragment(), DialogFragment.class, "com.byted.broadcast.lite");
        if (dialogFragment == null || (dialog = dialogFragment.getDialog()) == null) {
            return null;
        }
        return dialog.getWindow();
    }

    private final View H() {
        Window G = G();
        if (G == null) {
            return null;
        }
        View findViewById = G.getDecorView().findViewById(android.R.id.content);
        if (!ZeusTransformUtils.instanceOf(findViewById, ViewGroup.class)) {
            findViewById = null;
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById, ViewGroup.class, "com.byted.broadcast.lite");
        if (viewGroup != null) {
            return viewGroup.getChildAt(0);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean I() {
        BaseHybridParamVo f1566c;
        if (AnnieEnv.f1249c.j() && AnnieEnv.f1249c.e().getF980b()) {
            return false;
        }
        FragmentParamVo fragmentParamVo = this.f1276b;
        if (fragmentParamVo != null && (f1566c = fragmentParamVo.getF1566c()) != null) {
            if (f1566c.getO() != -1) {
                return false;
            }
            return f1566c.getIsFullScreen() ? f1566c.getHideStatusBar() || f1566c.getV() : f1566c.getIsPopUp();
        }
        return false;
    }

    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"com/bytedance/android/annie/container/fragment/AnnieFragment$bindKeyboardEvent$1", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "DEFAULT_KB_HEIGHT_DP", "", "ESTIMATED_KB_DP", "SPAN", "alreadyOpen", "", "rect", "Landroid/graphics/Rect;", "onGlobalLayout", "", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: b, reason: collision with root package name */
        private boolean f1297b;

        /* renamed from: c, reason: collision with root package name */
        private final int f1298c = 100;
        private final int d = 48;
        private final int e;
        private final Rect f;

        c() {
            this.e = 100 + (Build.VERSION.SDK_INT < 21 ? 0 : 48);
            this.f = new Rect();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            Object f;
            View childAt;
            FragmentParamVo f1276b;
            BaseHybridParamVo f1566c;
            try {
                o.a aVar = kotlin.o.a;
            } catch (Throwable th) {
                o.a aVar2 = kotlin.o.a;
                f = kotlin.o.f(kotlin.p.a(th));
            }
            if (AnnieFragment.this.Q != null) {
                View view = AnnieFragment.this.Q;
                kotlin.ab abVar = null;
                if ((view != null ? view.getRootView() : null) == null) {
                    return;
                }
                int a2 = ResUtil.f1589a.a(this.e);
                View view2 = AnnieFragment.this.Q;
                if (view2 != null) {
                    view2.getWindowVisibleDisplayFrame(this.f);
                }
                int i = this.f.bottom - this.f.top;
                if (AnnieFragment.this.R == i) {
                    return;
                }
                AnnieFragment.this.R = i;
                View view3 = AnnieFragment.this.Q;
                if (view3 != null) {
                    View rootView = view3.getRootView();
                    kotlin.jvm.internal.l.b(rootView, "it.rootView");
                    int height = rootView.getHeight() - i;
                    boolean z = height >= a2;
                    if (AnnieFragment.this.I()) {
                        int i2 = -1;
                        if (z) {
                            if (Build.VERSION.SDK_INT < 19 || (f1276b = AnnieFragment.this.getF1276b()) == null || (f1566c = f1276b.getF1566c()) == null || !f1566c.getHideStatusBar()) {
                                View view4 = AnnieFragment.this.Q;
                                if (!ZeusTransformUtils.instanceOf(view4, ViewGroup.class)) {
                                    view4 = null;
                                }
                                ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view4, ViewGroup.class, "com.byted.broadcast.lite");
                                int height2 = (viewGroup == null || (childAt = viewGroup.getChildAt(0)) == null) ? 0 : view3.getHeight() - childAt.getHeight();
                                if (height2 == 0) {
                                    com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.Y;
                                    kotlin.jvm.internal.l.b(dVar, "AnnieConfigSettingKeys.H…IX_KEYBOARD_RESIZE_HEIGHT");
                                    Boolean a3 = dVar.a();
                                    kotlin.jvm.internal.l.b(a3, "AnnieConfigSettingKeys.H…BOARD_RESIZE_HEIGHT.value");
                                    if (((Boolean) ZeusTransformUtils.preCheckCast(a3, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !AnnieFragment.this.p()) {
                                        View rootView2 = view3.getRootView();
                                        kotlin.jvm.internal.l.b(rootView2, "it.rootView");
                                        if (rootView2.getHeight() == ResUtil.f1589a.a((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"))) {
                                            height2 = StatusBarUtils.f1598a.a((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                                        }
                                    }
                                }
                                i2 = i + height2;
                            } else {
                                i2 = i + StatusBarUtils.f1598a.a((Context) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieFragment.this.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                            }
                        }
                        com.bytedance.android.annie.service.setting.d<Boolean> dVar2 = com.bytedance.android.annie.service.setting.a.V;
                        kotlin.jvm.internal.l.b(dVar2, "AnnieConfigSettingKeys.FIX_ANNIE_INPUT_ADAPTER");
                        Boolean a4 = dVar2.a();
                        kotlin.jvm.internal.l.b(a4, "AnnieConfigSettingKeys.F…ANNIE_INPUT_ADAPTER.value");
                        if (!((Boolean) ZeusTransformUtils.preCheckCast(a4, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                            view3.getLayoutParams().height = i2;
                            view3.requestLayout();
                        } else if (z) {
                            view3.scrollBy(0, view3.getHeight() - i);
                        } else {
                            view3.scrollTo(0, 0);
                        }
                    }
                    if (z == this.f1297b) {
                        return;
                    }
                    this.f1297b = z;
                    if (z) {
                        if (!AnnieFragment.this.P) {
                            AnnieFragment.this.P = true;
                            AnnieFragment.this.a(true, (int) ResUtil.f1589a.a(height));
                        }
                    } else if (AnnieFragment.this.P) {
                        AnnieFragment.this.P = false;
                        AnnieFragment.a(AnnieFragment.this, false, 0, 2, null);
                    }
                    abVar = kotlin.ab.a;
                }
                f = kotlin.o.f(abVar);
                Throwable c2 = kotlin.o.c(f);
                if (c2 != null) {
                    ALogger.f1693a.a("AnnieFragment", c2);
                }
            }
        }
    }

    private final void J() {
        ViewTreeObserver viewTreeObserver;
        this.Q = H();
        this.O = (ViewTreeObserver.OnGlobalLayoutListener) ZeusTransformUtils.preCheckCast(new c(), ViewTreeObserver.OnGlobalLayoutListener.class, "com.byted.broadcast.lite");
        View view = this.Q;
        if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(this.O);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void d() {
        BaseHybridParamVo f1566c;
        if (p()) {
            FragmentParamVo fragmentParamVo = this.f1276b;
            String url = (fragmentParamVo == null || (f1566c = fragmentParamVo.getF1566c()) == null) ? null : f1566c.getUrl();
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(url, CharSequence.class, "com.byted.broadcast.lite");
            if (charSequence == null || kotlin.e.n.a(charSequence)) {
                FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                if (fragmentActivity != null) {
                    fragmentActivity.finish();
                    return;
                }
                return;
            }
            if (kotlin.jvm.internal.l.a(Uri.parse(url).getQueryParameter("intercept_back"), "1")) {
                IHybridComponent g2 = getF955a();
                if (g2 != null) {
                    g2.a("H5_webcastPageQuit", (String) new JSONObject());
                    return;
                }
                return;
            }
            FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity2 != null) {
                fragmentActivity2.finish();
                return;
            }
            return;
        }
        if (getParentFragment() == null || !ZeusTransformUtils.instanceOf(getParentFragment(), DialogFragment.class)) {
            return;
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            throw new kotlin.u("null cannot be cast to non-null type android.support.v4.app.DialogFragment");
        }
        ((DialogFragment) ZeusTransformUtils.preCheckCast(parentFragment, DialogFragment.class, "com.byted.broadcast.lite")).dismissAllowingStateLoss();
    }

    private final void a(boolean z2, String str, JSONObject jSONObject) {
        com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.Z;
        kotlin.jvm.internal.l.b(dVar, "AnnieConfigSettingKeys.A…TRY_FIX_FORBID_RIGHT_BACK");
        Boolean a2 = dVar.a();
        kotlin.jvm.internal.l.b(a2, "AnnieConfigSettingKeys.A…X_FORBID_RIGHT_BACK.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && b() == IHybridComponent.b.H5) {
            View view = getView();
            if (!ZeusTransformUtils.instanceOf(view, ForceInterceptConstraintLayout.class)) {
                view = null;
            }
            ForceInterceptConstraintLayout forceInterceptConstraintLayout = (ForceInterceptConstraintLayout) ZeusTransformUtils.preCheckCast(view, ForceInterceptConstraintLayout.class, "com.byted.broadcast.lite");
            if (forceInterceptConstraintLayout != null) {
                forceInterceptConstraintLayout.setFocusableInTouchMode(true);
                forceInterceptConstraintLayout.requestFocus();
                forceInterceptConstraintLayout.setOnDispatchKeyEvent((Function1) ZeusTransformUtils.preCheckCast(new ac(str, jSONObject, z2), Function1.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        View view2 = getView();
        if (view2 != null) {
            view2.setFocusableInTouchMode(true);
            view2.requestFocus();
            view2.setOnKeyListener((View.OnKeyListener) ZeusTransformUtils.preCheckCast(new ad(str, jSONObject, z2), View.OnKeyListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/view/View;", "i", "", "keyEvent", "Landroid/view/KeyEvent;", "invoke", "com/bytedance/android/annie/container/fragment/AnnieFragment$setCloseByGesture$2$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$ad */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class ad implements View.OnKeyListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1289b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ JSONObject f1290c;
        final /* synthetic */ boolean d;

        ad(String str, JSONObject jSONObject, boolean z) {
            this.f1289b = str;
            this.f1290c = jSONObject;
            this.d = z;
        }

        @Override // android.view.View.OnKeyListener
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final boolean onKey(View view, int i, KeyEvent keyEvent) {
            kotlin.jvm.internal.l.d(keyEvent, "keyEvent");
            if (i != 4 || keyEvent.getAction() != 1) {
                return false;
            }
            IHybridComponent g = AnnieFragment.this.getF955a();
            if (g != null) {
                g.a(this.f1289b, (String) this.f1290c);
            }
            return !this.d;
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void a(boolean z2) {
        a(z2, "on_key_back", new JSONObject());
    }

    public boolean m() {
        return this.J > 0;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void j() {
        IHybridComponent g2 = getF955a();
        if (g2 != null) {
            g2.f();
        }
    }

    @Override // com.bytedance.android.annie.api.bridge.IShareInfoProvider
    public void a() {
        IHybridComponent g2 = getF955a();
        if (g2 != null) {
            IHybridComponent.a.a(g2, (String) null, (Map) null, 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(boolean z2) {
        AnnieFragmentHelper.a(getF955a(), z2);
        IScreenShotProvider iScreenShotProvider = this.S;
        if (iScreenShotProvider != null) {
            iScreenShotProvider.a(z2);
        }
    }

    public final void b(boolean z2) {
        if (z2 == this.ac) {
            return;
        }
        this.ac = z2;
        this.ae.add(Observable.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new w(z2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(x.f1332a, Consumer.class, "com.byted.broadcast.lite")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String f(boolean z2) {
        if (z2) {
            return this.ad ? "app" : "page";
        }
        if (z2) {
            throw new kotlin.l();
        }
        return Annie.f941a.a() ? "app" : "page";
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        if (this.ac) {
            this.ad = Annie.f941a.a();
        }
        b(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        IHybridComponent g2 = getF955a();
        if (!ZeusTransformUtils.instanceOf(g2, AnnieCard.class)) {
            g2 = null;
        }
        AnnieCard annieCard = (AnnieCard) ZeusTransformUtils.preCheckCast(g2, AnnieCard.class, "com.byted.broadcast.lite");
        if (annieCard != null) {
            annieCard.h();
        }
        e(false);
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity == null || !fragmentActivity.isFinishing()) {
            return;
        }
        AnnieFragmentManager.c(getF1344b());
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        e(true);
        IHybridComponent g2 = getF955a();
        if (!ZeusTransformUtils.instanceOf(g2, AnnieCard.class)) {
            g2 = null;
        }
        AnnieCard annieCard = (AnnieCard) ZeusTransformUtils.preCheckCast(g2, AnnieCard.class, "com.byted.broadcast.lite");
        if (annieCard != null) {
            annieCard.g();
        }
        if (AnnieFragmentManager.a(this)) {
            b(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        Disposable disposable = this.C;
        if (disposable != null) {
            disposable.dispose();
        }
        this.ae.dispose();
        IScreenShotProvider iScreenShotProvider = this.S;
        if (iScreenShotProvider != null) {
            iScreenShotProvider.a(false);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void i() {
        AbsSubFragmentProxy absSubFragmentProxy = this.t;
        if (absSubFragmentProxy != null) {
            absSubFragmentProxy.c();
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IRadiusLayout
    public void setRadius(float radius) {
        IHybridComponent g2 = getF955a();
        if (g2 != null) {
            g2.setRadius(radius);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IRadiusLayout
    public void a(float f2, float f3, float f4, float f5) {
        IHybridComponent g2 = getF955a();
        if (g2 != null) {
            g2.a(f2, f3, f4, f5);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.l.d(permissions, "permissions");
        kotlin.jvm.internal.l.d(grantResults, "grantResults");
        ICalendarProvider iCalendarProvider = this.N;
        if (iCalendarProvider != null) {
            iCalendarProvider.a(requestCode, permissions, grantResults);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void a(IJSBridgeManager iJSBridgeManager) {
        IJSBridgeManager iJSBridgeManager2 = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(AbilityService.f1692a.a((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            this.G.add(entry.getValue());
            iJSBridgeManager2.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (e.b) ZeusTransformUtils.preCheckCast(entry.getValue(), e.b.class, "com.byted.broadcast.lite"));
        }
        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(InnerMethodCollection.a((HybridFragment) ZeusTransformUtils.preCheckCast(this, HybridFragment.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
            iJSBridgeManager2.a((String) ZeusTransformUtils.preCheckCast(entry2.getKey(), String.class, "com.byted.broadcast.lite"), (e.b) ZeusTransformUtils.preCheckCast(entry2.getValue(), e.b.class, "com.byted.broadcast.lite"));
        }
        Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(InnerMethodCollection.b((HybridFragment) ZeusTransformUtils.preCheckCast(this, HybridFragment.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it3.hasNext()) {
            Map.Entry entry3 = (Map.Entry) ZeusTransformUtils.preCheckCast(it3.next(), Map.Entry.class, "com.byted.broadcast.lite");
            iJSBridgeManager2.a((String) ZeusTransformUtils.preCheckCast(entry3.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(entry3.getValue(), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite"));
        }
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity != null) {
            Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(JSBridgeService.f1694a.a(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it4.hasNext()) {
                BaseJSBridgeMethodFactory baseJSBridgeMethodFactory = (BaseJSBridgeMethodFactory) ZeusTransformUtils.preCheckCast(it4.next(), BaseJSBridgeMethodFactory.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(fragmentActivity, "activity");
                Iterator it5 = ((Iterable) ZeusTransformUtils.preCheckCast(baseJSBridgeMethodFactory.a((Activity) ZeusTransformUtils.preCheckCast(fragmentActivity, Activity.class, "com.byted.broadcast.lite"), (HybridFragment) ZeusTransformUtils.preCheckCast(this, HybridFragment.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it5.hasNext()) {
                    Map.Entry entry4 = (Map.Entry) ZeusTransformUtils.preCheckCast(it5.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    iJSBridgeManager2.a((String) ZeusTransformUtils.preCheckCast(entry4.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.a.d) ZeusTransformUtils.preCheckCast(entry4.getValue(), com.bytedance.ies.web.a.d.class, "com.byted.broadcast.lite"));
                }
                Iterator it6 = ((Iterable) ZeusTransformUtils.preCheckCast(baseJSBridgeMethodFactory.a((HybridFragment) ZeusTransformUtils.preCheckCast(this, HybridFragment.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it6.hasNext()) {
                    Map.Entry entry5 = (Map.Entry) ZeusTransformUtils.preCheckCast(it6.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    iJSBridgeManager2.a((String) ZeusTransformUtils.preCheckCast(entry5.getKey(), String.class, "com.byted.broadcast.lite"), (e.b) ZeusTransformUtils.preCheckCast(entry5.getValue(), e.b.class, "com.byted.broadcast.lite"));
                }
                Iterator it7 = ((Iterable) ZeusTransformUtils.preCheckCast(baseJSBridgeMethodFactory.a((Context) ZeusTransformUtils.preCheckCast(fragmentActivity, Context.class, "com.byted.broadcast.lite"), (HybridFragment) ZeusTransformUtils.preCheckCast(this, HybridFragment.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it7.hasNext()) {
                    Map.Entry entry6 = (Map.Entry) ZeusTransformUtils.preCheckCast(it7.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    this.G.add(entry6.getValue());
                    iJSBridgeManager2.a((String) ZeusTransformUtils.preCheckCast(entry6.getKey(), String.class, "com.byted.broadcast.lite"), (e.b) ZeusTransformUtils.preCheckCast(entry6.getValue(), e.b.class, "com.byted.broadcast.lite"));
                }
                Iterator it8 = ((Iterable) ZeusTransformUtils.preCheckCast(baseJSBridgeMethodFactory.b((HybridFragment) ZeusTransformUtils.preCheckCast(this, HybridFragment.class, "com.byted.broadcast.lite")).entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it8.hasNext()) {
                    Map.Entry entry7 = (Map.Entry) ZeusTransformUtils.preCheckCast(it8.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    iJSBridgeManager2.a((String) ZeusTransformUtils.preCheckCast(entry7.getKey(), String.class, "com.byted.broadcast.lite"), (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(entry7.getValue(), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite"));
                }
            }
            AbilityService abilityService = AbilityService.f1692a;
            kotlin.jvm.internal.l.b(fragmentActivity, "activity");
            ICalendarProvider a2 = abilityService.a((Context) ZeusTransformUtils.preCheckCast(fragmentActivity, Context.class, "com.byted.broadcast.lite"), (Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite"));
            this.N = a2;
            if (a2 != null) {
                iJSBridgeManager2.a("calendar", a2.a());
            }
        }
        if (((FrameLayout) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.hybrid_view_container, "id", "hybrid_view_container")), FrameLayout.class, "com.byted.broadcast.lite")) != null) {
            AbilityService abilityService2 = AbilityService.f1692a;
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(c(ZeusTransformUtils.mapRes(R.id.hybrid_view_container, "id", "hybrid_view_container")), FrameLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(frameLayout, "hybrid_view_container");
            e.b a3 = abilityService2.a((View) ZeusTransformUtils.preCheckCast(frameLayout, View.class, "com.byted.broadcast.lite"));
            if (a3 != null) {
                iJSBridgeManager2.a("clipScreen", a3);
            }
        }
    }

    private final void K() {
        this.S = AbilityService.f1692a.a((HybridFragment) ZeusTransformUtils.preCheckCast(this, HybridFragment.class, "com.byted.broadcast.lite"), (Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
        this.C = Observable.timer(1500L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new j(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(k.f1309a, Consumer.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void a(String str) {
        kotlin.jvm.internal.l.d(str, "title");
        TextView textView = this.n;
        if (textView != null) {
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public void setOnScrollChangeListener(IHybridComponent.d dVar) {
        IHybridComponent.d dVar2 = (IHybridComponent.d) ZeusTransformUtils.wrapperContextForParams(dVar, IHybridComponent.d.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(dVar2, "l");
        this.H = dVar2;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void setJSBridgeListener(IHybridComponent.c cVar) {
        IHybridComponent.c cVar2 = (IHybridComponent.c) ZeusTransformUtils.wrapperContextForParams(cVar, IHybridComponent.c.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(cVar2, "listener");
        this.I = cVar2;
        IHybridComponent g2 = getF955a();
        if (g2 != null) {
            g2.setJSBridgeListener(cVar2);
        }
    }

    public final void a(int i2) {
        this.T = i2;
        if (i2 == 3) {
            View view = this.U;
            if (view != null) {
                view.setVisibility(8);
            }
            if (n() && AnnieEnv.f1249c.e().getF981c()) {
                com.bytedance.android.annie.util.g.a((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), (Boolean) false);
                this.Z = true;
            }
        } else if (i2 == 4) {
            View view2 = this.U;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            if (n() && AnnieEnv.f1249c.e().getF981c() && this.Z) {
                com.bytedance.android.annie.util.g.b((Activity) ZeusTransformUtils.preCheckCast((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"));
                this.Z = false;
            }
        }
        b(i2);
    }

    public final boolean n() {
        FragmentParamVo fragmentParamVo;
        BaseHybridParamVo f1566c;
        FragmentParamVo fragmentParamVo2;
        BaseHybridParamVo f1566c2;
        com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.n;
        kotlin.jvm.internal.l.b(dVar, "AnnieConfigSettingKeys.E…ULL_UP_ADAPTER_STATUS_BAR");
        Boolean a2 = dVar.a();
        kotlin.jvm.internal.l.b(a2, "AnnieConfigSettingKeys.E…_ADAPTER_STATUS_BAR.value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() && o() && (fragmentParamVo = this.f1276b) != null && (f1566c = fragmentParamVo.getF1566c()) != null && f1566c.getT() && (fragmentParamVo2 = this.f1276b) != null && (f1566c2 = fragmentParamVo2.getF1566c()) != null && f1566c2.getL();
    }

    public final void a(View view, float f2) {
        kotlin.jvm.internal.l.d(view, "bottomSheet");
        View view2 = this.i;
        if (view2 != null) {
            view2.setAlpha(f2);
        }
        a(f2);
    }

    private final void a(float f2) {
        int i2 = this.W;
        if (i2 > 0) {
            int a2 = ((int) (i2 * f2)) + ResUtil.f1589a.a(9);
            if (Math.abs(a2 - this.X) > 1) {
                this.X = a2;
                View view = this.k;
                if (view != null) {
                    view.setPadding(0, a2, 0, 0);
                }
            }
        }
    }

    public final void c(boolean z2) {
        FragmentParamVo fragmentParamVo;
        BaseHybridParamVo f1566c;
        IHybridComponent g2 = getF955a();
        if (g2 != null && g2.e() && (fragmentParamVo = this.f1276b) != null && (f1566c = fragmentParamVo.getF1566c()) != null && f1566c.getShowBack()) {
            View view = this.h;
            if (view != null) {
                view.setVisibility(z2 ? 0 : 8);
                return;
            }
            return;
        }
        View view2 = this.i;
        if (view2 != null) {
            view2.setVisibility(z2 ? 0 : 8);
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.l.d(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (D()) {
            IHybridComponent g2 = getF955a();
            if (!ZeusTransformUtils.instanceOf(g2, AnnieCard.class)) {
                g2 = null;
            }
            AnnieCard annieCard = (AnnieCard) ZeusTransformUtils.preCheckCast(g2, AnnieCard.class, "com.byted.broadcast.lite");
            if (annieCard != null) {
                FrameLayout.LayoutParams E = E();
                annieCard.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(E, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
                IHybridComponent g3 = getF955a();
                AnnieCard annieCard2 = (AnnieCard) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(g3, AnnieCard.class) ? g3 : null, AnnieCard.class, "com.byted.broadcast.lite");
                if (annieCard2 != null) {
                    annieCard2.a(E.width, E.height);
                }
            }
        }
    }

    public final boolean p() {
        BaseHybridParamVo f1566c;
        FragmentParamVo fragmentParamVo = this.f1276b;
        return (fragmentParamVo == null || (f1566c = fragmentParamVo.getF1566c()) == null || !f1566c.getIsFullScreen()) ? false : true;
    }

    public final void d(boolean z2) {
        if (p()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "systemBack");
            a(z2, "containerShouldClose", jSONObject);
            return;
        }
        Fragment parentFragment = getParentFragment();
        if (!ZeusTransformUtils.instanceOf(parentFragment, BaseDialogFragment.class)) {
            parentFragment = null;
        }
        BaseDialogFragment baseDialogFragment = (BaseDialogFragment) ZeusTransformUtils.preCheckCast(parentFragment, BaseDialogFragment.class, "com.byted.broadcast.lite");
        if (baseDialogFragment != null) {
            baseDialogFragment.d(z2);
        }
    }

    /* compiled from: AnnieFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/annie/container/fragment/AnnieFragment$Companion;", "", "()V", "CALENDAR", "", "CLIP_SCREEN", "SYSTEM_BACK", "TAG", "TITLE_BAR_HEIGHT", "", "TITLE_BAR_PADDING", "VISIBLE_CHANGE_TYPE_APP", "VISIBLE_CHANGE_TYPE_PAGE", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}

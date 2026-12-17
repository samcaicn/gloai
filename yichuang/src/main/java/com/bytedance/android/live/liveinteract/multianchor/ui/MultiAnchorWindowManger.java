package com.bytedance.android.live.liveinteract.multianchor.ui;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.x;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.aq;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.data.a.a.a;
import com.bytedance.android.live.liveinteract.multianchor.pk.MultiAnchorPkDataContext;
import com.bytedance.android.live.liveinteract.multianchor.pk.j;
import com.bytedance.android.live.liveinteract.multianchor.ui.MultiAnchorWindow;
import com.bytedance.android.live.liveinteract.plantform.base.b;
import com.bytedance.android.live.liveinteract.plantform.base.g;
import com.bytedance.android.live.liveinteract.plantform.utils.m;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.af;
import com.bytedance.android.livesdk.chatroom.event.y;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.BattleScorePair;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.live.datacontext.IMutableNonNull;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.facebook.drawee.d.q;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.MaybeConverter;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.aa;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: MultiAnchorWindowManger.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ì\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0018\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u0084\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0084\u0002B9\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011J\n\u0010·\u0001\u001a\u00030¸\u0001H\u0002J\u0012\u0010¹\u0001\u001a\u00030¸\u00012\b\u0010\u008a\u0001\u001a\u00030\u008b\u0001J\n\u0010º\u0001\u001a\u00030¸\u0001H\u0002J\f\u0010»\u0001\u001a\u0005\u0018\u00010¼\u0001H\u0016J\f\u0010½\u0001\u001a\u0005\u0018\u00010¾\u0001H\u0016J\n\u0010¿\u0001\u001a\u00030À\u0001H\u0002J\b\u0010Á\u0001\u001a\u00030¸\u0001J\u0011\u0010Â\u0001\u001a\u00030¸\u00012\u0007\u0010Ã\u0001\u001a\u00020\u000eJ#\u0010Ä\u0001\u001a\u0004\u0018\u00010N2\n\u0010Å\u0001\u001a\u0005\u0018\u00010\u0085\u00012\n\u0010Æ\u0001\u001a\u0005\u0018\u00010\u0085\u0001H\u0002J\u001d\u0010Ç\u0001\u001a\u00030È\u00012\b\u0010É\u0001\u001a\u00030Ê\u00012\u0007\u0010Ë\u0001\u001a\u00020cH\u0002J'\u0010Ì\u0001\u001a\u0005\u0018\u00010¼\u00012\u0007\u0010Í\u0001\u001a\u00020\u000e2\u0007\u0010Î\u0001\u001a\u00020Z2\u0007\u0010\u0093\u0001\u001a\u00020ZH\u0002J\f\u0010Ï\u0001\u001a\u0005\u0018\u00010Ð\u0001H\u0002J\u0015\u0010Ñ\u0001\u001a\u0005\u0018\u00010¾\u00012\u0007\u0010Í\u0001\u001a\u00020\u000eH\u0002J\u0010\u0010Ò\u0001\u001a\t\u0012\u0004\u0012\u00020N0Ó\u0001H\u0016J\t\u0010Ô\u0001\u001a\u00020ZH\u0016J\u0013\u0010Õ\u0001\u001a\u00030¸\u00012\u0007\u0010Í\u0001\u001a\u00020\u000eH\u0002J\t\u0010Í\u0001\u001a\u00020\u000eH\u0016J\t\u0010Ö\u0001\u001a\u00020\u000eH\u0016J\u0012\u0010×\u0001\u001a\u00020\u000e2\u0007\u0010Ø\u0001\u001a\u00020ZH\u0016J\u001d\u0010Ù\u0001\u001a\u00030¸\u00012\b\u0010Ú\u0001\u001a\u00030Û\u00012\u0007\u0010Í\u0001\u001a\u00020\u000eH\u0016J%\u0010Ü\u0001\u001a\u00030¸\u00012\b\u0010Ú\u0001\u001a\u00030Û\u00012\t\u0010Ý\u0001\u001a\u0004\u0018\u00010ZH\u0016¢\u0006\u0003\u0010Þ\u0001J\u0013\u0010ß\u0001\u001a\u00030¸\u00012\t\u0010à\u0001\u001a\u0004\u0018\u00010.J\u0016\u0010á\u0001\u001a\u00030¸\u00012\n\u0010â\u0001\u001a\u0005\u0018\u00010°\u0001H\u0016J\u001d\u0010ã\u0001\u001a\u00030¸\u00012\u0011\u0010ä\u0001\u001a\f\u0012\u0005\u0012\u00030å\u0001\u0018\u00010Ó\u0001H\u0016J\n\u0010æ\u0001\u001a\u00030¸\u0001H\u0002J\u0014\u0010ç\u0001\u001a\u00030¸\u00012\n\u0010è\u0001\u001a\u0005\u0018\u00010\u0085\u0001J\u0015\u0010é\u0001\u001a\u00030¸\u00012\t\u0010Ë\u0001\u001a\u0004\u0018\u00010cH\u0016J\u001d\u0010ê\u0001\u001a\u00030¸\u00012\n\u0010Æ\u0001\u001a\u0005\u0018\u00010\u0085\u00012\u0007\u0010ë\u0001\u001a\u00020\u000eJ1\u0010ì\u0001\u001a\u00030¸\u00012\u0013\u0010í\u0001\u001a\u000e\u0012\u0007\b\u0001\u0012\u00030\u0085\u0001\u0018\u00010î\u00012\n\u0010ï\u0001\u001a\u0005\u0018\u00010ð\u0001H\u0016¢\u0006\u0003\u0010ñ\u0001J \u0010ò\u0001\u001a\u00030¸\u00012\n\u0010Æ\u0001\u001a\u0005\u0018\u00010\u0085\u00012\n\u0010ó\u0001\u001a\u0005\u0018\u00010ô\u0001J\u0014\u0010õ\u0001\u001a\u00030¸\u00012\n\u0010Æ\u0001\u001a\u0005\u0018\u00010\u0085\u0001J\n\u0010ö\u0001\u001a\u00030¸\u0001H\u0002J\u0011\u0010÷\u0001\u001a\u00030¸\u00012\u0007\u0010ø\u0001\u001a\u00020\u000eJ\b\u0010ù\u0001\u001a\u00030¸\u0001J\n\u0010ú\u0001\u001a\u00030¸\u0001H\u0002J\u001c\u0010û\u0001\u001a\u00030¸\u00012\u0007\u0010ü\u0001\u001a\u00020Z2\u0007\u0010ý\u0001\u001a\u00020ZH\u0002J\b\u0010þ\u0001\u001a\u00030¸\u0001J\u0019\u0010ÿ\u0001\u001a\u00030¸\u00012\u000f\u0010\u0080\u0002\u001a\n\u0012\u0005\u0012\u00030\u0081\u00020Ó\u0001J\u0019\u0010\u0082\u0002\u001a\u00030¸\u00012\t\u0010\u0083\u0002\u001a\u0004\u0018\u00010Z¢\u0006\u0003\u0010ª\u0001R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010'\u001a\u00020(X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010.X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u00103\u001a\u000204X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u00109\u001a\u00020:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001a\u0010?\u001a\u00020:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010<\"\u0004\bA\u0010>R\u001a\u0010B\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010G\u001a\u00020:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010<\"\u0004\bI\u0010>R\u0014\u0010J\u001a\b\u0012\u0004\u0012\u00020L0KX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010M\u001a\u0004\u0018\u00010NX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u001c\u0010S\u001a\u0004\u0018\u00010TX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\u001a\u0010Y\u001a\u00020ZX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\\"\u0004\b]\u0010^R\u001a\u0010_\u001a\u00020ZX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\\"\u0004\ba\u0010^R\u001c\u0010b\u001a\u0004\u0018\u00010cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\u001a\u0010h\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010 \"\u0004\bj\u0010\"R\u001a\u0010k\u001a\u00020:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010<\"\u0004\bm\u0010>R\u001c\u0010n\u001a\u0004\u0018\u00010oX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\u001a\u0010t\u001a\u00020:X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bu\u0010<\"\u0004\bv\u0010>R\u001c\u0010w\u001a\u0004\u0018\u00010xX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R.\u0010}\u001a\u0012\u0012\u0004\u0012\u00020N0~j\b\u0012\u0004\u0012\u00020N`\u007fX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R\"\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0085\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0012\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u008b\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R\u001d\u0010\u0090\u0001\u001a\u00020ZX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0001\u0010\\"\u0005\b\u0092\u0001\u0010^R\u001d\u0010\u0093\u0001\u001a\u00020ZX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0094\u0001\u0010\\"\u0005\b\u0095\u0001\u0010^R \u0010\u0096\u0001\u001a\u00030\u0097\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0010\u0010\u009c\u0001\u001a\u00030\u009d\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000f\u0010\u009e\u0001\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R?\u0010\u009f\u0001\u001a\"\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0004\u0012\u00020\u000e0 \u0001j\u0010\u0012\u0005\u0012\u00030\u0085\u0001\u0012\u0004\u0012\u00020\u000e`¡\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R$\u0010¦\u0001\u001a\u0004\u0018\u00010ZX\u0086\u000e¢\u0006\u0015\n\u0003\u0010«\u0001\u001a\u0006\b§\u0001\u0010¨\u0001\"\u0006\b©\u0001\u0010ª\u0001R$\u0010¬\u0001\u001a\u0004\u0018\u00010ZX\u0086\u000e¢\u0006\u0015\n\u0003\u0010«\u0001\u001a\u0006\b\u00ad\u0001\u0010¨\u0001\"\u0006\b®\u0001\u0010ª\u0001R\"\u0010¯\u0001\u001a\u0005\u0018\u00010°\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R\u0012\u0010µ\u0001\u001a\u0005\u0018\u00010¶\u0001X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0085\u0002"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindowManger;", "Lcom/bytedance/android/live/liveinteract/plantform/base/IAnchorUserInfoCenter$AnchorCallback;", "Lcom/bytedance/android/live/liveinteract/api/data/sei/utils/IBaseLiveSeiHelpForHost$Callback;", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/WindowLayoutUpdaterCallback;", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/IWindowFrame;", "container", "Landroid/widget/FrameLayout;", "roomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "linkUserCenter", "Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;", "isAnchor", "", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "(Landroid/widget/FrameLayout;Lcom/bytedance/android/livesdk/chatroom/RoomContext;Lcom/bytedance/ies/sdk/widgets/DataCenter;Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;ZLandroid/arch/lifecycle/LifecycleOwner;)V", "getContainer", "()Landroid/widget/FrameLayout;", "setContainer", "(Landroid/widget/FrameLayout;)V", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "dataHolder", "Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "getDataHolder", "()Lcom/bytedance/android/live/linkpk/ILinkDataHolder;", "setDataHolder", "(Lcom/bytedance/android/live/linkpk/ILinkDataHolder;)V", "()Z", "setAnchor", "(Z)V", "getLinkUserCenter", "()Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;", "setLinkUserCenter", "(Lcom/bytedance/android/live/liveinteract/multianchor/manager/AnchorLinkUserCenter;)V", "listener", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindow$MultiAnchorMuteListener;", "getListener", "()Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindow$MultiAnchorMuteListener;", "setListener", "(Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindow$MultiAnchorMuteListener;)V", "liveEvent", "Lcom/bytedance/android/livesdk/chatroom/event/LiveEvent;", "getLiveEvent", "()Lcom/bytedance/android/livesdk/chatroom/event/LiveEvent;", "setLiveEvent", "(Lcom/bytedance/android/livesdk/chatroom/event/LiveEvent;)V", "mDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getMDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setMDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "mHalfHeight", "", "getMHalfHeight", "()D", "setMHalfHeight", "(D)V", "mHalfWidth", "getMHalfWidth", "setMHalfWidth", "mLifecycleOwner", "getMLifecycleOwner", "()Landroid/arch/lifecycle/LifecycleOwner;", "setMLifecycleOwner", "(Landroid/arch/lifecycle/LifecycleOwner;)V", "mMarginTop", "getMMarginTop", "setMMarginTop", "mObserver", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "mOwnerWindow", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindow;", "getMOwnerWindow", "()Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindow;", "setMOwnerWindow", "(Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindow;)V", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setMRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "mScreenHeight", "", "getMScreenHeight", "()I", "setMScreenHeight", "(I)V", "mScreenWidth", "getMScreenWidth", "setMScreenWidth", "mSeiAppData", "Lcom/bytedance/android/livesdkapi/model/SeiAppData;", "getMSeiAppData", "()Lcom/bytedance/android/livesdkapi/model/SeiAppData;", "setMSeiAppData", "(Lcom/bytedance/android/livesdkapi/model/SeiAppData;)V", "mSeiUpdate", "getMSeiUpdate", "setMSeiUpdate", "mThrHeight", "getMThrHeight", "setMThrHeight", "mTitleView", "Lcom/bytedance/android/live/liveinteract/multianchor/MultiAnchorTitleView;", "getMTitleView", "()Lcom/bytedance/android/live/liveinteract/multianchor/MultiAnchorTitleView;", "setMTitleView", "(Lcom/bytedance/android/live/liveinteract/multianchor/MultiAnchorTitleView;)V", "mTwoHeight", "getMTwoHeight", "setMTwoHeight", "mWaitingView", "Landroid/view/ViewGroup;", "getMWaitingView", "()Landroid/view/ViewGroup;", "setMWaitingView", "(Landroid/view/ViewGroup;)V", "mWindows", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getMWindows", "()Ljava/util/ArrayList;", "setMWindows", "(Ljava/util/ArrayList;)V", "multiSeiRaw", "", "getMultiSeiRaw", "()Ljava/lang/String;", "setMultiSeiRaw", "(Ljava/lang/String;)V", "playWidget", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/IPlayWidget;", "getRoomContext", "()Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "setRoomContext", "(Lcom/bytedance/android/livesdk/chatroom/RoomContext;)V", "screenHeight", "getScreenHeight", "setScreenHeight", "screenWidth", "getScreenWidth", "setScreenWidth", "seiHelper", "Lcom/bytedance/android/live/liveinteract/api/utils/LiveSeiHelper;", "getSeiHelper", "()Lcom/bytedance/android/live/liveinteract/api/utils/LiveSeiHelper;", "setSeiHelper", "(Lcom/bytedance/android/live/liveinteract/api/utils/LiveSeiHelper;)V", "seiUtils", "Lcom/bytedance/android/live/liveinteract/multianchor/utils/SeiUtils;", "transForTransparentStatusBar", "userFollowStatusMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getUserFollowStatusMap", "()Ljava/util/HashMap;", "setUserFollowStatusMap", "(Ljava/util/HashMap;)V", "videoHeight", "getVideoHeight", "()Ljava/lang/Integer;", "setVideoHeight", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "videoWidth", "getVideoWidth", "setVideoWidth", "windowLayout", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/IWindowLayout;", "getWindowLayout", "()Lcom/bytedance/android/live/liveinteract/multianchor/layout/IWindowLayout;", "setWindowLayout", "(Lcom/bytedance/android/live/liveinteract/multianchor/layout/IWindowLayout;)V", "windowLayoutUpdater", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/WindowLayoutUpdater;", "adjustWindowList", "", "attachPlayWidget", "clearAllWindow", "computePkBarLayouts", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/PkBarLayoutParams;", "computeTitleLayouts", "Lcom/bytedance/android/live/liveinteract/multianchor/ui/TitleLayoutParams;", "createMultiAnchorEvent", "Lcom/bytedance/android/livesdk/chatroom/event/MultiAnchorEvent;", "detachPlayWidget", "end", "switchToPK", "getExitWindow", "uid", "interactId", "getLayoutParams", "Landroid/view/ViewGroup$LayoutParams;", "region", "Lcom/bytedance/android/livesdkapi/model/SeiRegion;", "sei", "getPkBarLayoutParams", "isPortrait", "videoContentWidth", "getPkDataContext", "Lcom/bytedance/android/live/liveinteract/multianchor/pk/MultiAnchorPkDataContext;", "getTitleLayoutParams", "getWindowList", "", "getWindowSize", "initWindowLayoutUpdater", "isStatusBarShown", "isVersionSupported", "ver", "layoutProgressBar", "layoutData", "Lcom/bytedance/android/live/liveinteract/multianchor/layout/ComponentLayoutData;", "layoutTitleView", "backgroundResId", "(Lcom/bytedance/android/live/liveinteract/multianchor/layout/ComponentLayoutData;Ljava/lang/Integer;)V", "onEvent", "event", "onLayoutChanged", "layout", "onOnlineListChanged", "list", "Lcom/bytedance/android/live/liveinteract/multianchor/model/AnchorLinkUser;", "onPlayWidgetChanged", "onSei", "seiStri", "onSeiUpdated", "onStateChange", "isForeGround", "onTalkStateUpdated", "var1", "", "var2", "", "([Ljava/lang/String;[Z)V", "onUserJoin", "surfaceView", "Landroid/view/SurfaceView;", "onUserLeave", "sendMultiAnchorUpdateEvent", "setLastBattleResultVisibility", "visible", "start", "unloadMultiAnchorLinkModule", "updateBgHeight", "videoTop", "videoBottom", "updateConfig", "updateScore", "scoreList", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleScorePair;", "updateTitlePkState", "pkState", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MultiAnchorWindowManger extends b.a implements a.a, com.bytedance.android.live.liveinteract.multianchor.e.b, com.bytedance.android.live.liveinteract.multianchor.e.h {
    public static final a b = new a(null);
    private Integer A;
    private Integer B;
    private IPlayWidget C;
    private com.bytedance.android.live.liveinteract.multianchor.e.g D;
    private boolean E;
    private final com.bytedance.android.live.liveinteract.multianchor.j.f F;
    private final Observer<com.bytedance.ies.sdk.widgets.d> G;
    private FrameLayout H;
    private RoomContext I;
    private com.bytedance.ies.sdk.widgets.a J;
    private com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter K;
    private boolean L;
    public MultiAnchorWindow.b a;
    private com.bytedance.android.live.liveinteract.api.c.f c;
    private ArrayList<MultiAnchorWindow> d;
    private int e;
    private int f;
    private com.bytedance.android.live.linkpk.a g;
    private com.bytedance.android.live.liveinteract.multianchor.e.c h;
    private int i;
    private int j;
    private double k;
    private double l;
    private double m;
    private double n;
    private double o;
    private MultiAnchorWindow p;
    private ViewGroup q;
    private com.bytedance.android.live.liveinteract.multianchor.e r;
    private CompositeDisposable s;
    private Room t;
    private y u;
    private LifecycleOwner v;
    private boolean w;
    private HashMap<String, Boolean> x;
    private String y;
    private SeiAppData z;

    private final PkBarLayoutParams a(boolean z, int i, int i2) {
        return null;
    }

    public void a(com.bytedance.android.live.liveinteract.multianchor.e.a aVar, boolean z) {
        l.d(aVar, "layoutData");
    }

    public boolean e() {
        return true;
    }

    public boolean isVersionSupported(int ver) {
        return ver == 6;
    }

    /* compiled from: MultiAnchorWindowManger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "kvData", "Lcom/bytedance/ies/sdk/widgets/KVData;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.g$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b<T> implements Observer<com.bytedance.ies.sdk.widgets.d> {
        b() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.ies.sdk.widgets.d dVar) {
            Integer b;
            if (dVar != null && l.a("data_video_size_pair", dVar.a())) {
                n nVar = (n) ZeusTransformUtils.preCheckCast(MultiAnchorWindowManger.this.getJ().b("data_video_size_pair", new n(0, 0)), n.class, "com.byted.broadcast.lite");
                int intValue = ((Number) ZeusTransformUtils.preCheckCast(nVar.c(), Number.class, "com.byted.broadcast.lite")).intValue();
                int intValue2 = ((Number) ZeusTransformUtils.preCheckCast(nVar.d(), Number.class, "com.byted.broadcast.lite")).intValue();
                Integer a = MultiAnchorWindowManger.this.getA();
                if (a != null && intValue == a.intValue() && (b = MultiAnchorWindowManger.this.getB()) != null && intValue2 == b.intValue()) {
                    return;
                }
                String y = MultiAnchorWindowManger.this.getY();
                com.bytedance.android.live.liveinteract.multianchor.e.c h = MultiAnchorWindowManger.this.getH();
                if (y == null || h == null) {
                    return;
                }
                h.a((com.bytedance.android.live.liveinteract.multianchor.e.b) ZeusTransformUtils.preCheckCast(MultiAnchorWindowManger.this, com.bytedance.android.live.liveinteract.multianchor.e.b.class, "com.byted.broadcast.lite"), y);
                MultiAnchorWindowManger.this.a(Integer.valueOf(intValue));
                MultiAnchorWindowManger.this.b(Integer.valueOf(intValue2));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorWindowManger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "it", "", "apply"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.g$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c<T, R> implements Function<T, R> {
        final /* synthetic */ String a;

        c(String str) {
            this.a = str;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final JSONObject a(String str) {
            l.d(str, "it");
            return new JSONObject(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorWindowManger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "jsonObject", "Lorg/json/JSONObject;", "test"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.g$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d<T> implements Predicate<JSONObject> {
        public static final d a = new d();

        d() {
        }

        public /* synthetic */ boolean test(Object obj) {
            return a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
        }

        public final boolean a(JSONObject jSONObject) {
            l.d(jSONObject, "jsonObject");
            return TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_Android", CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_IOS", CharSequence.class, "com.byted.broadcast.lite")) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(jSONObject.optString("source"), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("TTLiveSDK_Windows", CharSequence.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorWindowManger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.g$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e<T> implements Consumer<JSONObject> {
        e() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
        }

        public final void a(JSONObject jSONObject) {
            MultiAnchorWindowManger.this.t();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiAnchorWindowManger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.g$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class f<T> implements Consumer<Throwable> {
        public static final f a = new f();

        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            com.bytedance.android.live.core.b.a.b("MultiAnchorWindowManager", th);
        }
    }

    /* compiled from: MultiAnchorWindowManger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/livesdk/chatroom/event/LiveEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.g$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class g<T> implements Consumer<y> {
        g() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((y) ZeusTransformUtils.preCheckCast(obj, y.class, "com.byted.broadcast.lite"));
        }

        public final void a(y yVar) {
            MultiAnchorWindowManger.this.a(yVar);
        }
    }

    /* renamed from: r, reason: from getter */
    public final com.bytedance.ies.sdk.widgets.a getJ() {
        return this.J;
    }

    public MultiAnchorWindowManger(FrameLayout frameLayout, RoomContext roomContext, com.bytedance.ies.sdk.widgets.a aVar, com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter bVar, boolean z, LifecycleOwner lifecycleOwner) {
        LifecycleOwner lifecycleOwner2 = (LifecycleOwner) ZeusTransformUtils.wrapperContextForParams(lifecycleOwner, LifecycleOwner.class, "com.byted.broadcast.lite");
        l.d(frameLayout, "container");
        l.d(aVar, "dataCenter");
        l.d(lifecycleOwner2, "lifecycleOwner");
        this.H = frameLayout;
        this.I = roomContext;
        this.J = aVar;
        this.K = bVar;
        this.L = z;
        this.c = new com.bytedance.android.live.liveinteract.api.c.f((a.a) ZeusTransformUtils.preCheckCast(this, a.a.class, "com.byted.broadcast.lite"));
        this.d = new ArrayList<>();
        this.e = UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        this.f = UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
        l.b(h, "LinkCrossRoomDataHolder.inst()");
        this.g = (com.bytedance.android.live.linkpk.a) ZeusTransformUtils.preCheckCast(h, com.bytedance.android.live.linkpk.a.class, "com.byted.broadcast.lite");
        int min = Math.min(UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
        this.i = min;
        int i = (min * 16) / 9;
        this.j = i;
        this.k = min * 0.49583333333333335d;
        this.l = i * 0.24557291666666667d;
        this.m = i * com.bytedance.android.live.liveinteract.multianchor.d.a;
        int i2 = this.j;
        this.n = i2 * 0.40286458333333336d;
        this.o = i2 * 0.49583333333333335d;
        this.s = new CompositeDisposable();
        this.v = lifecycleOwner2;
        this.x = new HashMap<>();
        this.F = new com.bytedance.android.live.liveinteract.multianchor.j.f();
        this.G = (Observer) ZeusTransformUtils.preCheckCast(new b(), Observer.class, "com.byted.broadcast.lite");
    }

    public final ArrayList<MultiAnchorWindow> g() {
        return this.d;
    }

    /* renamed from: h, reason: from getter */
    public final com.bytedance.android.live.liveinteract.multianchor.e.c getH() {
        return this.h;
    }

    /* renamed from: i, reason: from getter */
    public final double getM() {
        return this.m;
    }

    /* renamed from: j, reason: from getter */
    public final double getO() {
        return this.o;
    }

    /* renamed from: k, reason: from getter */
    public final com.bytedance.android.live.liveinteract.multianchor.e getR() {
        return this.r;
    }

    public final void a(MultiAnchorWindow.b bVar) {
        MultiAnchorWindow.b bVar2 = (MultiAnchorWindow.b) ZeusTransformUtils.wrapperContextForParams(bVar, MultiAnchorWindow.b.class, "com.byted.broadcast.lite");
        l.d(bVar2, "<set-?>");
        this.a = bVar2;
    }

    /* renamed from: l, reason: from getter */
    public final String getY() {
        return this.y;
    }

    public final void a(Integer num) {
        this.A = num;
    }

    /* renamed from: m, reason: from getter */
    public final Integer getA() {
        return this.A;
    }

    public final void b(Integer num) {
        this.B = num;
    }

    /* renamed from: n, reason: from getter */
    public final Integer getB() {
        return this.B;
    }

    /* compiled from: MultiAnchorWindowManger.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\b\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/liveinteract/multianchor/ui/MultiAnchorWindowManger$Companion;", "", "()V", "TAG", "", "getGuestViewHeight", "", "getGuestViewMarginLeft", "getGuestViewMarginTop", "getGuestViewWidth", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.ui.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final int a() {
            return (int) (((Math.min(UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) * 16) / 9) * com.bytedance.android.live.liveinteract.multianchor.d.a);
        }

        public final int b() {
            return (int) (Math.min(UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) * 0.49583333333333335d);
        }

        public final int c() {
            return (int) (Math.min(UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) * 0.5041666666666667d);
        }

        public final int d() {
            return (int) (((Math.min(UIUtils.getScreenWidth((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), UIUtils.getScreenHeight((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) * 16) / 9) * 0.40286458333333336d);
        }
    }

    public final void o() {
        com.bytedance.android.live.liveinteract.multianchor.e eVar;
        StreamUrlExtra streamUrlExtra;
        this.t = (Room) ZeusTransformUtils.preCheckCast(this.J.b("data_room", new Room()), Room.class, "com.byted.broadcast.lite");
        this.J.a("data_video_size_pair", this.G);
        c(true);
        Room room = this.t;
        if (room != null && (streamUrlExtra = room.getStreamUrlExtra()) != null) {
            int i = this.i;
            l.b(streamUrlExtra, "it");
            int height = (i * streamUrlExtra.getHeight()) / streamUrlExtra.getWidth();
            this.j = height;
            this.l = height * 0.24557291666666667d;
            this.m = height * com.bytedance.android.live.liveinteract.multianchor.d.a;
            int i2 = this.j;
            this.n = i2 * 0.40286458333333336d;
            this.o = i2 * 0.49583333333333335d;
        }
        com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter bVar = this.K;
        if (bVar != null) {
            bVar.a((b.InterfaceC0003b) ZeusTransformUtils.preCheckCast(this, b.InterfaceC0003b.class, "com.byted.broadcast.lite"));
        }
        this.s.add(com.bytedance.android.livesdk.ak.a.a().a(y.class).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new g(), Consumer.class, "com.byted.broadcast.lite")));
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.H.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "container.context");
        this.r = new com.bytedance.android.live.liveinteract.multianchor.e(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.topMargin = (int) this.m;
        this.H.addView((View) ZeusTransformUtils.preCheckCast(this.r, View.class, "com.byted.broadcast.lite"), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        if (!this.L && (eVar = this.r) != null) {
            ay.b((View) ZeusTransformUtils.preCheckCast(eVar, View.class, "com.byted.broadcast.lite"));
        }
        if (aq.a && aq.b && !this.L && aq.b()) {
            UIUtils.updateLayoutMargin((View) ZeusTransformUtils.preCheckCast(this.H, View.class, "com.byted.broadcast.lite"), -3, -aq.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.H.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), -3, -3);
            SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_MULTI_ANCHOR_BOTTOM_BG_MISS_PART_COMPACT;
            l.b(settingKey, "LiveConfigSettingKeys.LI…TTOM_BG_MISS_PART_COMPACT");
            Object value = settingKey.getValue();
            l.b(value, "LiveConfigSettingKeys.LI…G_MISS_PART_COMPACT.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                ViewParent parent = this.H.getParent();
                if (!ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                    parent = null;
                }
                ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite");
                if (viewGroup != null) {
                    viewGroup.setClipChildren(false);
                }
                this.E = true;
            }
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.J;
        Object b2 = aVar != null ? aVar.b("data_first_frame_sei", "") : null;
        if (ZeusTransformUtils.instanceOf(b2, String.class)) {
            SettingKey<Boolean> settingKey2 = LiveConfigSettingKeys.LIVE_PK_LOAD_OPT_ENABLE;
            l.b(settingKey2, "LiveConfigSettingKeys.LIVE_PK_LOAD_OPT_ENABLE");
            Object value2 = settingKey2.getValue();
            l.b(value2, "LiveConfigSettingKeys.LI…_PK_LOAD_OPT_ENABLE.value");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(b2, String.class, "com.byted.broadcast.lite"), CharSequence.class, "com.byted.broadcast.lite"))) {
                return;
            }
            b((String) ZeusTransformUtils.preCheckCast(b2, String.class, "com.byted.broadcast.lite"));
        }
    }

    private final void c(boolean z) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.H.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "container.context");
        boolean z2 = this.L;
        LiveMode liveMode = (LiveMode) ZeusTransformUtils.preCheckCast(this.J.e("data_live_mode"), LiveMode.class, "com.byted.broadcast.lite");
        if (liveMode == null) {
            liveMode = LiveMode.UNDEFINED;
        }
        com.bytedance.android.live.liveinteract.multianchor.e.g gVar = new com.bytedance.android.live.liveinteract.multianchor.e.g(context, z2, liveMode, this.J);
        this.D = gVar;
        if (gVar != null) {
            gVar.a(z);
        }
        com.bytedance.android.live.liveinteract.multianchor.e.g gVar2 = this.D;
        if (gVar2 != null) {
            gVar2.a((com.bytedance.android.live.liveinteract.multianchor.e.h) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.live.liveinteract.multianchor.e.h.class, "com.byted.broadcast.lite"));
        }
        com.bytedance.android.live.liveinteract.multianchor.e.g gVar3 = this.D;
        this.h = gVar3 != null ? gVar3.b() : null;
    }

    public final void a(IPlayWidget iPlayWidget) {
        IPlayWidget iPlayWidget2 = (IPlayWidget) ZeusTransformUtils.wrapperContextForParams(iPlayWidget, IPlayWidget.class, "com.byted.broadcast.lite");
        l.d(iPlayWidget2, "playWidget");
        this.C = iPlayWidget2;
        s();
    }

    public final void p() {
        this.C = (IPlayWidget) ZeusTransformUtils.preCheckCast((Object) null, IPlayWidget.class, "com.byted.broadcast.lite");
        s();
    }

    private final void s() {
        String str;
        com.bytedance.android.live.liveinteract.multianchor.e.c cVar = this.h;
        if (this.L || cVar == null || (str = this.y) == null) {
            return;
        }
        cVar.a((com.bytedance.android.live.liveinteract.multianchor.e.b) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.live.liveinteract.multianchor.e.b.class, "com.byted.broadcast.lite"), str);
    }

    public final void q() {
        com.bytedance.android.live.liveinteract.multianchor.e.g gVar = this.D;
        if (gVar != null) {
            gVar.a();
        }
    }

    public final void a(y yVar) {
        MultiAnchorWindow multiAnchorWindow;
        MultiAnchorWindow multiAnchorWindow2;
        if (yVar != null) {
            this.u = yVar;
            if (yVar.b() == 30) {
                if (!Lists.isEmpty((List) ZeusTransformUtils.preCheckCast(this.d, List.class, "com.byted.broadcast.lite")) && (multiAnchorWindow2 = (MultiAnchorWindow) ZeusTransformUtils.preCheckCast(this.d.get(0), MultiAnchorWindow.class, "com.byted.broadcast.lite")) != null) {
                    multiAnchorWindow2.a(false, this.d.size());
                }
                HashMap hashMap = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("interact_function", "anchor_connect");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("anchor_status", "background");
                com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_suspend_reminder_show", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
                return;
            }
            if (yVar.b() == 31) {
                if (!Lists.isEmpty((List) ZeusTransformUtils.preCheckCast(this.d, List.class, "com.byted.broadcast.lite")) && (multiAnchorWindow = (MultiAnchorWindow) ZeusTransformUtils.preCheckCast(this.d.get(0), MultiAnchorWindow.class, "com.byted.broadcast.lite")) != null) {
                    multiAnchorWindow.a(true, this.d.size());
                }
                HashMap hashMap2 = new HashMap();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("interact_function", "anchor_connect");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("anchor_status", "suspend");
                com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_suspend_reminder_show", (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"), new Object[]{s.class, Room.class});
            }
        }
    }

    public final void d(List<? extends BattleScorePair> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "scoreList");
        if (Lists.isEmpty(list2)) {
            Iterator<MultiAnchorWindow> it = this.d.iterator();
            while (it.hasNext()) {
                ((MultiAnchorWindow) ZeusTransformUtils.preCheckCast(it.next(), MultiAnchorWindow.class, "com.byted.broadcast.lite")).a(String.valueOf(0), 0);
            }
            return;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            BattleScorePair battleScorePair = (BattleScorePair) ZeusTransformUtils.preCheckCast(it2.next(), BattleScorePair.class, "com.byted.broadcast.lite");
            Iterator<MultiAnchorWindow> it3 = this.d.iterator();
            while (it3.hasNext()) {
                MultiAnchorWindow multiAnchorWindow = (MultiAnchorWindow) ZeusTransformUtils.preCheckCast(it3.next(), MultiAnchorWindow.class, "com.byted.broadcast.lite");
                if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(battleScorePair.userId, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(multiAnchorWindow.getUid(), CharSequence.class, "com.byted.broadcast.lite"))) {
                    String str = battleScorePair.scoreText;
                    if (str == null) {
                        str = String.valueOf(0);
                    }
                    multiAnchorWindow.a(str, battleScorePair.battleRank);
                }
            }
        }
    }

    public final void a(boolean z) {
        CompositeDisposable compositeDisposable = this.s;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        com.bytedance.ies.sdk.widgets.a aVar = this.J;
        if (aVar != null) {
            aVar.a("data_first_frame_sei", "");
        }
        com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter bVar = this.K;
        if (bVar != null) {
            bVar.b((b.InterfaceC0003b) ZeusTransformUtils.preCheckCast(this, b.InterfaceC0003b.class, "com.byted.broadcast.lite"));
        }
        this.d.clear();
        this.H.removeAllViews();
        com.bytedance.android.live.linkpk.c.h().ad.clear();
        if (z) {
            return;
        }
        af afVar = new af();
        afVar.c = 2;
        afVar.h = Boolean.valueOf((com.bytedance.android.live.linkpk.c.h().O != 1 || com.bytedance.android.live.linkpk.c.h().Z || com.bytedance.android.live.linkpk.c.h().aX) ? false : true);
        this.J.a("cmd_multi_state_change", afVar);
    }

    public final void a(String str, SurfaceView surfaceView) {
        List f2;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.H.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "container.context");
        com.bytedance.ies.sdk.widgets.a aVar = this.J;
        com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter bVar = this.K;
        MultiAnchorWindow multiAnchorWindow = new MultiAnchorWindow(context, aVar, str, bVar != null ? bVar.a(str) : null);
        com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter bVar2 = this.K;
        com.bytedance.android.live.liveinteract.multianchor.g.e a2 = bVar2 != null ? bVar2.a(str) : null;
        com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter bVar3 = this.K;
        multiAnchorWindow.a(a2, (bVar3 == null || (f2 = bVar3.f()) == null) ? 0 : f2.size(), this.x);
        if (surfaceView == null) {
            this.p = multiAnchorWindow;
        }
        MultiAnchorWindow a3 = a((String) null, str);
        if (a3 != null) {
            this.d.remove(a3);
        }
        multiAnchorWindow.a(surfaceView);
        MultiAnchorWindow.b bVar4 = this.a;
        if (bVar4 == null) {
            l.c("listener");
        }
        multiAnchorWindow.setListener(bVar4);
        this.d.add(multiAnchorWindow);
        x();
        if (com.bytedance.android.live.linkpk.c.h().ad.contains(str)) {
            com.bytedance.android.live.linkpk.c.h().ad.remove(str);
        }
    }

    public final void a(String str) {
        MultiAnchorWindow a2 = a((String) null, str);
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(this.d, Collection.class, "com.byted.broadcast.lite");
        Objects.requireNonNull(collection, "null cannot be cast to non-null type kotlin.collections.MutableCollection<T>");
        aa.a(collection).remove(a2);
        x();
        if (com.bytedance.android.live.linkpk.c.h().ad.contains(str)) {
            com.bytedance.android.live.linkpk.c.h().ad.remove(str);
        }
    }

    public final void b(String str) {
        Integer a2 = this.F.a(str);
        if (a2 != null && a2.intValue() == 6) {
            this.y = str;
        }
        this.c.a(str);
        if (this.w) {
            SettingKey<Boolean> settingKey = LiveConfigSettingKeys.LIVE_MULTI_ANCHOR_SEI_UPDATE;
            l.b(settingKey, "LiveConfigSettingKeys.LIVE_MULTI_ANCHOR_SEI_UPDATE");
            Object value = settingKey.getValue();
            l.b(value, "LiveConfigSettingKeys.LI…I_ANCHOR_SEI_UPDATE.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                ((x) ZeusTransformUtils.preCheckCast(Single.just(str).map((Function) ZeusTransformUtils.preCheckCast(new c(str), Function.class, "com.byted.broadcast.lite")).filter((Predicate) ZeusTransformUtils.preCheckCast(d.a, Predicate.class, "com.byted.broadcast.lite")).as((MaybeConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a(this.v), MaybeConverter.class, "com.byted.broadcast.lite")), x.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new e(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(f.a, Consumer.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t() {
        com.bytedance.android.live.liveinteract.plantform.base.g s = g.CC.s();
        if (s != null) {
            s.c(64);
        }
        com.bytedance.android.live.core.b.a.a("ttlive_anchor", "MultiAnchorWindowManger.unloadModule", (Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(), Throwable.class, "com.byted.broadcast.lite"));
    }

    public void onSeiUpdated(SeiAppData sei) {
        List<? extends BattleScorePair> list;
        com.bytedance.ies.sdk.widgets.e<List<BattleScorePair>> d2;
        com.bytedance.ies.sdk.widgets.e<Integer> b2;
        com.bytedance.ies.sdk.widgets.e<Integer> b3;
        String str;
        Integer valueOf;
        com.bytedance.ies.sdk.widgets.e<Map<String, Integer>> e2;
        Map map;
        User user;
        List f2;
        if (this.L) {
            return;
        }
        this.w = true;
        this.z = sei;
        w();
        this.d.clear();
        com.bytedance.android.live.linkpk.c.h().ba = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        if (sei != null) {
            Integer num = null;
            if (sei.getGrids() != null) {
                List grids = sei.getGrids();
                l.b(grids, "sei.grids");
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(grids, Iterable.class, "com.byted.broadcast.lite")).iterator();
                int i = 0;
                while (it.hasNext()) {
                    SeiRegion seiRegion = (SeiRegion) ZeusTransformUtils.preCheckCast(it.next(), SeiRegion.class, "com.byted.broadcast.lite");
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.H.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    l.b(context, "container.context");
                    com.bytedance.ies.sdk.widgets.a aVar = this.J;
                    l.b(seiRegion, "region");
                    String interactId = seiRegion.getInteractId();
                    com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter bVar = this.K;
                    MultiAnchorWindow multiAnchorWindow = new MultiAnchorWindow(context, aVar, interactId, bVar != null ? bVar.a(seiRegion.getInteractId()) : null);
                    com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter bVar2 = this.K;
                    com.bytedance.android.live.liveinteract.multianchor.g.e a2 = bVar2 != null ? bVar2.a(seiRegion.getInteractId()) : null;
                    com.bytedance.android.live.liveinteract.multianchor.manager.AnchorLinkUserCenter bVar3 = this.K;
                    multiAnchorWindow.a(a2, (bVar3 == null || (f2 = bVar3.f()) == null) ? 0 : f2.size(), this.x);
                    multiAnchorWindow.a(seiRegion.isMuteAudio());
                    com.bytedance.android.live.liveinteract.multianchor.g.e d3 = multiAnchorWindow.getD();
                    String id = (d3 == null || (user = d3.a) == null) ? null : user.getId();
                    if (!l.a(id, this.t != null ? r9.getOwnerUserId() : null)) {
                        multiAnchorWindow.a(seiRegion.getStatus() == 0, sei.getGrids().size());
                    }
                    if (this.h == null) {
                        this.H.addView((View) ZeusTransformUtils.preCheckCast(multiAnchorWindow, View.class, "com.byted.broadcast.lite"), 0, a(seiRegion, sei));
                    } else {
                        this.H.addView((View) ZeusTransformUtils.preCheckCast(multiAnchorWindow, View.class, "com.byted.broadcast.lite"), 0);
                    }
                    this.d.add(multiAnchorWindow);
                    MultiAnchorPkDataContext y = y();
                    if (y != null) {
                        com.bytedance.ies.sdk.widgets.e<Integer> b4 = y.b();
                        if (b4 == null || (valueOf = (Integer) ZeusTransformUtils.preCheckCast(b4.getValue(), Integer.class, "com.byted.broadcast.lite")) == null) {
                            valueOf = Integer.valueOf(j.a());
                        }
                        multiAnchorWindow.a(valueOf.intValue(), (y == null || (e2 = y.e()) == null || (map = (Map) ZeusTransformUtils.preCheckCast(e2.getValue(), Map.class, "com.byted.broadcast.lite")) == null) ? null : (Integer) ZeusTransformUtils.preCheckCast(map.get(multiAnchorWindow.getUid()), Integer.class, "com.byted.broadcast.lite"));
                    }
                    multiAnchorWindow.setMSeiRegion(seiRegion);
                    multiAnchorWindow.setMPosition(Integer.valueOf(i));
                    i++;
                }
            }
            com.bytedance.android.live.liveinteract.multianchor.e.c cVar = this.h;
            if (cVar != null && (str = this.y) != null) {
                cVar.a((com.bytedance.android.live.liveinteract.multianchor.e.b) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.live.liveinteract.multianchor.e.b.class, "com.byted.broadcast.lite"), str);
            }
            if (this.d.size() >= 2) {
                MultiAnchorPkDataContext y2 = y();
                if (((y2 == null || (b3 = y2.b()) == null) ? null : (Integer) ZeusTransformUtils.preCheckCast(b3.getValue(), Integer.class, "com.byted.broadcast.lite")) == null) {
                    com.bytedance.android.live.liveinteract.multianchor.e eVar = this.r;
                    if (eVar != null) {
                        ay.b((View) ZeusTransformUtils.preCheckCast(eVar, View.class, "com.byted.broadcast.lite"));
                    }
                } else {
                    MultiAnchorPkDataContext y3 = y();
                    if (y3 != null && (b2 = y3.b()) != null) {
                        num = (Integer) ZeusTransformUtils.preCheckCast(b2.getValue(), Integer.class, "com.byted.broadcast.lite");
                    }
                    c(num);
                }
            } else {
                com.bytedance.android.live.liveinteract.multianchor.e eVar2 = this.r;
                if (eVar2 != null) {
                    ay.b((View) ZeusTransformUtils.preCheckCast(eVar2, View.class, "com.byted.broadcast.lite"));
                }
            }
            Iterator<MultiAnchorWindow> it2 = this.d.iterator();
            while (it2.hasNext()) {
                com.bytedance.android.live.linkpk.c.h().ba.add(((MultiAnchorWindow) ZeusTransformUtils.preCheckCast(it2.next(), MultiAnchorWindow.class, "com.byted.broadcast.lite")).getE());
            }
            u();
            a(this.u);
            MultiAnchorPkDataContext y4 = y();
            if (y4 == null || (d2 = y4.d()) == null || (list = (List) ZeusTransformUtils.preCheckCast(d2.getValue(), List.class, "com.byted.broadcast.lite")) == null) {
                list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
            }
            d(list);
        }
    }

    private final void u() {
        af a2;
        com.bytedance.android.live.liveinteract.multianchor.e.c cVar = this.h;
        if (cVar == null) {
            a2 = v();
        } else {
            a2 = cVar.a((com.bytedance.android.live.liveinteract.multianchor.e.b) ZeusTransformUtils.preCheckCast(this, com.bytedance.android.live.liveinteract.multianchor.e.b.class, "com.byted.broadcast.lite"));
        }
        if (a2 != null) {
            this.J.a("cmd_multi_state_change", a2);
            if (this.L) {
                return;
            }
            a(a2.e, a2.d);
        }
    }

    private final af v() {
        af afVar = new af();
        afVar.c = 1;
        afVar.e = (int) this.m;
        IPlayWidget iPlayWidget = this.C;
        if (!this.L && this.d.size() == 0 && iPlayWidget != null) {
            afVar.d = afVar.e + iPlayWidget.a((int) this.n, (int) this.o);
        } else if (this.d.size() < 3) {
            afVar.d = (int) (this.m + this.n);
        } else {
            afVar.d = (int) (this.m + this.o);
        }
        return afVar;
    }

    private final void a(int i, int i2) {
        ViewGroup.LayoutParams layoutParams;
        int a2;
        if (this.h != null) {
            HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(this.H.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_multi_anchor_top_bg, "id", "ttlive_multi_anchor_top_bg")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView != null) {
                this.H.removeView((View) ZeusTransformUtils.preCheckCast(hSImageView, View.class, "com.byted.broadcast.lite"));
            }
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(this.H.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_multi_anchor_bottom_bg, "id", "ttlive_multi_anchor_bottom_bg")), HSImageView.class, "com.byted.broadcast.lite");
            if (hSImageView2 != null) {
                this.H.removeView((View) ZeusTransformUtils.preCheckCast(hSImageView2, View.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        HSImageView hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(this.H.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_multi_anchor_top_bg, "id", "ttlive_multi_anchor_top_bg")), HSImageView.class, "com.byted.broadcast.lite");
        if (hSImageView3 == null) {
            HSImageView hSImageView4 = new HSImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.H.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            hSImageView4.setId(ZeusTransformUtils.mapRes(R.id.ttlive_multi_anchor_top_bg, "id", "ttlive_multi_anchor_top_bg"));
            com.facebook.drawee.e.a aVar = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(hSImageView4.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
            l.b(aVar, "topIv.hierarchy");
            aVar.a(q.b.a);
            this.H.addView((View) ZeusTransformUtils.preCheckCast(hSImageView4, View.class, "com.byted.broadcast.lite"), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(new FrameLayout.LayoutParams(-1, i), ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            SettingKey<String> settingKey = LiveSettingKeys.LIVE_PK_TOP_BG_URL;
            l.b(settingKey, "LiveSettingKeys.LIVE_PK_TOP_BG_URL");
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView4, (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite"));
        } else {
            hSImageView3.getLayoutParams().height = i;
        }
        HSImageView hSImageView5 = (HSImageView) ZeusTransformUtils.preCheckCast(this.H.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_multi_anchor_bottom_bg, "id", "ttlive_multi_anchor_bottom_bg")), HSImageView.class, "com.byted.broadcast.lite");
        int a3 = an.a() - i2;
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.H.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity != null && (a2 = an.a(activity)) > an.a()) {
            a3 = a2 - i2;
        }
        if (hSImageView5 == null) {
            hSImageView5 = new HSImageView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.H.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            hSImageView5.setId(ZeusTransformUtils.mapRes(R.id.ttlive_multi_anchor_bottom_bg, "id", "ttlive_multi_anchor_bottom_bg"));
            com.facebook.drawee.e.a aVar2 = (com.facebook.drawee.e.a) ZeusTransformUtils.preCheckCast(hSImageView5.getHierarchy(), com.facebook.drawee.e.a.class, "com.byted.broadcast.lite");
            l.b(aVar2, "bottomIv.hierarchy");
            aVar2.a(q.b.a);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, a3);
            layoutParams2.topMargin = i2;
            this.H.addView((View) ZeusTransformUtils.preCheckCast(hSImageView5, View.class, "com.byted.broadcast.lite"), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            SettingKey<String> settingKey2 = LiveSettingKeys.LIVE_PK_BOTTOM_BG_URL;
            l.b(settingKey2, "LiveSettingKeys.LIVE_PK_BOTTOM_BG_URL");
            com.bytedance.android.livesdk.chatroom.utils.l.a(hSImageView5, (String) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), String.class, "com.byted.broadcast.lite"));
        } else {
            hSImageView5.getLayoutParams().height = a3;
            ViewGroup.LayoutParams layoutParams3 = hSImageView5.getLayoutParams();
            if (layoutParams3 == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            ((FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite")).topMargin = i2;
        }
        if (!this.E || (layoutParams = hSImageView5.getLayoutParams()) == null) {
            return;
        }
        layoutParams.height += aq.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.H.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
    }

    public final void c(Integer num) {
        if (this.L || this.w) {
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.r, View.class, "com.byted.broadcast.lite"), 0);
            com.bytedance.android.live.liveinteract.multianchor.e eVar = this.r;
            if (eVar != null) {
                eVar.b(num != null ? num.intValue() : j.a());
            }
        }
    }

    public final void a(String str, boolean z) {
        Iterator<MultiAnchorWindow> it = this.d.iterator();
        while (it.hasNext()) {
            MultiAnchorWindow multiAnchorWindow = (MultiAnchorWindow) ZeusTransformUtils.preCheckCast(it.next(), MultiAnchorWindow.class, "com.byted.broadcast.lite");
            if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(multiAnchorWindow != null ? multiAnchorWindow.getE() : null, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
                multiAnchorWindow.a(z, this.d.size());
            }
        }
    }

    private final ViewGroup.LayoutParams a(SeiRegion seiRegion, SeiAppData seiAppData) {
        float f2 = this.i * 0.5f;
        if (seiAppData.getGrids().size() == 4) {
            seiRegion.setHeight(0.24557291666666667d);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) f2, (int) (seiRegion.getHeight() * this.j));
        layoutParams.leftMargin = (int) (this.i * seiRegion.getX());
        layoutParams.topMargin = (int) (seiRegion.getY() * this.j);
        return (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite");
    }

    private final MultiAnchorWindow a(String str, String str2) {
        Iterator<MultiAnchorWindow> it = this.d.iterator();
        while (it.hasNext()) {
            MultiAnchorWindow multiAnchorWindow = (MultiAnchorWindow) ZeusTransformUtils.preCheckCast(it.next(), MultiAnchorWindow.class, "com.byted.broadcast.lite");
            if ((!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) && l.a(multiAnchorWindow.getUid(), str)) || TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(multiAnchorWindow.getE(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"))) {
                return multiAnchorWindow;
            }
        }
        return null;
    }

    private final void w() {
        Iterator<MultiAnchorWindow> it = this.d.iterator();
        while (it.hasNext()) {
            this.H.removeView((View) ZeusTransformUtils.preCheckCast((MultiAnchorWindow) ZeusTransformUtils.preCheckCast(it.next(), MultiAnchorWindow.class, "com.byted.broadcast.lite"), View.class, "com.byted.broadcast.lite"));
        }
    }

    private final void x() {
        this.H.removeAllViews();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.topMargin = (int) this.m;
        this.H.addView((View) ZeusTransformUtils.preCheckCast(this.r, View.class, "com.byted.broadcast.lite"), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        com.bytedance.android.live.linkpk.c.h().ba = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Iterator<MultiAnchorWindow> it = this.d.iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.linkpk.c.h().ba.add(((MultiAnchorWindow) ZeusTransformUtils.preCheckCast(it.next(), MultiAnchorWindow.class, "com.byted.broadcast.lite")).getE());
        }
        if (this.d.size() == 1 && this.q == null) {
            View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.H.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_view_pk_waiting, "layout", "ttlive_view_pk_waiting"), (ViewGroup) ZeusTransformUtils.preCheckCast(this.H, ViewGroup.class, "com.byted.broadcast.lite"), false, "com.byted.broadcast.lite");
            if (inflate == null) {
                throw new u("null cannot be cast to non-null type android.view.ViewGroup");
            }
            ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(inflate, ViewGroup.class, "com.byted.broadcast.lite");
            this.q = viewGroup;
            m.a((SimpleDraweeView) ZeusTransformUtils.preCheckCast(viewGroup != null ? (HSImageView) ZeusTransformUtils.preCheckCast(((View) ZeusTransformUtils.preCheckCast(viewGroup, View.class, "com.byted.broadcast.lite")).findViewById(ZeusTransformUtils.mapRes(R.id.anim, "id", "anim")), HSImageView.class, "com.byted.broadcast.lite") : null, SimpleDraweeView.class, "com.byted.broadcast.lite"), "http://lf1-dycdn-tos.pstatp.com/obj/live-android/dy_pk_rematch_loading.webp");
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) this.k, (int) this.n);
            layoutParams2.topMargin = (int) this.m;
            layoutParams2.leftMargin = (int) (this.i - this.k);
            this.H.addView((View) ZeusTransformUtils.preCheckCast(this.q, View.class, "com.byted.broadcast.lite"), 0, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
        if (this.d.size() == 1) {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) this.k, (int) this.n);
            layoutParams3.topMargin = (int) this.m;
            this.H.addView((View) ZeusTransformUtils.preCheckCast(this.d.get(0), View.class, "com.byted.broadcast.lite"), 0, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        } else if (this.d.size() == 2) {
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams((int) this.k, (int) this.n);
            layoutParams4.topMargin = (int) this.m;
            this.H.addView((View) ZeusTransformUtils.preCheckCast(this.d.get(0), View.class, "com.byted.broadcast.lite"), 0, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams4, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams((int) this.k, (int) this.n);
            layoutParams5.topMargin = (int) this.m;
            layoutParams5.leftMargin = (int) (this.i - this.k);
            this.H.addView((View) ZeusTransformUtils.preCheckCast(this.d.get(1), View.class, "com.byted.broadcast.lite"), 0, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams5, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        } else if (this.d.size() == 3) {
            FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams((int) this.k, (int) this.o);
            layoutParams6.topMargin = (int) this.m;
            this.H.addView((View) ZeusTransformUtils.preCheckCast(this.d.get(0), View.class, "com.byted.broadcast.lite"), 0, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams6, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams((int) this.k, (int) this.l);
            layoutParams7.topMargin = (int) this.m;
            layoutParams7.leftMargin = (int) (this.i - this.k);
            this.H.addView((View) ZeusTransformUtils.preCheckCast(this.d.get(1), View.class, "com.byted.broadcast.lite"), 0, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams7, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams((int) this.k, (int) this.l);
            layoutParams8.topMargin = (int) ((this.m + this.o) - this.l);
            layoutParams8.leftMargin = (int) (this.i - this.k);
            this.H.addView((View) ZeusTransformUtils.preCheckCast(this.d.get(2), View.class, "com.byted.broadcast.lite"), 0, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams8, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        } else if (this.d.size() >= 4) {
            FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams((int) this.k, (int) this.l);
            layoutParams9.topMargin = (int) this.m;
            this.H.addView((View) ZeusTransformUtils.preCheckCast(this.d.get(0), View.class, "com.byted.broadcast.lite"), 0, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams9, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            FrameLayout.LayoutParams layoutParams10 = new FrameLayout.LayoutParams((int) this.k, (int) this.l);
            layoutParams10.topMargin = (int) this.m;
            layoutParams10.leftMargin = (int) (this.i - this.k);
            this.H.addView((View) ZeusTransformUtils.preCheckCast(this.d.get(1), View.class, "com.byted.broadcast.lite"), 0, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams10, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            FrameLayout.LayoutParams layoutParams11 = new FrameLayout.LayoutParams((int) this.k, (int) this.l);
            layoutParams11.topMargin = (int) ((this.m + this.o) - this.l);
            layoutParams11.leftMargin = (int) (this.i - this.k);
            this.H.addView((View) ZeusTransformUtils.preCheckCast(this.d.get(2), View.class, "com.byted.broadcast.lite"), 0, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams11, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            FrameLayout.LayoutParams layoutParams12 = new FrameLayout.LayoutParams((int) this.k, (int) this.l);
            layoutParams12.topMargin = (int) ((this.m + this.o) - this.l);
            layoutParams12.leftMargin = 0;
            this.H.addView((View) ZeusTransformUtils.preCheckCast(this.d.get(3), View.class, "com.byted.broadcast.lite"), 0, (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams12, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        }
        Iterator<MultiAnchorWindow> it2 = this.d.iterator();
        while (it2.hasNext()) {
            MultiAnchorWindow multiAnchorWindow = (MultiAnchorWindow) ZeusTransformUtils.preCheckCast(it2.next(), MultiAnchorWindow.class, "com.byted.broadcast.lite");
            if (l.a(multiAnchorWindow, this.p) && this.d.size() == 3) {
                multiAnchorWindow.setCoverVisible(0);
            } else {
                multiAnchorWindow.setCoverVisible(4);
            }
            multiAnchorWindow.b(this.d.size());
            multiAnchorWindow.a(this.d.size());
        }
        if (this.d.size() > 0) {
            MultiAnchorWindow multiAnchorWindow2 = this.d.get(0);
            l.b(multiAnchorWindow2, "mWindows[0]");
            ViewGroup.LayoutParams layoutParams13 = ((MultiAnchorWindow) ZeusTransformUtils.preCheckCast(multiAnchorWindow2, MultiAnchorWindow.class, "com.byted.broadcast.lite")).getLayoutParams();
            if (layoutParams13 == null) {
                throw new u("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            }
            FrameLayout.LayoutParams layoutParams14 = (FrameLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams13, FrameLayout.LayoutParams.class, "com.byted.broadcast.lite");
            FrameLayout.LayoutParams layoutParams15 = new FrameLayout.LayoutParams(layoutParams14.width, layoutParams14.height);
            layoutParams15.topMargin = layoutParams14.topMargin;
            layoutParams15.leftMargin = layoutParams14.leftMargin;
            af afVar = new af();
            afVar.c = 1;
            afVar.g = layoutParams15;
            if (this.d.size() < 4) {
                afVar.d = layoutParams14.topMargin + layoutParams14.height;
            } else {
                afVar.d = layoutParams14.topMargin + (layoutParams14.height * 2);
            }
            this.J.a("cmd_multi_state_change", afVar);
        }
    }

    private final MultiAnchorPkDataContext y() {
        com.bytedance.live.datacontext.DataContext a2 = com.bytedance.live.datacontext.DataContexts.a(MultiAnchorPkDataContext.b.a());
        if (!ZeusTransformUtils.instanceOf(a2, MultiAnchorPkDataContext.class)) {
            a2 = null;
        }
        return (MultiAnchorPkDataContext) ZeusTransformUtils.preCheckCast((com.bytedance.live.datacontext.DataContext) ZeusTransformUtils.preCheckCast((MultiAnchorPkDataContext) ZeusTransformUtils.preCheckCast(a2, MultiAnchorPkDataContext.class, "com.byted.broadcast.lite"), com.bytedance.live.datacontext.DataContext.class, "com.byted.broadcast.lite"), MultiAnchorPkDataContext.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.a.b.a, com.bytedance.android.live.liveinteract.plantform.base.b.InterfaceC0003b
    public void a(List<? extends com.bytedance.android.live.liveinteract.multianchor.g.e> list) {
        List<? extends BattleScorePair> list2;
        Integer valueOf;
        com.bytedance.ies.sdk.widgets.e<Map<String, Integer>> e2;
        Map map;
        com.bytedance.ies.sdk.widgets.e<Integer> b2;
        com.bytedance.ies.sdk.widgets.e<List<BattleScorePair>> d2;
        List<com.bytedance.android.live.liveinteract.multianchor.g.e> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        super.a(list3);
        if (list3 != null) {
            int size = ((Collection) ZeusTransformUtils.preCheckCast(list3, Collection.class, "com.byted.broadcast.lite")).size();
            for (int i = 0; i < size; i++) {
                Iterator<MultiAnchorWindow> it = this.d.iterator();
                while (true) {
                    if (it.hasNext()) {
                        MultiAnchorWindow multiAnchorWindow = (MultiAnchorWindow) ZeusTransformUtils.preCheckCast(it.next(), MultiAnchorWindow.class, "com.byted.broadcast.lite");
                        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(list3.get(i), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite")).b(), CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast(multiAnchorWindow.getE(), CharSequence.class, "com.byted.broadcast.lite"))) {
                            multiAnchorWindow.a((com.bytedance.android.live.liveinteract.multianchor.g.e) ZeusTransformUtils.preCheckCast(list3.get(i), com.bytedance.android.live.liveinteract.multianchor.g.e.class, "com.byted.broadcast.lite"), this.d.size(), this.x);
                            MultiAnchorPkDataContext y = y();
                            if (y == null || (d2 = y.d()) == null || (list2 = (List) ZeusTransformUtils.preCheckCast(d2.getValue(), List.class, "com.byted.broadcast.lite")) == null) {
                                list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                            }
                            d(list2);
                            MultiAnchorPkDataContext y2 = y();
                            if (y2 == null || (b2 = y2.b()) == null || (valueOf = (Integer) ZeusTransformUtils.preCheckCast(b2.getValue(), Integer.class, "com.byted.broadcast.lite")) == null) {
                                valueOf = Integer.valueOf(j.a());
                            }
                            int intValue = valueOf.intValue();
                            MultiAnchorPkDataContext y3 = y();
                            multiAnchorWindow.a(intValue, (y3 == null || (e2 = y3.e()) == null || (map = (Map) ZeusTransformUtils.preCheckCast(e2.getValue(), Map.class, "com.byted.broadcast.lite")) == null) ? null : (Integer) ZeusTransformUtils.preCheckCast(map.get(multiAnchorWindow.getUid()), Integer.class, "com.byted.broadcast.lite"));
                        }
                    }
                }
            }
        }
    }

    public final void b(boolean z) {
        w<Room> a2;
        Room room;
        User a3;
        Iterator<MultiAnchorWindow> it = this.d.iterator();
        while (it.hasNext()) {
            MultiAnchorWindow multiAnchorWindow = (MultiAnchorWindow) ZeusTransformUtils.preCheckCast(it.next(), MultiAnchorWindow.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.liveinteract.multianchor.g.e d2 = multiAnchorWindow.getD();
            String str = null;
            String id = (d2 == null || (a3 = d2.a()) == null) ? null : a3.getId();
            RoomContext roomContext = this.I;
            if (roomContext != null && (a2 = roomContext.a()) != null && (room = (Room) ZeusTransformUtils.preCheckCast(a2.a(), Room.class, "com.byted.broadcast.lite")) != null) {
                str = room.getOwnerUserId();
            }
            if (l.a(id, str)) {
                multiAnchorWindow.setLastBattleVisible(z);
                return;
            }
        }
    }

    public int a() {
        return this.d.size();
    }

    public PkBarLayoutParams b() {
        return a(true, this.i, an.b());
    }

    public TitleLayoutParams c() {
        IPlayWidget iPlayWidget = this.C;
        if (iPlayWidget != null) {
            return iPlayWidget.a(true);
        }
        return new TitleLayoutParams(false, 0, null);
    }

    public List<MultiAnchorWindow> d() {
        return (List) ZeusTransformUtils.preCheckCast(this.d, List.class, "com.byted.broadcast.lite");
    }

    public void a(com.bytedance.android.live.liveinteract.multianchor.e.a aVar, Integer num) {
        l.d(aVar, "layoutData");
        com.bytedance.android.live.liveinteract.multianchor.e eVar = this.r;
        if (eVar != null) {
            if (eVar.getParent() == null) {
                this.H.addView((View) ZeusTransformUtils.preCheckCast(eVar, View.class, "com.byted.broadcast.lite"));
            }
            com.bytedance.android.live.liveinteract.multianchor.e.d.a((View) ZeusTransformUtils.preCheckCast(eVar, View.class, "com.byted.broadcast.lite"), aVar);
            if (num == null) {
                eVar.a();
            } else {
                eVar.a(num.intValue());
            }
        }
    }

    public boolean f() {
        Activity activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.H.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite");
        if (activity == null) {
            return false;
        }
        l.b(activity, "ContextUtil.contextToAct….context) ?: return false");
        Window window = ZeusTransformUtils.getWindow(activity, "com.byted.broadcast.lite");
        l.b(window, "activity.window");
        return (window.getAttributes().flags & 1024) == 0;
    }

    public void a(com.bytedance.android.live.liveinteract.multianchor.e.c cVar) {
        com.bytedance.android.live.liveinteract.multianchor.e.c cVar2 = (com.bytedance.android.live.liveinteract.multianchor.e.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.bytedance.android.live.liveinteract.multianchor.e.c.class, "com.byted.broadcast.lite");
        boolean z = !l.a(this.h, cVar2);
        this.h = cVar2;
        if (this.L || !z) {
            return;
        }
        onSeiUpdated(this.z);
    }
}

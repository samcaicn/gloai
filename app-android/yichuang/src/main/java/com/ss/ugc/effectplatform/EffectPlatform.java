package com.ss.ugc.effectplatform;

import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.ugc.effectplatform.cache.EffectCacheManager;
import com.ss.ugc.effectplatform.cache.EffectDiskLruCache;
import com.ss.ugc.effectplatform.cache.ICache;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.listener.IEffectPlatformWithLifeCycleListener;
import com.ss.ugc.effectplatform.listener.IFetchEffectListener;
import com.ss.ugc.effectplatform.listener.IUpdateTagListener;
import com.ss.ugc.effectplatform.model.DownloadEffectExtra;
import com.ss.ugc.effectplatform.model.Effect;
import com.ss.ugc.effectplatform.model.EffectCategoryResponse;
import com.ss.ugc.effectplatform.model.EffectChannelResponse;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.repository.AlgorithmRepository;
import com.ss.ugc.effectplatform.repository.EffectListRepository;
import com.ss.ugc.effectplatform.repository.EffectListStore;
import com.ss.ugc.effectplatform.repository.EffectRepository;
import com.ss.ugc.effectplatform.repository.ResourceRepository;
import com.ss.ugc.effectplatform.repository.UserEffectRepository;
import com.ss.ugc.effectplatform.task.TaskManager;
import com.ss.ugc.effectplatform.util.EffectCacheKeyGenerator;
import com.ss.ugc.effectplatform.util.EffectPlatformAES;
import com.ss.ugc.effectplatform.util.EffectUtils;
import com.ss.ugc.effectplatform.util.PlatformType;
import com.ss.ugc.effectplatform.util.PlatformUtil;
import com.ss.ugc.effectplatform.util.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import kotlin.text.n;

/* compiled from: EffectPlatform.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ò\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ³\u00012\u00020\u0001:\u0002³\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0002J>\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020'\u0018\u000102J\u0012\u00103\u001a\u00020'2\b\u00104\u001a\u0004\u0018\u00010\u0003H\u0002J6\u00105\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020'\u0018\u000102J6\u00106\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u000e\u00107\u001a\n\u0012\u0004\u0012\u00020'\u0018\u000102JF\u00108\u001a\u00020+2\u0006\u00109\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010:\u001a\u00020;2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u000e\u00107\u001a\n\u0012\u0004\u0012\u00020'\u0018\u000102J6\u0010<\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u000e\u00107\u001a\n\u0012\u0004\u0012\u00020'\u0018\u000102J\u0010\u0010=\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-J\u0006\u0010>\u001a\u00020+J\u000e\u0010?\u001a\u00020+2\u0006\u0010,\u001a\u00020-J\u0012\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010CH\u0002J\u0010\u0010D\u001a\u00020+2\b\u0010(\u001a\u0004\u0018\u00010)J\u0006\u0010E\u001a\u00020+J6\u0010F\u001a\u00020+2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020)0H2\u0014\u0010I\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0H\u0018\u0001022\n\b\u0002\u0010J\u001a\u0004\u0018\u00010KJ\u001a\u0010L\u001a\u00020+2\u0006\u0010M\u001a\u00020N2\n\b\u0002\u00101\u001a\u0004\u0018\u00010OJ\u0018\u0010P\u001a\u00020+2\u0006\u0010(\u001a\u00020Q2\b\u00101\u001a\u0004\u0018\u00010RJd\u0010S\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010T\u001a\u00020;2\u0006\u0010U\u001a\u00020;2\u0006\u0010V\u001a\u00020;2\b\u0010W\u001a\u0004\u0018\u00010-2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020X\u0018\u000102JL\u0010Y\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010T\u001a\u00020;2\u0006\u0010U\u001a\u00020;2\u0006\u0010V\u001a\u00020;2\b\u0010W\u001a\u0004\u0018\u00010-2\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020X\u0018\u000102J \u0010Z\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\u000e\u0010[\u001a\n\u0012\u0004\u0012\u00020\\\u0018\u000102J\u0018\u0010]\u001a\u00020+2\u0006\u0010(\u001a\u00020)2\b\u0010^\u001a\u0004\u0018\u00010_J \u0010]\u001a\u00020+2\u0006\u0010(\u001a\u00020`2\u0010\b\u0002\u0010^\u001a\n\u0012\u0004\u0012\u00020)\u0018\u000102J0\u0010]\u001a\u00020+2\u0006\u0010a\u001a\u00020-2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\b\u0010^\u001a\u0004\u0018\u00010_J>\u0010b\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010c\u001a\u00020'2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u000e\u0010[\u001a\n\u0012\u0004\u0012\u00020\\\u0018\u000102JL\u0010b\u001a\u00020+2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020-0H2\u0006\u0010c\u001a\u00020'2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u0016\b\u0002\u00101\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0H\u0018\u000102JL\u0010e\u001a\u00020+2\u001a\u0010d\u001a\u0016\u0012\u0004\u0012\u00020-\u0018\u00010fj\n\u0012\u0004\u0012\u00020-\u0018\u0001`g2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020h\u0018\u000102J@\u0010i\u001a\u00020+2\u000e\u0010j\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010H2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020h\u0018\u000102J\u001e\u0010k\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u000e\u0010[\u001a\n\u0012\u0004\u0012\u00020\\\u0018\u000102J8\u0010l\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020m\u0018\u000102J<\u0010n\u001a\u00020+2\u0006\u0010T\u001a\u00020;2\u0006\u0010U\u001a\u00020;2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020o\u0018\u000102JZ\u0010p\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010q\u001a\u00020'2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010T\u001a\u00020;2\u0006\u0010U\u001a\u00020;2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020r\u0018\u000102JB\u0010s\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010q\u001a\u00020'2\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010T\u001a\u00020;2\u0006\u0010U\u001a\u00020;2\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020r\u0018\u000102JP\u0010t\u001a\u00020+2\b\u0010u\u001a\u0004\u0018\u00010-2\u0006\u0010c\u001a\u00020'2\u0006\u0010U\u001a\u00020;2\u0006\u0010T\u001a\u00020;2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020v\u0018\u000102J,\u0010w\u001a\u00020+2\u0014\u0010x\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020y\u0018\u000102J<\u0010z\u001a\u00020+2\u0014\u0010x\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u000e\u0010{\u001a\n\u0012\u0004\u0012\u00020y\u0018\u0001022\u000e\u0010|\u001a\n\u0012\u0004\u0012\u00020}\u0018\u000102JG\u0010~\u001a\u00020+2\r\u0010\u007f\u001a\t\u0012\u0004\u0012\u00020-0\u0080\u00012\u0019\u0010\u0081\u0001\u001a\u0014\u0012\u0004\u0012\u00020-\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0H002\u000f\u00101\u001a\u000b\u0012\u0005\u0012\u00030\u0082\u0001\u0018\u000102¢\u0006\u0003\u0010\u0083\u0001J,\u0010\u0084\u0001\u001a\u00020+2\f\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020-0H2\u0015\u00101\u001a\u0011\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020-0\u0080\u0001\u0018\u000102J\t\u0010\u0085\u0001\u001a\u0004\u0018\u00010\\J\u001d\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020)0H2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020)0HH\u0002J\u0011\u0010\u0087\u0001\u001a\u00020+2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u000f\u0010\u0088\u0001\u001a\u00020'2\u0006\u0010(\u001a\u00020)J\u000f\u0010\u0089\u0001\u001a\u00020'2\u0006\u0010(\u001a\u00020)J\u000f\u0010\u008a\u0001\u001a\u00020'2\u0006\u0010(\u001a\u00020)J\u000f\u0010\u008b\u0001\u001a\u00020'2\u0006\u0010M\u001a\u00020NJ(\u0010\u008c\u0001\u001a\u00020+2\u0006\u0010a\u001a\u00020-2\u0007\u0010\u008d\u0001\u001a\u00020-2\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020'\u0018\u000102JV\u0010\u008e\u0001\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-2\f\u0010d\u001a\b\u0012\u0004\u0012\u00020-0H2\u0007\u0010\u008f\u0001\u001a\u00020'2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u0014\u00101\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0H\u0018\u000102J\u001a\u0010\u0090\u0001\u001a\u00020-2\u0011\b\u0002\u00101\u001a\u000b\u0012\u0005\u0012\u00030\u0091\u0001\u0018\u000102JN\u0010\u0092\u0001\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\b\b\u0002\u0010T\u001a\u00020;2\b\b\u0002\u0010U\u001a\u00020;2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u0011\b\u0002\u00101\u001a\u000b\u0012\u0005\u0012\u00030\u0093\u0001\u0018\u000102JX\u0010\u0094\u0001\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010;2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010;2\u0016\b\u0002\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u0011\b\u0002\u00101\u001a\u000b\u0012\u0005\u0012\u00030\u0093\u0001\u0018\u000102¢\u0006\u0003\u0010\u0095\u0001J\u008a\u0001\u0010\u0096\u0001\u001a\u00020+2\u0007\u0010\u0097\u0001\u001a\u00020;2\u0007\u0010\u0098\u0001\u001a\u00020-2\u0007\u0010\u0099\u0001\u001a\u00020-2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010;2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010;2\u000b\b\u0002\u0010\u009a\u0001\u001a\u0004\u0018\u00010-2*\b\u0002\u0010/\u001a$\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u00010\u009b\u0001j\u0011\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001`\u009c\u00012\u000f\u00101\u001a\u000b\u0012\u0005\u0012\u00030\u009d\u0001\u0018\u000102¢\u0006\u0003\u0010\u009e\u0001J-\u0010\u009f\u0001\u001a\u00020+2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020h\u0018\u000102J\u001a\u0010 \u0001\u001a\u00020+2\u0011\b\u0002\u00101\u001a\u000b\u0012\u0005\u0012\u00030¡\u0001\u0018\u000102J%\u0010¢\u0001\u001a\u00020+2\r\u0010G\u001a\t\u0012\u0005\u0012\u00030£\u00010H2\r\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020-0HJ\u0007\u0010¥\u0001\u001a\u00020+JS\u0010¦\u0001\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0007\u0010§\u0001\u001a\u00020-2\u0006\u0010T\u001a\u00020;2\u0006\u0010U\u001a\u00020;2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u0011\b\u0002\u00101\u001a\u000b\u0012\u0005\u0012\u00030¨\u0001\u0018\u000102H\u0007JR\u0010©\u0001\u001a\u00020+2\u0007\u0010ª\u0001\u001a\u00020-2\u0007\u0010«\u0001\u001a\u00020-2\u0006\u0010T\u001a\u00020;2\u0006\u0010U\u001a\u00020;2\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001002\u0011\b\u0002\u00101\u001a\u000b\u0012\u0005\u0012\u00030¬\u0001\u0018\u000102J:\u0010\u00ad\u0001\u001a\u00020+2\u0007\u0010§\u0001\u001a\u00020-2\b\u0010u\u001a\u0004\u0018\u00010-2\u0006\u0010U\u001a\u00020;2\u0006\u0010T\u001a\u00020;2\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020v\u0018\u000102J\u008a\u0001\u0010®\u0001\u001a\u00020+2\u0007\u0010\u0098\u0001\u001a\u00020-2\u0007\u0010\u0099\u0001\u001a\u00020-2\u0007\u0010¯\u0001\u001a\u00020-2\n\b\u0002\u0010T\u001a\u0004\u0018\u00010;2\n\b\u0002\u0010U\u001a\u0004\u0018\u00010;2\u000b\b\u0002\u0010\u009a\u0001\u001a\u0004\u0018\u00010-2*\b\u0002\u0010/\u001a$\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u00010\u009b\u0001j\u0011\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020-\u0018\u0001`\u009c\u00012\u000f\u00101\u001a\u000b\u0012\u0005\u0012\u00030\u009d\u0001\u0018\u000102¢\u0006\u0003\u0010°\u0001J#\u0010±\u0001\u001a\u00020+2\u0006\u0010a\u001a\u00020-2\u0007\u0010\u008d\u0001\u001a\u00020-2\t\u00101\u001a\u0005\u0018\u00010²\u0001R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\n\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010!\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\n\u001a\u0004\b#\u0010$¨\u0006´\u0001"}, d2 = {"Lcom/ss/ugc/effectplatform/EffectPlatform;", "", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "(Lcom/ss/ugc/effectplatform/EffectConfig;)V", "algorithmRepository", "Lcom/ss/ugc/effectplatform/repository/AlgorithmRepository;", "getAlgorithmRepository", "()Lcom/ss/ugc/effectplatform/repository/AlgorithmRepository;", "algorithmRepository$delegate", "Lkotlin/Lazy;", "getEffectConfig", "()Lcom/ss/ugc/effectplatform/EffectConfig;", "effectListRepository", "Lcom/ss/ugc/effectplatform/repository/EffectListRepository;", "getEffectListRepository", "()Lcom/ss/ugc/effectplatform/repository/EffectListRepository;", "effectListRepository$delegate", "effectListStore", "Lcom/ss/ugc/effectplatform/repository/EffectListStore;", "getEffectListStore", "()Lcom/ss/ugc/effectplatform/repository/EffectListStore;", "effectListStore$delegate", "effectRepository", "Lcom/ss/ugc/effectplatform/repository/EffectRepository;", "getEffectRepository", "()Lcom/ss/ugc/effectplatform/repository/EffectRepository;", "effectRepository$delegate", "resourceRepository", "Lcom/ss/ugc/effectplatform/repository/ResourceRepository;", "getResourceRepository", "()Lcom/ss/ugc/effectplatform/repository/ResourceRepository;", "resourceRepository$delegate", "userEffectRepository", "Lcom/ss/ugc/effectplatform/repository/UserEffectRepository;", "getUserEffectRepository", "()Lcom/ss/ugc/effectplatform/repository/UserEffectRepository;", "userEffectRepository$delegate", "areRequirementsReady", "", "effect", "Lcom/ss/ugc/effectplatform/model/Effect;", "checkCategoryIsUpdate", "", "panel", "", "category", "extraParams", "", "listener", "Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;", "checkConfiguration", "configuration", "checkInfoStickerUpdate", "checkPanelIsUpdate", "checkChannelListener", "checkUpdate", "checkKey", DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, "", "checkedEffectListUpdate", "clearCache", "clearEffects", "clearVersion", "createTaskManager", "Lcom/ss/ugc/effectplatform/task/TaskManager;", "executorService", "Lbytekn/foundation/concurrent/executor/ExecutorService;", "deleteEffect", "destroy", "downloadEffectList", "effectList", "", "listListener", "extra", "Lcom/ss/ugc/effectplatform/model/DownloadEffectExtra;", "downloadInfoStickerEffect", "sticker", "Lcom/ss/ugc/effectplatform/model/net/InfoStickerEffect;", "Lcom/ss/ugc/effectplatform/listener/IDownloadInfoStickerEffectProgressListener;", "downloadProviderEffect", "Lcom/ss/ugc/effectplatform/model/ProviderEffect;", "Lcom/ss/ugc/effectplatform/listener/IDownloadProviderEffectProgressListener;", "fetchCategoryEffect", "count", "cursor", "sortingPosition", "version", "Lcom/ss/ugc/effectplatform/model/CategoryPageModel;", "fetchCategoryEffectFromCache", "fetchDownloadedEffectList", "iFetchEffectChannelListener", "Lcom/ss/ugc/effectplatform/model/EffectChannelResponse;", "fetchEffect", "iFetchEffectListener", "Lcom/ss/ugc/effectplatform/listener/IFetchEffectListener;", "Lcom/ss/ugc/effectplatform/model/EffectQRCode;", "effectId", "fetchEffectList", "downloadAfterFetch", "effectIds", "fetchEffectListByEffectIds", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Lcom/ss/ugc/effectplatform/model/net/EffectListResponse;", "fetchEffectListByResourceIds", "resourceIds", "fetchEffectListFromCache", "fetchFavoriteList", "Lcom/ss/ugc/effectplatform/model/net/FetchFavoriteListResponse;", "fetchHotEffect", "Lcom/ss/ugc/effectplatform/model/net/FetchHotEffectResponse;", "fetchPanelInfo", "withCategoryEffects", "Lcom/ss/ugc/effectplatform/model/PanelInfoModel;", "fetchPanelInfoFromCache", "fetchProviderEffect", "providerName", "Lcom/ss/ugc/effectplatform/model/ProviderEffectModel;", "fetchResourceList", "map", "Lcom/ss/ugc/effectplatform/model/ResourceListModel;", "fetchResourceListWithDownload", "resourceListListener", "resourceDownloadListener", "Lcom/ss/ugc/effectplatform/model/ResourceDownloadedBean;", "fetchResourcesByRequirementsAndModelNames", "requirements", "", "modelNames", "", "([Ljava/lang/String;Ljava/util/Map;Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;)V", "fetchResourcesNeededByRequirements", "getCurrentEffectChannel", "getNeedDownloadEffectList", "initCache", "isEffectDownloaded", "isEffectDownloading", "isEffectReady", "isInfoStickerEffectDownloaded", "isTagUpdated", "updateTime", "modifyFavoriteList", "isFavorite", "preFetchEffectInfo", "Lcom/ss/ugc/effectplatform/model/net/EffectListPreloadResponse;", "queryInfoStickerList", "Lcom/ss/ugc/effectplatform/model/net/QueryInfoStickerResponse;", "queryInfoStickerListFromCache", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Map;Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;)V", "queryRecommendStickerList", "source", "creationId", "imageUri", "library", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Lcom/ss/ugc/effectplatform/model/net/InfoStickerListResponse;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/HashMap;Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;)V", "queryVideoUsedStickers", "recommendSearchWords", "Lcom/ss/ugc/effectplatform/model/net/RecommendSearchWordsResponse;", "recordPreloadedEffects", "Lcom/ss/ugc/effectplatform/model/net/PreloadEffectModel;", "idWhiteList", "removeAllListener", "searchEffect", "keyWord", "Lcom/ss/ugc/effectplatform/model/net/SearchEffectResponse;", "searchEffects", "searchId", "keyword", "Lcom/ss/ugc/effectplatform/model/net/SearchEffectResponseV2;", "searchProviderEffect", "searchStickerList", "word", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/HashMap;Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;)V", "updateTag", "Lcom/ss/ugc/effectplatform/listener/IUpdateTagListener;", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EffectPlatform {
    private final Lazy b;
    private final Lazy c;

    /* renamed from: d, reason: collision with root package name */
    private final Lazy f1089d;

    /* renamed from: e, reason: collision with root package name */
    private final Lazy f1090e;

    /* renamed from: f, reason: collision with root package name */
    private final Lazy f1091f;

    /* renamed from: g, reason: collision with root package name */
    private final Lazy f1092g;
    private final EffectConfig h;
    public static final a a = new a(null);
    private static final String i = i;
    private static final String i = i;

    private final EffectRepository b() {
        return (EffectRepository) ZeusTransformUtils.preCheckCast(this.b.a(), EffectRepository.class, "com.byted.broadcast.lite");
    }

    private final EffectListRepository c() {
        return (EffectListRepository) ZeusTransformUtils.preCheckCast(this.c.a(), EffectListRepository.class, "com.byted.broadcast.lite");
    }

    private final UserEffectRepository d() {
        return (UserEffectRepository) ZeusTransformUtils.preCheckCast(this.f1089d.a(), UserEffectRepository.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final EffectListStore e() {
        return (EffectListStore) ZeusTransformUtils.preCheckCast(this.f1092g.a(), EffectListStore.class, "com.byted.broadcast.lite");
    }

    public EffectPlatform(EffectConfig effectConfig) {
        l.d(effectConfig, "effectConfig");
        this.h = effectConfig;
        this.b = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new e(), Function0.class, "com.byted.broadcast.lite"));
        this.c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new c(), Function0.class, "com.byted.broadcast.lite"));
        this.f1089d = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new i(), Function0.class, "com.byted.broadcast.lite"));
        this.f1090e = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new b(), Function0.class, "com.byted.broadcast.lite"));
        this.f1091f = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new h(), Function0.class, "com.byted.broadcast.lite"));
        this.f1092g = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(d.a, Function0.class, "com.byted.broadcast.lite"));
        if (!a(effectConfig)) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("EffectConfiguration Error!"), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (effectConfig.getA() == null) {
            effectConfig.a(a(effectConfig.getV()));
        }
        b(effectConfig);
        if (PlatformUtil.a.b() == PlatformType.ANDROID) {
            EffectPlatformAES.a.b().a(effectConfig.s().a());
            EffectPlatformEncryptor.a.a((IEffectPlatformEncryptor) ZeusTransformUtils.preCheckCast(new IEffectPlatformEncryptor() { // from class: com.ss.ugc.effectplatform.b.1
                @Override // com.ss.ugc.effectplatform.IEffectPlatformEncryptor
                public String a(String str) {
                    return EffectPlatformAES.a(EffectPlatformAES.a, str, null, 2, null);
                }
            }, IEffectPlatformEncryptor.class, "com.byted.broadcast.lite"));
        }
    }

    public static final /* synthetic */ List a(EffectPlatform effectPlatform, List list) {
        return effectPlatform.a((List<? extends Effect>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: from getter */
    public final EffectConfig getH() {
        return this.h;
    }

    /* compiled from: EffectPlatform.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/ss/ugc/effectplatform/repository/EffectRepository;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class e extends Lambda implements Function0<EffectRepository> {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EffectRepository invoke() {
            return new EffectRepository(EffectPlatform.this.getH());
        }
    }

    /* compiled from: EffectPlatform.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/ss/ugc/effectplatform/repository/EffectListRepository;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class c extends Lambda implements Function0<EffectListRepository> {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EffectListRepository invoke() {
            return new EffectListRepository(EffectPlatform.this.getH());
        }
    }

    /* compiled from: EffectPlatform.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/ss/ugc/effectplatform/repository/UserEffectRepository;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class i extends Lambda implements Function0<UserEffectRepository> {
        i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final UserEffectRepository invoke() {
            return new UserEffectRepository(EffectPlatform.this.getH());
        }
    }

    /* compiled from: EffectPlatform.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/ss/ugc/effectplatform/repository/AlgorithmRepository;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class b extends Lambda implements Function0<AlgorithmRepository> {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AlgorithmRepository invoke() {
            if (!AlgorithmRepository.a.b()) {
                AlgorithmRepository.a.a(EffectPlatform.this.getH());
            }
            return AlgorithmRepository.a.a();
        }
    }

    /* compiled from: EffectPlatform.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/ss/ugc/effectplatform/repository/ResourceRepository;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class h extends Lambda implements Function0<ResourceRepository> {
        h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ResourceRepository invoke() {
            return new ResourceRepository(EffectPlatform.this.getH());
        }
    }

    /* compiled from: EffectPlatform.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/ss/ugc/effectplatform/repository/EffectListStore;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class d extends Lambda implements Function0<EffectListStore> {
        public static final d a = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final EffectListStore invoke() {
            return new EffectListStore();
        }
    }

    private final boolean a(EffectConfig effectConfig) {
        if (effectConfig == null) {
            c.a.e.b.a(c.a.e.b.a, i, "Not set configuration", (Throwable) null, 4, (Object) null);
            return false;
        }
        if (effectConfig.getB() == null) {
            c.a.e.b.a(c.a.e.b.a, i, "Not set host !!!", (Throwable) null, 4, (Object) null);
            return false;
        }
        if (effectConfig.getR() == null) {
            c.a.e.b.a(c.a.e.b.a, i, "Not set json convert", (Throwable) null, 4, (Object) null);
            return false;
        }
        if (TextUtils.a.a(effectConfig.getJ())) {
            c.a.e.b.a(c.a.e.b.a, i, "Cache directory error", (Throwable) null, 4, (Object) null);
            return false;
        }
        if (!c.a.d.a.d.a.f(effectConfig.getJ())) {
            c.a.d.a.d.a.a(effectConfig.getJ(), true);
            if (!c.a.d.a.d.a.f(effectConfig.getJ())) {
                c.a.e.b.a(c.a.e.b.a, i, "Cache directory error", (Throwable) null, 4, (Object) null);
                return false;
            }
        }
        if (!c.a.d.a.d.a.f(effectConfig.getI())) {
            c.a.d.a.d.a.a(effectConfig.getI(), true);
        }
        return true;
    }

    private final TaskManager a(c.a.b.b.b bVar) {
        c.a.b.b.b bVar2 = (c.a.b.b.b) ZeusTransformUtils.wrapperContextForParams(bVar, c.a.b.b.b.class, "com.byted.broadcast.lite");
        TaskManager.a aVar = new TaskManager.a();
        if (bVar2 == null) {
            bVar2 = (c.a.b.b.b) ZeusTransformUtils.preCheckCast(new c.a.b.b.a(), c.a.b.b.b.class, "com.byted.broadcast.lite");
        }
        return aVar.a(bVar2).a();
    }

    private final void b(EffectConfig effectConfig) {
        String j = effectConfig.getJ();
        if (effectConfig.w().a() == null) {
            if (EffectCacheManager.a.a(j) == null) {
                EffectCacheManager.a.a(j, (ICache) ZeusTransformUtils.preCheckCast(new EffectDiskLruCache(effectConfig), ICache.class, "com.byted.broadcast.lite"));
            }
            c.a.b.c.a(effectConfig.w(), EffectCacheManager.a.a(j));
            return;
        }
        EffectCacheManager.a.a(j, (ICache) ZeusTransformUtils.preCheckCast(c.a.b.c.a(effectConfig.w()), ICache.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: EffectPlatform.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/ss/ugc/effectplatform/EffectPlatform$fetchEffectList$listener$1", "Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;", "Lcom/ss/ugc/effectplatform/model/EffectChannelResponse;", "onFail", "", "failedResult", "exception", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onSuccess", "response", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class f implements IEffectPlatformBaseListener<EffectChannelResponse> {
        final /* synthetic */ EffectPlatform a;
        final /* synthetic */ boolean b;
        final /* synthetic */ IEffectPlatformBaseListener c;

        f(EffectPlatform effectPlatform, boolean z, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
            IEffectPlatformBaseListener iEffectPlatformBaseListener2 = (IEffectPlatformBaseListener) ZeusTransformUtils.wrapperContextForParams(iEffectPlatformBaseListener, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite");
            this.a = effectPlatform;
            this.b = z;
            this.c = iEffectPlatformBaseListener2;
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(EffectChannelResponse effectChannelResponse) {
            a2((EffectChannelResponse) ZeusTransformUtils.preCheckCast(effectChannelResponse, EffectChannelResponse.class, "com.byted.broadcast.lite"));
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(EffectChannelResponse effectChannelResponse, ExceptionResult exceptionResult) {
            a2((EffectChannelResponse) ZeusTransformUtils.preCheckCast(effectChannelResponse, EffectChannelResponse.class, "com.byted.broadcast.lite"), exceptionResult);
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(EffectChannelResponse response) {
            l.d(response, "response");
            this.a.e().a().a(response);
            if (this.b) {
                List a2 = EffectPlatform.a(this.a, response.getAll_category_effects());
                if (a2.size() > 10) {
                    a2 = a2.subList(0, 10);
                }
                EffectPlatform.a(this.a, a2, (IEffectPlatformBaseListener) ZeusTransformUtils.preCheckCast(new a(response), IEffectPlatformBaseListener.class, "com.byted.broadcast.lite"), null, 4, null);
                return;
            }
            IEffectPlatformBaseListener iEffectPlatformBaseListener = this.c;
            if (iEffectPlatformBaseListener != null) {
                iEffectPlatformBaseListener.a(response);
            }
        }

        /* compiled from: EffectPlatform.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J \u0010\u000b\u001a\u00020\f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0016\u0010\u0012\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"com/ss/ugc/effectplatform/EffectPlatform$fetchEffectList$listener$1$onSuccess$1", "Lcom/ss/ugc/effectplatform/listener/IEffectPlatformWithLifeCycleListener;", "", "Lcom/ss/ugc/effectplatform/model/Effect;", "cacheContentString", "Lbytekn/foundation/concurrent/SharedReference;", "", "divideEffectList", "Lcom/ss/ugc/effectplatform/model/EffectChannelResponse;", "response", "allEffectList", "onFail", "", "failedResult", "exception", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onFinally", "onStart", "onSuccess", "responseEffect", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.ss.ugc.effectplatform.b$f$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
        public static final class a implements IEffectPlatformWithLifeCycleListener<List<? extends Effect>> {
            final /* synthetic */ EffectChannelResponse b;
            private final c.a.b.b<String> c = new c.a.b.b<>((Object) null);

            a(EffectChannelResponse effectChannelResponse) {
                this.b = effectChannelResponse;
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public /* synthetic */ void a(Object obj) {
                a((List<? extends Effect>) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public /* synthetic */ void a(Object obj, ExceptionResult exceptionResult) {
                a((List<? extends Effect>) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"), exceptionResult);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformWithLifeCycleListener
            public void a() {
                String a = EffectCacheKeyGenerator.a.a(f.this.a.getH().getF1073g(), this.b.getPanel());
                ICache iCache = (ICache) ZeusTransformUtils.preCheckCast(c.a.b.c.a(f.this.a.getH().w()), ICache.class, "com.byted.broadcast.lite");
                c.a.b.c.a(this.c, iCache != null ? iCache.b(a) : null);
                ICache iCache2 = (ICache) ZeusTransformUtils.preCheckCast(c.a.b.c.a(f.this.a.getH().w()), ICache.class, "com.byted.broadcast.lite");
                if (iCache2 != null) {
                    iCache2.d(a);
                }
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformWithLifeCycleListener
            public void b() {
                ICache iCache;
                String str = (String) ZeusTransformUtils.preCheckCast(this.c.a(), String.class, "com.byted.broadcast.lite");
                if (str == null || (iCache = (ICache) ZeusTransformUtils.preCheckCast(c.a.b.c.a(f.this.a.getH().w()), ICache.class, "com.byted.broadcast.lite")) == null) {
                    return;
                }
                iCache.a(EffectCacheKeyGenerator.a.a(f.this.a.getH().getF1073g(), this.b.getPanel()), str);
            }

            public void a(List<? extends Effect> list) {
                List<? extends Effect> responseEffect = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
                l.d(responseEffect, "responseEffect");
                EffectChannelResponse a = a(this.b, responseEffect);
                IEffectPlatformBaseListener iEffectPlatformBaseListener = f.this.c;
                if (iEffectPlatformBaseListener != null) {
                    iEffectPlatformBaseListener.a(a);
                }
            }

            public void a(List<? extends Effect> list, ExceptionResult exception) {
                l.d(exception, "exception");
                IEffectPlatformBaseListener iEffectPlatformBaseListener = f.this.c;
                if (iEffectPlatformBaseListener != null) {
                    iEffectPlatformBaseListener.a(null, exception);
                }
            }

            private final EffectChannelResponse a(EffectChannelResponse effectChannelResponse, List<? extends Effect> list) {
                List<? extends Effect> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
                effectChannelResponse.setAll_category_effects(list2);
                Iterator<EffectCategoryResponse> it = effectChannelResponse.getCategory_responses().iterator();
                while (it.hasNext()) {
                    EffectCategoryResponse effectCategoryResponse = (EffectCategoryResponse) ZeusTransformUtils.preCheckCast(it.next(), EffectCategoryResponse.class, "com.byted.broadcast.lite");
                    List<? extends Effect> list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
                    List<Effect> total_effects = effectCategoryResponse.getTotal_effects();
                    if (total_effects != null) {
                        Iterator<Effect> it2 = total_effects.iterator();
                        while (it2.hasNext()) {
                            Effect effect = (Effect) ZeusTransformUtils.preCheckCast(it2.next(), Effect.class, "com.byted.broadcast.lite");
                            if (list2.contains(effect)) {
                                list3.add(effect);
                            }
                        }
                    }
                    effectCategoryResponse.setTotal_effects(list3);
                }
                return effectChannelResponse;
            }
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(EffectChannelResponse effectChannelResponse, ExceptionResult exception) {
            l.d(exception, "exception");
            IEffectPlatformBaseListener iEffectPlatformBaseListener = this.c;
            if (iEffectPlatformBaseListener != null) {
                iEffectPlatformBaseListener.a(effectChannelResponse, exception);
            }
        }
    }

    public final void a(String panel, boolean z, Map<String, String> map, IEffectPlatformBaseListener<EffectChannelResponse> iEffectPlatformBaseListener) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        IEffectPlatformBaseListener iEffectPlatformBaseListener2 = (IEffectPlatformBaseListener) ZeusTransformUtils.wrapperContextForParams(iEffectPlatformBaseListener, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite");
        l.d(panel, "panel");
        f fVar = new f(this, z, iEffectPlatformBaseListener2);
        if (!TextUtils.a.a(panel)) {
            c().a(panel, false, map2, (IEffectPlatformBaseListener) ZeusTransformUtils.preCheckCast(fVar, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite"));
        } else {
            c().a(DownloadSettingKeys.BugFix.DEFAULT, false, map2, (IEffectPlatformBaseListener) ZeusTransformUtils.preCheckCast(fVar, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: EffectPlatform.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"com/ss/ugc/effectplatform/EffectPlatform$fetchEffectListFromCache$listener$1", "Lcom/ss/ugc/effectplatform/listener/IEffectPlatformBaseListener;", "Lcom/ss/ugc/effectplatform/model/EffectChannelResponse;", "onFail", "", "failedResult", "exception", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onSuccess", "response", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class g implements IEffectPlatformBaseListener<EffectChannelResponse> {
        final /* synthetic */ EffectPlatform a;
        final /* synthetic */ IEffectPlatformBaseListener b;

        g(EffectPlatform effectPlatform, IEffectPlatformBaseListener iEffectPlatformBaseListener) {
            IEffectPlatformBaseListener iEffectPlatformBaseListener2 = (IEffectPlatformBaseListener) ZeusTransformUtils.wrapperContextForParams(iEffectPlatformBaseListener, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite");
            this.a = effectPlatform;
            this.b = iEffectPlatformBaseListener2;
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(EffectChannelResponse effectChannelResponse) {
            a2((EffectChannelResponse) ZeusTransformUtils.preCheckCast(effectChannelResponse, EffectChannelResponse.class, "com.byted.broadcast.lite"));
        }

        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
        public /* synthetic */ void a(EffectChannelResponse effectChannelResponse, ExceptionResult exceptionResult) {
            a2((EffectChannelResponse) ZeusTransformUtils.preCheckCast(effectChannelResponse, EffectChannelResponse.class, "com.byted.broadcast.lite"), exceptionResult);
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(EffectChannelResponse response) {
            l.d(response, "response");
            this.a.e().a().a(response);
            IEffectPlatformBaseListener iEffectPlatformBaseListener = this.b;
            if (iEffectPlatformBaseListener != null) {
                iEffectPlatformBaseListener.a(response);
            }
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(EffectChannelResponse effectChannelResponse, ExceptionResult exception) {
            l.d(exception, "exception");
            IEffectPlatformBaseListener iEffectPlatformBaseListener = this.b;
            if (iEffectPlatformBaseListener != null) {
                iEffectPlatformBaseListener.a(effectChannelResponse, exception);
            }
        }
    }

    public final void a(String panel, IEffectPlatformBaseListener<EffectChannelResponse> iEffectPlatformBaseListener) {
        IEffectPlatformBaseListener iEffectPlatformBaseListener2 = (IEffectPlatformBaseListener) ZeusTransformUtils.wrapperContextForParams(iEffectPlatformBaseListener, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite");
        l.d(panel, "panel");
        g gVar = new g(this, iEffectPlatformBaseListener2);
        if (!TextUtils.a.a(panel)) {
            c().a(panel, true, null, (IEffectPlatformBaseListener) ZeusTransformUtils.preCheckCast(gVar, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite"));
        } else {
            c().a(DownloadSettingKeys.BugFix.DEFAULT, true, null, (IEffectPlatformBaseListener) ZeusTransformUtils.preCheckCast(gVar, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite"));
        }
    }

    public final void a(Effect effect, IFetchEffectListener iFetchEffectListener) {
        IFetchEffectListener iFetchEffectListener2 = (IFetchEffectListener) ZeusTransformUtils.wrapperContextForParams(iFetchEffectListener, IFetchEffectListener.class, "com.byted.broadcast.lite");
        l.d(effect, "effect");
        b().a(effect, false, iFetchEffectListener2);
    }

    public static /* synthetic */ void a(EffectPlatform effectPlatform, List list, IEffectPlatformBaseListener iEffectPlatformBaseListener, DownloadEffectExtra downloadEffectExtra, int i2, Object obj) {
        List<? extends Effect> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        IEffectPlatformBaseListener<List<Effect>> iEffectPlatformBaseListener2 = (IEffectPlatformBaseListener) ZeusTransformUtils.wrapperContextForParams(iEffectPlatformBaseListener, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite");
        if ((i2 & 4) != 0) {
            downloadEffectExtra = (DownloadEffectExtra) ZeusTransformUtils.preCheckCast(null, DownloadEffectExtra.class, "com.byted.broadcast.lite");
        }
        effectPlatform.a(list2, iEffectPlatformBaseListener2, downloadEffectExtra);
    }

    public final void a(List<? extends Effect> list, IEffectPlatformBaseListener<List<Effect>> iEffectPlatformBaseListener, DownloadEffectExtra downloadEffectExtra) {
        List<? extends Effect> effectList = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        IEffectPlatformBaseListener<List<Effect>> iEffectPlatformBaseListener2 = (IEffectPlatformBaseListener) ZeusTransformUtils.wrapperContextForParams(iEffectPlatformBaseListener, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite");
        l.d(effectList, "effectList");
        b().a(effectList, downloadEffectExtra, iEffectPlatformBaseListener2);
    }

    public final void a(String checkKey, String str, int i2, Map<String, String> map, IEffectPlatformBaseListener<Boolean> iEffectPlatformBaseListener) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        IEffectPlatformBaseListener<Boolean> iEffectPlatformBaseListener2 = (IEffectPlatformBaseListener) ZeusTransformUtils.wrapperContextForParams(iEffectPlatformBaseListener, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite");
        l.d(checkKey, "checkKey");
        c().a(checkKey, str, i2, map2, iEffectPlatformBaseListener2);
    }

    public final void a(String effectId, String updateTime, IUpdateTagListener iUpdateTagListener) {
        IUpdateTagListener iUpdateTagListener2 = (IUpdateTagListener) ZeusTransformUtils.wrapperContextForParams(iUpdateTagListener, IUpdateTagListener.class, "com.byted.broadcast.lite");
        l.d(effectId, "effectId");
        l.d(updateTime, "updateTime");
        d().a(effectId, updateTime, iUpdateTagListener2);
    }

    public final void a(String effectId, String updateTime, IEffectPlatformBaseListener<Boolean> iEffectPlatformBaseListener) {
        IEffectPlatformBaseListener<Boolean> iEffectPlatformBaseListener2 = (IEffectPlatformBaseListener) ZeusTransformUtils.wrapperContextForParams(iEffectPlatformBaseListener, IEffectPlatformBaseListener.class, "com.byted.broadcast.lite");
        l.d(effectId, "effectId");
        l.d(updateTime, "updateTime");
        d().a(effectId, updateTime, iEffectPlatformBaseListener2);
    }

    public final boolean a(Effect effect) {
        l.d(effect, "effect");
        if (n.a((CharSequence) ZeusTransformUtils.preCheckCast(effect.getUnzipPath(), CharSequence.class, "com.byted.broadcast.lite"))) {
            return false;
        }
        b().a(effect, true, (IFetchEffectListener) null);
        return this.h.getK().a(effect) && EffectUtils.a.a(effect);
    }

    public final boolean b(Effect effect) {
        l.d(effect, "effect");
        return EffectUtils.a.a(effect) && this.h.getK().a(effect.getEffect_id());
    }

    public final void c(Effect effect) {
        if (effect == null) {
            return;
        }
        ICache iCache = (ICache) ZeusTransformUtils.preCheckCast(c.a.b.c.a(this.h.w()), ICache.class, "com.byted.broadcast.lite");
        if (iCache != null) {
            iCache.d(effect.getId());
        }
        ICache iCache2 = (ICache) ZeusTransformUtils.preCheckCast(c.a.b.c.a(this.h.w()), ICache.class, "com.byted.broadcast.lite");
        if (iCache2 != null) {
            iCache2.d(effect.getId() + ".zip");
        }
    }

    private final List<Effect> a(List<? extends Effect> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<Effect> list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        List<Effect> a2 = this.h.getK().a();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Effect effect = (Effect) ZeusTransformUtils.preCheckCast(it.next(), Effect.class, "com.byted.broadcast.lite");
            if (!a2.contains(effect)) {
                list3.add(effect);
            }
        }
        return list3;
    }

    /* compiled from: EffectPlatform.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/ss/ugc/effectplatform/EffectPlatform$Companion;", "", "()V", "SDK_TAG", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}

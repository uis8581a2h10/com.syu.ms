package k0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.os.Bundle;
import android.os.SystemProperties;
import android.text.format.Time;
import app.App;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class f8 extends nt {
    public static int[] A = {0, 0, 2, 3, 4, 5, 8, 9, 6, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 7, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5076d;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public f f5085m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o1.g0 f5074b = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5075c = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5077e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[][] f5078f = {new int[]{1, 7}, new int[]{2, 8}, new int[]{6, 12}, new int[]{7, 2}, new int[]{9, 18}, new int[]{10, 26}, new int[]{32, 64}, new int[]{33, 21}, new int[]{34, 39}, new int[]{35, 3}, new int[]{36, 4}, new int[]{43, 7}, new int[]{44, 8}, new int[]{45, 25}, new int[]{47, 38}, new int[]{48, 55}, new int[]{50, 1}, new int[]{51, 54}, new int[]{52, 6}, new int[]{53, 5}, new int[]{57, 25}, new int[]{129, 7}, new int[]{130, 8}, new int[]{134, 12}, new int[]{135, 2}, new int[]{136, 5}, new int[]{139, 3}, new int[]{140, 4}, new int[]{141, 13}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f5079g = {new int[]{1, 7}, new int[]{2, 8}, new int[]{6, 12}, new int[]{7, 2}, new int[]{9, 25}, new int[]{10, 18}, new int[]{32, 64}, new int[]{33, 21}, new int[]{34, 39}, new int[]{35, 3}, new int[]{36, 4}, new int[]{43, 7}, new int[]{44, 8}, new int[]{45, 25}, new int[]{47, 38}, new int[]{48, 55}, new int[]{50, 1}, new int[]{51, 54}, new int[]{52, 6}, new int[]{53, 5}, new int[]{54, 1}, new int[]{55, 1}, new int[]{56, 5}, new int[]{57, 25}, new int[]{129, 7}, new int[]{130, 8}, new int[]{134, 12}, new int[]{135, 2}, new int[]{136, 5}, new int[]{139, 3}, new int[]{140, 4}, new int[]{141, 13}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5080h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f5081i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f5082j = new b();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5083k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f5084l = new c();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f5086n = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f5087o = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f5088p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f5089q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f5090r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f5091s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5092t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5093u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f5094v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f5095w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f5096x = 255;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Runnable f5097y = new d();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Runnable f5098z = new e();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.I();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.A0();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 166, 6, time.year - 2020, time.month + 1, time.monthDay, (byte) time.hour, (byte) time.minute, (byte) time.second);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f8.this.b3(0);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = pt.f9195c;
            if (i2 == 5) {
                return;
            }
            if (i2 == 10) {
                z.k.s(227, -123, 1, 2);
                return;
            }
            if (i2 == 9) {
                z.k.s(227, -123, 1, 1);
                return;
            }
            if (i2 == 13) {
                z.k.s(227, -123, 1, 3);
                return;
            }
            if (i2 == 14 || i2 == 15) {
                z.k.s(227, -123, 1, 4);
                return;
            }
            if (i2 == 16 || i2 == 17 || i2 == 20 || i2 == 21 || i2 == 32 || i2 == 32) {
                z.k.s(227, -123, 1, 5);
                return;
            }
            if (i2 == 25 || i2 == 27) {
                z.k.s(227, -123, 1, 8);
                return;
            }
            if (i2 == 26) {
                z.k.s(227, -123, 1, 9);
                return;
            }
            if (i2 == 0) {
                z.k.s(227, -123, 1, 0);
                return;
            }
            if (i2 == 33 || i2 == 35) {
                z.k.s(227, -18, 1, 0);
                return;
            }
            if (i2 == 34 || i2 == 36) {
                z.k.s(227, -18, 1, 1);
            } else if (i2 == 37) {
                z.k.s(227, -18, 1, 2);
            }
        }
    }

    public class f extends BroadcastReceiver {
        public f() {
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0042 A[Catch: Exception -> 0x00ed, TryCatch #0 {Exception -> 0x00ed, blocks: (B:5:0x0020, B:7:0x002a, B:11:0x0037, B:13:0x003b, B:14:0x0042, B:16:0x0049, B:18:0x0051, B:20:0x005b, B:21:0x0063, B:23:0x006d, B:24:0x008a, B:26:0x0094, B:27:0x009d, B:29:0x00a7, B:30:0x00b0, B:32:0x00ba, B:34:0x00c0, B:36:0x00cb), top: B:41:0x0020 }] */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            Bundle extras = intent.getExtras();
            if (!"AUTONAVI_STANDARD_BROADCAST_SEND".equals(action) || extras == null) {
                return;
            }
            try {
                boolean z2 = false;
                if (extras.getInt("KEY_TYPE") == 10019) {
                    int i2 = extras.getInt("EXTRA_STATE");
                    if (i2 != 2 && i2 != 39) {
                        switch (i2) {
                            case 8:
                            case 10:
                                f8 f8Var = f8.this;
                                f8Var.f5095w = 1;
                                f8Var.f5094v = 1;
                                z2 = true;
                                break;
                            case 9:
                            case 11:
                            case 12:
                                f8 f8Var2 = f8.this;
                                f8Var2.f5095w = 0;
                                f8Var2.f5094v = 0;
                                z2 = true;
                                break;
                        }
                    } else {
                        f8 f8Var3 = f8.this;
                        f8Var3.f5095w = 0;
                        f8Var3.f5094v = 0;
                        z2 = true;
                    }
                }
                if (extras.getInt("KEY_TYPE") == 10001) {
                    if (f8.this.f5089q != extras.getInt("SEG_REMAIN_DIS")) {
                        f8.this.f5089q = extras.getInt("SEG_REMAIN_DIS");
                    }
                    if (f8.this.f5088p != extras.getInt("ROUTE_REMAIN_DIS")) {
                        f8.this.f5088p = extras.getInt("ROUTE_REMAIN_DIS");
                        f8.this.f5092t = ((extras.getInt("ROUTE_ALL_DIS") - extras.getInt("ROUTE_REMAIN_DIS")) * 100) / extras.getInt("ROUTE_ALL_DIS");
                        z2 = true;
                    }
                    if (f8.this.f5090r != extras.getInt("CAR_DIRECTION")) {
                        f8.this.f5090r = extras.getInt("CAR_DIRECTION");
                        z2 = true;
                    }
                    if (f8.this.f5091s != extras.getInt("ROUTE_ALL_TIME")) {
                        f8.this.f5091s = extras.getInt("ROUTE_ALL_TIME");
                        z2 = true;
                    }
                    if (f8.this.f5093u != extras.getInt("ICON") && extras.getInt("KEY_TYPE") == 10001) {
                        f8.this.f5093u = extras.getInt("ICON");
                        z2 = true;
                    }
                }
                if (z2) {
                    f8.this.b3(1);
                    o1.j.e(o1.l.a(), f8.this.f5097y);
                    o1.j.b(o1.l.a(), f8.this.f5097y, 10000L);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public /* synthetic */ f(f8 f8Var, a aVar) {
            this();
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void O2(int[] iArr) {
        if (iArr == null || iArr.length < 2) {
            return;
        }
        int i2 = iArr[0];
        a.f.p().t(LogType.CANBUS, "Air codeCmd = " + iArr[0] + "      value = " + iArr[1]);
        if (i2 == 41) {
            if (iArr[1] != 0) {
                a3(2, 3);
                return;
            }
            a3(1, 3);
        }
        if (i2 == 42) {
            if (iArr[1] != 0) {
                a3(2, 4);
                return;
            } else {
                a3(1, 4);
                return;
            }
        }
        int i3 = 128;
        if (i2 == 59) {
            if (iArr[1] != 0) {
                int[] iArr2 = pt.f9203g;
                int i4 = ((iArr2[20] << 0) & 1) | ((iArr2[18] << 2) & 4) | ((iArr2[19] << 1) & 2);
                if (i4 != 1) {
                    if (i4 == 2) {
                        i3 = 64;
                    } else if (i4 == 3) {
                        i3 = 96;
                    } else if (i4 == 4) {
                        i3 = 192;
                    } else if (i4 == 5) {
                        i3 = 160;
                    } else if (i4 == 6) {
                        i3 = 32;
                    } else if (i4 == 7) {
                        i3 = 224;
                    }
                }
                a3((i3 << 5) & 224, 2);
                return;
            }
            return;
        }
        if (i2 == 68) {
            if (iArr[1] == 1) {
                z.k.s(227, 126, 2, 81, 0);
                return;
            }
            if (iArr[1] == 2) {
                z.k.s(227, 126, 2, 81, 1);
                return;
            }
            if (iArr[1] == 3) {
                z.k.s(227, 126, 2, 82, 0);
                return;
            }
            if (iArr[1] == 4) {
                z.k.s(227, 126, 2, 82, 1);
                return;
            }
            if (iArr[1] == 5) {
                z.k.s(227, 126, 2, 83, 0);
                return;
            }
            if (iArr[1] == 6) {
                z.k.s(227, 126, 2, 83, 1);
                return;
            }
            if (iArr[1] == 7) {
                z.k.s(227, 126, 2, 84, 0);
                return;
            }
            if (iArr[1] == 8) {
                z.k.s(227, 126, 2, 84, 1);
                return;
            }
            if (iArr[1] == 9) {
                z.k.s(227, 126, 2, 80, 0);
                return;
            }
            if (iArr[1] == 10) {
                z.k.s(227, 126, 2, 80, 1);
                return;
            } else if (iArr[1] == 11) {
                z.k.s(227, 126, 2, 85, 0);
                return;
            } else {
                if (iArr[1] == 12) {
                    z.k.s(227, 126, 2, 85, 1);
                    return;
                }
                return;
            }
        }
        if (i2 == 70) {
            z.k.s(227, -13, 2, 17, iArr[1]);
            return;
        }
        switch (i2) {
            case 33:
                if (iArr[1] == 0) {
                    if (pt.f9203g[10] == 1) {
                        a3(128, 0);
                    }
                } else if (pt.f9203g[10] == 0) {
                    a3(32, 0);
                }
                break;
            case 34:
                if (iArr[1] == 0) {
                    if (pt.f9203g[11] == 1) {
                        a3(2, 0);
                    }
                } else if (pt.f9203g[11] == 0) {
                    a3(2, 0);
                }
                break;
            case 35:
                if (iArr[1] == 0) {
                    if (pt.f9203g[13] == 1) {
                        a3(32, 0);
                    }
                } else if (pt.f9203g[13] == 0) {
                    a3(32, 0);
                }
                break;
            case 36:
                if (iArr[1] == 0) {
                    if (pt.f9203g[65] == 1) {
                        a3(16, 0);
                    }
                } else if (pt.f9203g[65] == 0) {
                    a3(16, 0);
                }
                break;
            case 37:
                if (iArr[1] == 0) {
                    if (pt.f9203g[16] == 1) {
                        a3(4, 1);
                    }
                } else if (pt.f9203g[16] == 0) {
                    a3(4, 1);
                }
                break;
            case 38:
                if (iArr[1] == 0) {
                    if (pt.f9203g[12] == 1) {
                        a3(8, 0);
                    }
                } else if (pt.f9203g[12] == 0) {
                    a3(4, 0);
                }
                break;
            case 39:
                if (iArr[1] == -1) {
                    a3(2, 1);
                } else if (iArr[1] != -2) {
                    a3(((iArr[1] < 7 ? iArr[1] : 7) << 4) & 240, 1);
                } else {
                    a3(1, 1);
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0075  */
    /* JADX WARN: Code duplicated, block: B:13:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x00ad  */
    @Override // k0.nt
    public void S2() {
        y0.g.f18089d.a(this.f5082j, 1);
        y0.g.f18090e.a(this.f5082j, 1);
        w0.e.f17810a.a(this.f5081i, 1);
        w0.e.f17814e.a(this.f5081i, 1);
        u0.c.f17388t.a(this.f5081i, 1);
        u0.c.f17387s.a(this.f5081i, 1);
        u0.c.f17369a.a(this.f5081i, 1);
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        st.A(this.f5098z);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 0;
        int i2 = pt.f9195c;
        a aVar = null;
        if (i2 != 0) {
            if (i2 != 5) {
                switch (i2) {
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        break;
                    case 13:
                    case 18:
                    case 19:
                        otVar.f8824a = null;
                        otVar.f8830g = 0;
                        this.f5085m = new f(this, aVar);
                        break;
                    case 14:
                    case 15:
                    case 22:
                        otVar.f8832i = 1;
                        break;
                    case 16:
                    case 17:
                    case 20:
                    case 21:
                        otVar.f8829f = 0;
                        otVar.f8830g = 0;
                        break;
                    default:
                        switch (i2) {
                            case 24:
                                st.A(this.f5084l);
                                break;
                            case 25:
                            case 26:
                            case 27:
                                otVar.f8832i = 1;
                                break;
                            default:
                                switch (i2) {
                                    case 31:
                                    case 32:
                                        otVar.f8829f = 0;
                                        otVar.f8830g = 0;
                                        break;
                                    case 33:
                                    case 34:
                                    case 35:
                                    case 36:
                                    case 37:
                                        st.A(this.f5084l);
                                        this.f8513a.f8832i = 1;
                                        break;
                                    default:
                                        otVar.f8824a = null;
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                this.f5074b.a();
                e3(this.f5074b.b(1, 0));
            }
        }
        int i3 = pt.f9195c;
        if (i3 != 16 && i3 != 17 && i3 != 20 && i3 != 21) {
            switch (i3) {
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                    this.f5085m = new f(this, aVar);
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("AUTONAVI_STANDARD_BROADCAST_SEND");
                    App.c().registerReceiver(this.f5085m, intentFilter);
                    break;
            }
        } else {
            this.f5085m = new f(this, aVar);
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("AUTONAVI_STANDARD_BROADCAST_SEND");
            App.c().registerReceiver(this.f5085m, intentFilter2);
        }
        this.f8513a.f8836m = new int[]{33, 34, 35, 36, 37, 38, 39, 41, 42, 68, 67, 55, 56, 59, 70};
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        int[][] iArr3;
        int i4;
        int i5;
        int i6;
        int i7 = bArr[i2] & 255;
        if (i7 == 32) {
            if (pt.a()) {
                byte b2 = bArr[i2 + 2];
                byte b3 = bArr[i2 + 3];
                this.f5077e = (b2 | 128) & 255;
                int i8 = 0;
                while (true) {
                    iArr = this.f5078f;
                    if (i8 >= iArr.length) {
                        break;
                    }
                    int i9 = this.f5077e;
                    if (i9 == iArr[i8][0]) {
                        if (i9 == 0) {
                            break;
                        }
                        this.f5076d = i8;
                        break;
                    }
                    i8++;
                }
                int i10 = this.f5077e;
                if (i10 == 139) {
                    if ((b3 & 255) == 1) {
                        if (h0.c.E != 4) {
                            l0.b0.l0(3, 0);
                            l0.b0.l0(3, 1);
                            return;
                        } else {
                            l0.b0.l0(18, 0);
                            l0.b0.l0(18, 1);
                        }
                    }
                    return;
                }
                if (i10 == 140) {
                    if ((b3 & 255) == 1) {
                        int i11 = h0.c.E;
                        if (i11 == 3 || i11 == 4 || i11 == 5) {
                            l0.b0.l0(26, 0);
                            l0.b0.l0(26, 1);
                            return;
                        } else {
                            l0.b0.l0(4, 0);
                            l0.b0.l0(4, 1);
                            return;
                        }
                    }
                    return;
                }
                int i12 = b3 & 255;
                if (i12 == 1) {
                    if (i8 < iArr.length) {
                        l0.b0.l0(iArr[i8][1], 0);
                        return;
                    }
                    return;
                } else {
                    if (i12 == 0) {
                        int i13 = this.f5076d;
                        if (i13 < iArr.length && i13 != 255) {
                            l0.b0.l0(iArr[i13][1], 1);
                        }
                        this.f5076d = 255;
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (i7 == 33) {
            if (pt.a()) {
                byte b4 = bArr[i2 + 2];
                byte b5 = bArr[i2 + 3];
                int i14 = pt.f9191a;
                if (i14 == 655615 || i14 == 590079) {
                    this.f5077e = b4 & 255;
                    int i15 = 0;
                    while (true) {
                        iArr2 = this.f5079g;
                        if (i15 >= iArr2.length) {
                            break;
                        }
                        int i16 = this.f5077e;
                        if (i16 == iArr2[i15][0]) {
                            if (i16 == 0) {
                                break;
                            }
                            this.f5076d = i15;
                            break;
                        }
                        i15++;
                    }
                    int i17 = b5 & 255;
                    if (i17 == 1) {
                        if (i15 < iArr2.length) {
                            l0.b0.l0(iArr2[i15][1], 0);
                            return;
                        }
                        return;
                    } else {
                        if (i17 == 0) {
                            int i18 = this.f5076d;
                            if (i18 < iArr2.length && i18 != 255) {
                                l0.b0.l0(iArr2[i18][1], 1);
                            }
                            this.f5076d = 255;
                            return;
                        }
                        return;
                    }
                }
                this.f5077e = b4 & 255;
                int i19 = 0;
                while (true) {
                    iArr3 = this.f5078f;
                    if (i19 >= iArr3.length) {
                        break;
                    }
                    int i20 = this.f5077e;
                    if (i20 == iArr3[i19][0]) {
                        if (i20 == 0) {
                            break;
                        }
                        this.f5076d = i19;
                        break;
                    }
                    i19++;
                }
                int i21 = b5 & 255;
                if (i21 == 1) {
                    if (i19 < iArr3.length) {
                        l0.b0.l0(iArr3[i19][1], 0);
                        return;
                    }
                    return;
                } else {
                    if (i21 == 0) {
                        int i22 = this.f5076d;
                        if (i22 < iArr3.length && i22 != 255) {
                            l0.b0.l0(iArr3[i22][1], 1);
                        }
                        this.f5076d = 255;
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (i7 == 48) {
            if (this.f5083k) {
                return;
            }
            st.i(bArr[i2 + 2], bArr[i2 + 3], false, 5600);
            return;
        }
        if (i7 == 104) {
            st.z0(1032, ((bArr[i2 + 3] & 255) * 256) + (bArr[i2 + 2] & 255));
            return;
        }
        if (i7 == 106) {
            st.z0(1031, ((bArr[i2 + 3] & 255) * 256) + (bArr[i2 + 2] & 255));
            return;
        }
        if (i7 == 125) {
            int i23 = bArr[i2 + 2] & 255;
            if (i23 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i24 = i2 + 3;
                    l0.c0.b((bArr[i24] >> 3) & 1, (bArr[i24] >> 4) & 1, 0);
                    return;
                } else {
                    int i25 = i2 + 3;
                    l0.c0.a((bArr[i25] >> 3) & 1, (bArr[i25] >> 4) & 1, 0);
                    return;
                }
            }
            if (i23 == 3) {
                int i26 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i26);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i26}, null, null);
                return;
            } else if (i23 == 8) {
                st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                this.f5083k = true;
                return;
            } else {
                if (i23 != 10) {
                    return;
                }
                st.z0(1032, (bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280));
                return;
            }
        }
        if (i7 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (i7 == 54) {
            if (pt.a()) {
                byte b6 = bArr[i2 + 2];
                u0.d.A3((b6 & 128) != 0 ? 1000 - ((b6 & 127) * 10) : ((b6 & 127) * 10) + 1000);
                return;
            }
            return;
        }
        if (i7 == 55) {
            int i27 = pt.f9191a;
            if (i27 == 983295 || i27 == 1114367) {
                int i28 = i2 + 2;
                this.f5080h = bArr[i28] & 255;
                if ((bArr[i28] & 255) != 0) {
                    st.a(1);
                    return;
                } else {
                    st.a(0);
                    return;
                }
            }
            return;
        }
        if (i7 == 64) {
            st.z0(147, bArr[i2 + 2] & 255);
            st.z0(148, bArr[i2 + 3] & 255);
            st.z0(149, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(150, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(151, bArr[i2 + 8] & 255);
            st.z0(152, bArr[i2 + 9] & 255);
            st.z0(153, (bArr[i2 + 11] & 255) | ((bArr[i2 + 10] << 8) & 65280));
            return;
        }
        if (i7 == 65) {
            o1.x.C(pt.f9201f, 154, new int[]{bArr[i2 + 2], bArr[i2 + 3], bArr[i2 + 4], bArr[i2 + 5], bArr[i2 + 6], bArr[i2 + 7], bArr[i2 + 8], bArr[i2 + 9], bArr[i2 + 10], bArr[i2 + 11], bArr[i2 + 12]}, null, null);
            return;
        }
        switch (i7) {
            case 35:
                byte b7 = bArr[i2 + 2];
                byte b8 = bArr[i2 + 3];
                byte b9 = bArr[i2 + 4];
                byte b10 = bArr[i2 + 5];
                st.z0(10, (b7 >> 7) & 1);
                st.z0(11, (b7 >> 6) & 1);
                st.z0(12, (b7 >> 5) & 1);
                st.z0(53, (b7 >> 4) & 1);
                st.z0(13, (b7 >> 3) & 1);
                st.z0(16, (b7 >> 1) & 1);
                st.z0(65, (b7 >> 0) & 1);
                switch (b8) {
                    case 1:
                        i4 = 0;
                        i5 = 0;
                        i6 = 1;
                        break;
                    case 2:
                        i4 = 0;
                        i6 = 1;
                        i5 = i6;
                        break;
                    case 3:
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                        break;
                    case 4:
                        i6 = 0;
                        i4 = 1;
                        i5 = 1;
                        break;
                    case 5:
                        i6 = 0;
                        i5 = 0;
                        i4 = 1;
                        break;
                    case 6:
                        i4 = 1;
                        i6 = i4;
                        i5 = i6;
                        break;
                    case 7:
                        i5 = 0;
                        i4 = 1;
                        i6 = 1;
                        break;
                    default:
                        i4 = 0;
                        i6 = i4;
                        i5 = i6;
                        break;
                }
                st.z0(18, i4);
                st.z0(19, i6);
                st.z0(20, i5);
                st.z0(65, i4);
                st.z0(21, b9 & DhcpPacket.DHCP_DOMAIN_NAME);
                if (b10 == 64) {
                    st.z0(27, -2);
                } else if (b10 == 96) {
                    st.z0(27, -3);
                } else if (b10 < 65 || b10 > 95) {
                    st.z0(27, -1);
                } else {
                    st.z0(27, ((b10 - 64) * 5) + 160);
                }
                int i29 = i2 + 7;
                st.z0(30, (bArr[i29] >> 6) & 3);
                st.z0(29, (bArr[i29] >> 4) & 3);
                st.z0(32, (bArr[i29] >> 2) & 3);
                st.z0(31, (bArr[i29] >> 0) & 3);
                int i30 = i2 + 8;
                st.z0(95, (bArr[i30] >> 2) & 3);
                st.z0(93, (bArr[i30] >> 0) & 3);
                break;
            case 36:
                if (pt.a()) {
                    u0.d.R2(l0.c0.N0(bArr[i2 + 2] & 255));
                    int i31 = i2 + 3;
                    u0.d.S2(l0.c0.N0(bArr[i31] & 255));
                    u0.d.T2(l0.c0.N0(bArr[i31] & 255));
                    u0.d.U2(l0.c0.N0(bArr[i2 + 4] & 255));
                }
                break;
            case 37:
                if (pt.a()) {
                    u0.d.R2(l0.c0.N0(bArr[i2 + 2] & 255));
                    u0.d.S2(l0.c0.N0(bArr[i2 + 3] & 255));
                    u0.d.T2(l0.c0.N0(bArr[i2 + 4] & 255));
                    u0.d.U2(l0.c0.N0(bArr[i2 + 5] & 255));
                }
                break;
            case 38:
                if (pt.a()) {
                    int i32 = i2 + 2;
                    int i33 = bArr[i32] & 255;
                    int i34 = i2 + 3;
                    int i35 = bArr[i34] & 255;
                    int i36 = i2 + 4;
                    int i37 = bArr[i36] & 255;
                    int i38 = i2 + 5;
                    int i39 = bArr[i38] & 255;
                    if (i33 == 0 && i35 == 0 && i37 == 0 && i39 == 0) {
                        u0.d.C2(0);
                    } else if ((l0.c0.f13057g != i33 || l0.c0.f13058h != i35 || l0.c0.f13059i != i37 || l0.c0.f13060j != i39) && u0.b.f17342o == 0) {
                        u0.d.C2(1);
                        l0.c0.f13061k = 4;
                        l0.b0.b(l0.c0.f13062l);
                    }
                    l0.c0.f13057g = i33;
                    l0.c0.f13058h = i35;
                    l0.c0.f13059i = i37;
                    l0.c0.f13060j = i39;
                    u0.d.D2(l0.c0.N0(bArr[i32] & 255));
                    u0.d.E2(l0.c0.N0(bArr[i34] & 255));
                    u0.d.F2(l0.c0.N0(bArr[i36] & 255));
                    u0.d.G2(l0.c0.N0(bArr[i38] & 255));
                }
                break;
            case 39:
                int i40 = i2 + 2;
                st.z0(103, (bArr[i40] >> 1) & 1);
                st.z0(104, (bArr[i40] >> 0) & 1);
                st.z0(105, bArr[i40] & 3);
                break;
            case 40:
                int i41 = bArr[i2 + 2] & 255;
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (i41 >> 6) & 1);
                    st.z0(1, (i41 >> 7) & 1);
                } else {
                    st.z0(2, (i41 >> 7) & 1);
                    st.z0(1, (i41 >> 6) & 1);
                }
                st.z0(4, (i41 >> 5) & 1);
                st.z0(3, (i41 >> 4) & 1);
                st.z0(0, (i41 >> 2) & 1);
                st.z0(5, (i41 >> 3) & 1);
                break;
            case 41:
                int i42 = i2 + 2;
                st.z0(107, (bArr[i42] >> 6) & 3);
                st.z0(108, (bArr[i42] >> 5) & 1);
                st.z0(109, (bArr[i42] >> 4) & 1);
                st.z0(110, (bArr[i42] >> 3) & 1);
                st.z0(111, (bArr[i42] >> 2) & 1);
                st.z0(112, (bArr[i42] >> 1) & 1);
                st.z0(113, (bArr[i42] >> 0) & 1);
                int i43 = i2 + 3;
                st.z0(114, (bArr[i43] >> 7) & 1);
                st.z0(115, (bArr[i43] >> 6) & 1);
                st.z0(116, (bArr[i43] >> 5) & 1);
                st.z0(117, (bArr[i43] >> 4) & 1);
                st.z0(118, (bArr[i43] >> 3) & 1);
                st.z0(155, (bArr[i43] >> 2) & 1);
                st.z0(156, (bArr[i43] >> 0) & 3);
                int i44 = i2 + 4;
                st.z0(119, (bArr[i44] >> 7) & 1);
                st.z0(120, (bArr[i44] >> 6) & 1);
                st.z0(121, (bArr[i44] >> 5) & 1);
                st.z0(122, (bArr[i44] >> 4) & 1);
                st.z0(123, (bArr[i44] >> 3) & 1);
                st.z0(124, (bArr[i44] >> 2) & 1);
                st.z0(125, (bArr[i44] >> 1) & 1);
                int i45 = i2 + 5;
                st.z0(126, (bArr[i45] >> 4) & 15);
                st.z0(127, (bArr[i45] >> 0) & 15);
                int i46 = i2 + 6;
                st.z0(128, (bArr[i46] >> 5) & 7);
                st.z0(129, (bArr[i46] >> 4) & 1);
                st.z0(130, (bArr[i46] >> 0) & 15);
                st.z0(131, (bArr[i2 + 7] >> 4) & 15);
                int i47 = i2 + 8;
                st.z0(132, (bArr[i47] >> 7) & 1);
                st.z0(133, (bArr[i47] >> 6) & 1);
                st.z0(134, (bArr[i47] >> 5) & 1);
                st.z0(135, (bArr[i47] >> 2) & 7);
                st.z0(146, (bArr[i47] >> 1) & 1);
                st.z0(157, (bArr[i47] >> 0) & 1);
                int i48 = i2 + 9;
                st.z0(136, (bArr[i48] >> 6) & 3);
                st.z0(137, (bArr[i48] >> 5) & 1);
                st.z0(138, (bArr[i48] >> 4) & 1);
                st.z0(139, (bArr[i48] >> 3) & 1);
                st.z0(158, (bArr[i48] >> 2) & 1);
                st.z0(159, (bArr[i48] >> 1) & 1);
                st.z0(160, (bArr[i48] >> 0) & 1);
                int i49 = i2 + 10;
                st.z0(140, (bArr[i49] >> 5) & 7);
                st.z0(141, (bArr[i49] >> 2) & 7);
                st.z0(142, (bArr[i49] >> 0) & 3);
                int i50 = i2 + 11;
                st.z0(143, (bArr[i50] >> 7) & 1);
                st.z0(145, (bArr[i50] >> 5) & 1);
                switch (pt.f9195c) {
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                        st.z0(144, (bArr[i50] >> 2) & 3);
                        st.z0(162, (bArr[i50] >> 0) & 3);
                        st.z0(161, (bArr[i50] >> 6) & 1);
                        int i51 = i2 + 12;
                        st.z0(163, (bArr[i51] >> 5) & 1);
                        st.z0(164, (bArr[i51] >> 4) & 1);
                        st.z0(165, (bArr[i51] >> 3) & 1);
                        st.z0(166, (bArr[i51] >> 2) & 1);
                        st.z0(167, (bArr[i51] >> 1) & 1);
                        int i52 = i2 + 13;
                        st.z0(168, (bArr[i52] >> 6) & 1);
                        st.z0(169, (bArr[i52] >> 5) & 1);
                        st.z0(170, (bArr[i52] >> 4) & 1);
                        st.z0(171, (bArr[i52] >> 3) & 1);
                        st.z0(172, (bArr[i52] >> 2) & 1);
                        st.z0(173, (bArr[i52] >> 0) & 3);
                        st.z0(174, (bArr[i2 + 14] >> 0) & 15);
                        break;
                    default:
                        st.z0(144, (bArr[i50] >> 6) & 1);
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f5074b.j();
        y0.g.f18089d.d(this.f5082j);
        y0.g.f18090e.d(this.f5082j);
        w0.e.f17810a.d(this.f5081i);
        w0.e.f17814e.d(this.f5081i);
        u0.c.f17388t.d(this.f5081i);
        u0.c.f17387s.d(this.f5081i);
        u0.c.f17369a.d(this.f5081i);
        st.r0(this.f5098z);
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
        st.r0(this.f5084l);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 175) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, -119, 2, iArr[0], iArr[1]);
        }
        if (i2 == 1) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, -57, 6, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5]);
            return;
        }
        if (i2 == 2) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            l0.b0.l0(25, 0);
            l0.b0.l0(25, 1);
            return;
        }
        if (i2 == 3) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            e3(iArr[0]);
            return;
        }
        if (i2 == 4) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, -121, 1, iArr[0]);
            return;
        }
        if (i2 == 1003) {
            a.f.p().t(LogType.CANBUS, "C_CHANGE_PANORAMA = " + iArr[0]);
            if (iArr.length > 0) {
                int i3 = pt.f9195c;
                if (i3 == 10) {
                    z.k.s(227, -122, 1, 1);
                    return;
                }
                if (i3 != 15 && i3 != 17 && i3 != 21 && i3 != 27 && i3 != 32) {
                    z.k.s(227, -116, 1, 1);
                    z.k.s(227, -116, 1, 0);
                    return;
                } else if (u0.b.f17342o == 0) {
                    st.a(1);
                    z.k.s(227, -120, 1, 1);
                    return;
                } else {
                    st.a(0);
                    z.k.s(227, -120, 1, 0);
                    return;
                }
            }
            return;
        }
        if (i2 != 1005) {
            return;
        }
        a.f.p().t(LogType.CANBUS, "C_CAMERA_MODE = " + iArr[0]);
        if (iArr.length > 0) {
            int i4 = pt.f9195c;
            if (i4 != 17 && i4 != 21 && i4 != 32) {
                int i5 = iArr[0];
                if (i5 == 0) {
                    z.k.s(227, -120, 1, 2);
                    return;
                }
                if (i5 == 1) {
                    z.k.s(227, -120, 1, 5);
                    return;
                } else if (i5 == 2) {
                    z.k.s(227, -120, 1, 3);
                    return;
                } else {
                    if (i5 != 3) {
                        return;
                    }
                    z.k.s(227, -120, 1, 4);
                    return;
                }
            }
            switch (iArr[0]) {
                case 1:
                    z.k.s(227, -120, 1, 2);
                    break;
                case 2:
                    z.k.s(227, -120, 1, 5);
                    break;
                case 3:
                    z.k.s(227, -120, 1, 3);
                    break;
                case 4:
                    z.k.s(227, -120, 1, 4);
                    break;
                case 5:
                    z.k.s(227, -120, 1, 17);
                    break;
                case 6:
                    z.k.s(227, -120, 1, 18);
                    break;
                case 7:
                    z.k.s(227, -120, 1, 19);
                    break;
                case 8:
                    z.k.s(227, -120, 1, 20);
                    break;
                case 9:
                    z.k.s(227, -120, 1, 21);
                    break;
                case 10:
                    z.k.s(227, -120, 1, 23);
                    break;
                case 11:
                    z.k.s(227, -120, 1, 22);
                    break;
                case 12:
                    z.k.s(227, -120, 1, 24);
                    break;
                case 13:
                    if (this.f5080h >= 17) {
                        z.k.s(227, -120, 1, 8);
                    }
                    break;
                case 14:
                    if (this.f5080h < 17) {
                        z.k.s(227, -120, 1, 8);
                    }
                    break;
            }
        }
    }

    public final void a3(int i2, int i3) {
        if (i3 == 0) {
            z.k.s(227, -57, 6, i2, 0, 0, 0, 0, 0);
        } else if (i3 == 1) {
            z.k.s(227, -57, 6, 0, i2, 0, 0, 0, 0);
        } else if (i3 == 2) {
            z.k.s(227, -57, 6, 0, 0, i2, 0, 0, 0);
        } else if (i3 == 3) {
            z.k.s(227, -57, 6, 0, 0, 0, i2, 0, 0);
        } else if (i3 == 4) {
            z.k.s(227, -57, 6, 0, 0, 0, 0, i2, 0);
        } else if (i3 == 5) {
            z.k.s(227, -57, 6, 0, 0, 0, 0, 0, i2);
        }
        a.i.a0(50L);
        z.k.s(227, -57, 6, 0, 0, 0, 0, 0, 0);
    }

    public final void b3(int i2) {
        int i3 = this.f5093u;
        if (i3 > 0) {
            int[] iArr = A;
            if (i3 >= iArr.length) {
                return;
            }
            int i4 = this.f5089q;
            z.k.s(227, 148, 5, iArr[i3], (i4 >> 16) & 255, (i4 >> 8) & 255, i4 & 255, i2);
        }
    }

    public void e3(int i2) {
        z.k.s(227, -117, 1, i2);
        if (this.f5074b.b(1, 0) != i2) {
            this.f5074b.g(1, i2);
        }
        st.z0(102, i2);
    }
}

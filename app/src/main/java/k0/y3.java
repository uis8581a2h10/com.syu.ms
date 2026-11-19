package k0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.videoeditor.MediaProperties;
import android.net.ProxyProperties;
import android.net.wifi.BatchedScanSettings;
import android.os.Bundle;
import android.os.SystemProperties;
import android.util.Log;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class y3 extends nt {
    public static int[] E = {0, 0, 7, 3, 8, 2, 6, 4, 5, 1, 9, 9, 9, 9, 9, 9, 9, 9, 9, 5, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12368b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f12372f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12369c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12370d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{6, 12}, new int[]{7, 2}, new int[]{9, 18}, new int[]{10, 26}, new int[]{11, 3}, new int[]{12, 4}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f12371e = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12373g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12374h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f12375i = new b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f12376j = new c();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f12377k = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f12378l = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f12379m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12380n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12381o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f12382p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f12383q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f12384r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f12385s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f12386t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f12387u = 255;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Runnable f12388v = new d();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f12389w = 0.0f;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f12390x = 255;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f12391y = 255;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Runnable f12392z = new e();
    public Runnable A = new f();
    public int B = -1;
    public boolean C = false;
    public String D = ProxyProperties.LOCAL_EXCL_LIST;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.B();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(y3.this.f12376j);
            y3.this.f12374h = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            y3 y3Var = y3.this;
            int i2 = y3Var.f12374h - 1;
            y3Var.f12374h = i2;
            if (i2 <= 0) {
                l0.b0.p0(y3Var.f12376j);
                y3.this.f12374h = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            int i3 = pt.f9191a;
            if (i3 == 65678 || i3 == 196750) {
                z.k.s(227, 144, 2, 127, 0);
                z.k.s(227, 144, 2, 40, 0);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            y3.this.c3();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            y3 y3Var = y3.this;
            if (y3Var.f12385s == 0) {
                y3Var.f12389w = u0.b.f17354s0;
                if ((y3.this.f12389w <= 22.5d && y3.this.f12389w >= 0.0f) || (y3.this.f12389w >= 337.5d && y3.this.f12389w <= 360.0f)) {
                    y3.this.f12391y = 7;
                } else if (y3.this.f12389w > 22.5d && y3.this.f12389w < 67.5d) {
                    y3.this.f12391y = 8;
                } else if (y3.this.f12389w >= 67.5d && y3.this.f12389w <= 112.5d) {
                    y3.this.f12391y = 1;
                } else if (y3.this.f12389w > 112.5d && y3.this.f12389w < 157.5d) {
                    y3.this.f12391y = 2;
                } else if (y3.this.f12389w >= 157.5d && y3.this.f12389w <= 202.5d) {
                    y3.this.f12391y = 3;
                } else if (y3.this.f12389w > 202.5d && y3.this.f12389w < 247.5d) {
                    y3.this.f12391y = 4;
                } else if (y3.this.f12389w >= 247.5d && y3.this.f12389w <= 292.5d) {
                    y3.this.f12391y = 5;
                } else if (y3.this.f12389w <= 292.5d || y3.this.f12389w >= 337.5d) {
                    y3.this.f12391y = 3;
                } else {
                    y3.this.f12391y = 6;
                }
                if (y3.this.f12391y != y3.this.f12390x) {
                    y3 y3Var2 = y3.this;
                    int i2 = y3Var2.f12380n * 10;
                    int i3 = y3Var2.f12379m * 10;
                    y3 y3Var3 = y3.this;
                    int i4 = y3Var3.f12382p;
                    z.k.s(227, -89, 17, y3Var2.f12391y, y3Var3.f12386t, y3Var3.f12385s, (i2 >> 24) & 255, (i2 >> 16) & 255, (i2 >> 8) & 255, i2 & 255, y3Var3.f12383q, (i3 >> 24) & 255, (i3 >> 16) & 255, (i3 >> 8) & 255, i3 & 255, 0, 0, i4 / BatchedScanSettings.MAX_INTERVAL_SEC, (i4 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60, y3.E[y3.this.f12384r]);
                    y3 y3Var4 = y3.this;
                    y3Var4.f12390x = y3Var4.f12391y;
                }
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z2;
            int i2 = h0.c.E;
            int i3 = 3;
            boolean z3 = true;
            boolean z4 = i2 == 5 || i2 == 3 || i2 == 4;
            switch (i2) {
                case 0:
                default:
                    i3 = 128;
                    break;
                case 1:
                case 2:
                case 6:
                    i3 = 129;
                    break;
                case 3:
                    break;
                case 4:
                    i3 = 1;
                    break;
                case 5:
                    i3 = 2;
                    break;
            }
            if (y3.this.B != i3) {
                y3.this.B = i3;
                z2 = true;
            } else {
                z2 = false;
            }
            if (y3.this.D.equals(h0.c.f2498h)) {
                z3 = z2;
            } else {
                y3.this.D = h0.c.f2498h;
                if (y3.this.D == null) {
                    y3.this.D = ProxyProperties.LOCAL_EXCL_LIST;
                    z3 = z2;
                }
            }
            if (z3) {
                if (y3.this.B != 0) {
                    y3 y3Var = y3.this;
                    y3Var.u3(y3Var.B, y3.this.D);
                }
                if (y3.this.C != z4) {
                    y3.this.C = z4;
                    y3.this.B = 0;
                }
            }
        }
    }

    public class g extends BroadcastReceiver {
        public g() {
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0044 A[Catch: Exception -> 0x012e, TryCatch #0 {Exception -> 0x012e, blocks: (B:5:0x0022, B:7:0x002c, B:11:0x0039, B:13:0x003d, B:14:0x0044, B:16:0x004b, B:18:0x0053, B:20:0x0061, B:22:0x0067, B:23:0x0092, B:25:0x009c, B:26:0x00a4, B:28:0x00ae, B:29:0x00cb, B:31:0x00d5, B:32:0x00de, B:34:0x00e8, B:35:0x00f1, B:37:0x00fb, B:39:0x0101, B:41:0x010c), top: B:46:0x0022 }] */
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
                                y3 y3Var = y3.this;
                                y3Var.f12386t = 1;
                                y3Var.f12385s = 1;
                                z2 = true;
                                break;
                            case 9:
                            case 11:
                            case 12:
                                y3 y3Var2 = y3.this;
                                y3Var2.f12386t = 0;
                                y3Var2.f12385s = 0;
                                z2 = true;
                                break;
                        }
                    } else {
                        y3 y3Var3 = y3.this;
                        y3Var3.f12386t = 0;
                        y3Var3.f12385s = 0;
                        z2 = true;
                    }
                }
                if (extras.getInt("KEY_TYPE") == 10001) {
                    if (!y3.this.f12378l.equals(extras.getString("NEXT_ROAD_NAME")) && extras.getString("NEXT_ROAD_NAME") != null) {
                        Log.d("LG", "NEXT_ROAD_NAME = " + y3.this.f12378l);
                        y3.this.f12378l = extras.getString("NEXT_ROAD_NAME");
                        y3 y3Var4 = y3.this;
                        y3Var4.b3(168, y3Var4.f12378l);
                    }
                    if (y3.this.f12380n != extras.getInt("SEG_REMAIN_DIS")) {
                        y3.this.f12380n = extras.getInt("SEG_REMAIN_DIS");
                    }
                    if (y3.this.f12379m != extras.getInt("ROUTE_REMAIN_DIS")) {
                        y3.this.f12379m = extras.getInt("ROUTE_REMAIN_DIS");
                        y3.this.f12383q = ((extras.getInt("ROUTE_ALL_DIS") - extras.getInt("ROUTE_REMAIN_DIS")) * 100) / extras.getInt("ROUTE_ALL_DIS");
                        z2 = true;
                    }
                    if (y3.this.f12381o != extras.getInt("CAR_DIRECTION")) {
                        y3.this.f12381o = extras.getInt("CAR_DIRECTION");
                        z2 = true;
                    }
                    if (y3.this.f12382p != extras.getInt("ROUTE_ALL_TIME")) {
                        y3.this.f12382p = extras.getInt("ROUTE_ALL_TIME");
                        z2 = true;
                    }
                    if (y3.this.f12384r != extras.getInt("ICON") && extras.getInt("KEY_TYPE") == 10001) {
                        y3.this.f12384r = extras.getInt("ICON");
                        z2 = true;
                    }
                }
                if (z2) {
                    y3.this.c3();
                    o1.j.e(o1.l.a(), y3.this.f12388v);
                    o1.j.b(o1.l.a(), y3.this.f12388v, 20000L);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        public /* synthetic */ g(y3 y3Var, a aVar) {
            this();
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 1;
        if (pt.f9195c == 5) {
            otVar.f8824a = new String[]{"com.syu.canbus"};
            o1.h.f16860a.a(this.f12392z, 1);
            this.f12372f = new g(this, null);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("AUTONAVI_STANDARD_BROADCAST_SEND");
            App.c().registerReceiver(this.f12372f, intentFilter);
            c3();
        } else {
            otVar.f8824a = new String[]{"com.syu.canbus"};
        }
        if (pt.a()) {
            l0.b0.b(this.f12371e);
            w0.e.f17810a.a(this.f12371e, 1);
            u0.c.f17369a.a(this.f12371e, 1);
            u0.c.f17387s.a(this.f12371e, 1);
            u0.c.f17388t.a(this.f12371e, 1);
        }
        h0.d.f2525c.a(this.A, 1);
        h0.d.f2523a.a(this.A, 1);
        u0.c.f17381m.a(this.f12375i, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2];
        if (b2 == 33) {
            if (pt.a() || (i4 = pt.f9191a) == 65678 || i4 == 196750) {
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f12369c = b3 & 255;
                int i7 = 0;
                while (true) {
                    iArr = this.f12370d;
                    if (i7 >= iArr.length) {
                        break;
                    }
                    int i8 = this.f12369c;
                    if (i8 == iArr[i7][0]) {
                        if (i8 == 0) {
                            break;
                        }
                        this.f12368b = i7;
                        break;
                    }
                    i7++;
                }
                int i9 = b4 & 255;
                if (i9 == 1) {
                    if (i7 < iArr.length) {
                        l0.b0.l0(iArr[i7][1], 0);
                        return;
                    }
                    return;
                } else {
                    if (i9 == 0) {
                        int i10 = this.f12368b;
                        if (i10 < iArr.length && i10 != 255) {
                            l0.b0.l0(iArr[i10][1], 1);
                        }
                        this.f12368b = 255;
                    }
                    return;
                }
            }
            return;
        }
        if (b2 == 48) {
            int i11 = pt.f9191a;
            if (i11 == 196750) {
                st.i(bArr[i2 + 2], bArr[i2 + 3], true, 9232);
                return;
            } else if (i11 == 65678) {
                st.i(bArr[i2 + 2], bArr[i2 + 3], true, 9829);
                return;
            } else {
                if (this.f12373g) {
                    return;
                }
                st.i(bArr[i2 + 2], bArr[i2 + 3], true, 8600);
                return;
            }
        }
        if (b2 == 82) {
            if (pt.f9191a == 131214) {
                int i12 = bArr[i2 + 2] & 255;
                int i13 = bArr[i2 + 3] & 255;
                if (i12 == 1 && i13 == 2) {
                    i13 = 0;
                }
                st.z0(99, i13);
                return;
            }
            return;
        }
        if (b2 == 104) {
            if (pt.f9191a == 65678) {
                int i14 = ((bArr[i2 + 3] & 255) << 8) | (bArr[i2 + 2] & 255);
                st.z0(1032, i14);
                st.z0(1032, i14);
                return;
            }
            return;
        }
        if (b2 == 106) {
            if (pt.f9191a == 65678) {
                st.z0(1031, ((bArr[i2 + 3] & 255) << 8) | (bArr[i2 + 2] & 255));
                return;
            }
            return;
        }
        if (b2 == 125) {
            int i15 = bArr[i2 + 2] & 255;
            if (i15 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i16 = i2 + 3;
                    l0.c0.b((bArr[i16] >> 3) & 1, (bArr[i16] >> 4) & 1, 0);
                    return;
                } else {
                    int i17 = i2 + 3;
                    l0.c0.a((bArr[i17] >> 3) & 1, (bArr[i17] >> 4) & 1, 0);
                    return;
                }
            }
            if (i15 == 3) {
                int i18 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i18);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i18}, null, null);
                return;
            } else {
                if (i15 != 8) {
                    return;
                }
                st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                this.f12373g = true;
                return;
            }
        }
        if (b2 == 127) {
            if (pt.f9191a == 65678) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
            return;
        }
        switch (b2) {
            case 38:
                if (pt.a() || (i5 = pt.f9191a) == 196750 || i5 == 65678) {
                    u0.d.R2(l0.c0.F0(bArr[i2 + 2] & 255));
                    u0.d.S2(l0.c0.F0(bArr[i2 + 3] & 255));
                    u0.d.T2(l0.c0.F0(bArr[i2 + 4] & 255));
                    u0.d.U2(l0.c0.F0(bArr[i2 + 5] & 255));
                }
                break;
            case 39:
                if (pt.a() || (i6 = pt.f9191a) == 196750 || i6 == 65678) {
                    int i19 = i2 + 2;
                    int i20 = bArr[i19] & 255;
                    int i21 = i2 + 3;
                    int i22 = bArr[i21] & 255;
                    int i23 = i2 + 4;
                    int i24 = bArr[i23] & 255;
                    int i25 = i2 + 5;
                    int i26 = bArr[i25] & 255;
                    if (i20 == 0 && i22 == 0 && i24 == 0 && i26 == 0) {
                        u0.d.C2(0);
                    } else if ((l0.c0.f13057g != i20 || l0.c0.f13058h != i22 || l0.c0.f13059i != i24 || l0.c0.f13060j != i26) && u0.b.f17342o == 0) {
                        u0.d.C2(1);
                        l0.c0.f13061k = 4;
                        l0.b0.b(l0.c0.f13062l);
                    }
                    l0.c0.f13057g = i20;
                    l0.c0.f13058h = i22;
                    l0.c0.f13059i = i24;
                    l0.c0.f13060j = i26;
                    u0.d.D2(l0.c0.F0(bArr[i19] & 255));
                    u0.d.E2(l0.c0.F0(bArr[i21] & 255));
                    u0.d.F2(l0.c0.F0(bArr[i23] & 255));
                    u0.d.G2(l0.c0.F0(bArr[i25] & 255));
                }
                break;
            case 40:
                byte b5 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b5 >> 7) & 1);
                    st.z0(2, (b5 >> 6) & 1);
                } else {
                    st.z0(1, (b5 >> 6) & 1);
                    st.z0(2, (b5 >> 7) & 1);
                }
                st.z0(3, (b5 >> 4) & 1);
                st.z0(4, (b5 >> 5) & 1);
                st.z0(5, (b5 >> 3) & 1);
                st.z0(0, (b5 >> 2) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f12375i);
        o1.y yVar = o1.h.f16860a;
        yVar.d(this.f12392z);
        l0.b0.p0(this.f12371e);
        w0.e.f17810a.d(this.f12371e);
        u0.c.f17369a.d(this.f12371e);
        u0.c.f17387s.d(this.f12371e);
        u0.c.f17388t.d(this.f12371e);
        yVar.d(this.f12392z);
        h0.d.f2525c.d(this.A);
        h0.d.f2523a.d(this.A);
        l0.b0.p0(this.f12376j);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 100) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0 && st.m0(iArr, 1)) {
            if (iArr[0] == 0) {
                iArr[0] = 2;
            }
            z.k.s(227, 131, 2, 1, iArr[0]);
        }
    }

    public final int a3(int i2) {
        if (i2 > 360) {
            i2 %= MediaProperties.HEIGHT_360;
        }
        if (i2 < 0) {
            i2 = 360 - Math.abs(i2 % MediaProperties.HEIGHT_360);
        }
        double d2 = i2;
        if ((d2 <= 22.5d && i2 >= 0) || (d2 >= 337.5d && i2 <= 360)) {
            return 7;
        }
        if (d2 > 22.5d && d2 < 67.5d) {
            return 8;
        }
        if (d2 >= 67.5d && d2 <= 112.5d) {
            return 1;
        }
        if (d2 > 112.5d && d2 < 157.5d) {
            return 2;
        }
        if (d2 >= 157.5d && d2 <= 202.5d) {
            return 3;
        }
        if (d2 > 202.5d && d2 < 247.5d) {
            return 4;
        }
        if (d2 < 247.5d || d2 > 292.5d) {
            return (d2 <= 292.5d || d2 >= 337.5d) ? 15 : 6;
        }
        return 5;
    }

    public final void b3(int i2, String str) {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        int[] iArr = new int[34];
        byte[] bytes = str.getBytes();
        iArr[0] = 227;
        iArr[1] = i2;
        iArr[2] = 31;
        int length = bytes.length <= 30 ? bytes.length : 30;
        for (int i3 = 0; i3 < length; i3++) {
            iArr[i3 + 4] = bytes[i3];
        }
        z.k.s(iArr);
    }

    public final void c3() {
        int i2 = this.f12384r;
        if (i2 <= 0 || i2 >= E.length) {
            return;
        }
        int i3 = this.f12380n * 10;
        int i4 = this.f12379m * 10;
        int i5 = this.f12382p;
        z.k.s(227, 167, 17, a3(this.f12381o), this.f12386t, this.f12385s, (i3 >> 24) & 255, (i3 >> 16) & 255, (i3 >> 8) & 255, i3 & 255, this.f12383q, (i4 >> 24) & 255, (i4 >> 16) & 255, (i4 >> 8) & 255, i4 & 255, 0, 0, i5 / BatchedScanSettings.MAX_INTERVAL_SEC, (i5 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60, E[this.f12384r]);
    }

    public final void u3(int i2, String str) {
        if (str == null) {
            return;
        }
        char[] charArray = str.toCharArray();
        int[] iArr = (i2 == 129 || i2 == 128) ? new int[8] : new int[charArray.length + 8];
        iArr[0] = -29;
        iArr[1] = -64;
        iArr[2] = 5;
        iArr[3] = 5;
        iArr[4] = (byte) i2;
        iArr[5] = 18;
        if (charArray.length > 0) {
            iArr[6] = 0;
            iArr[7] = 0;
            if (i2 != 129 && i2 != 128) {
                iArr[6] = 2;
                iArr[7] = charArray.length;
                iArr[2] = charArray.length + 5;
                for (int i3 = 0; i3 < str.length(); i3++) {
                    iArr[8 + i3] = charArray[i3];
                }
            }
        }
        z.k.s(iArr);
    }
}

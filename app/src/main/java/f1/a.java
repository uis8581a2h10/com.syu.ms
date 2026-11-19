package f1;

import android.net.ConnectivityManager;
import android.net.LinkQualityInfo;
import android.net.ProxyProperties;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TimedRemoteCaller;
import app.App;
import com.syu.jni.ToolsJni;
import com.syu.ms.R;
import java.io.File;
import o1.l0;
import o1.s0;
import o1.x;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class a extends q {
    public static String G0 = "2815S";
    public static int H0 = 2130903151;
    public static int I0 = 2130903145;
    public static int J0 = 2130903144;
    public static int K0 = 2130903146;
    public static int L0 = 2130903141;
    public static int M0 = 2130903142;
    public static int N0 = 2130903150;
    public static int O0 = 2130903149;
    public static int P0 = 2130903147;
    public static int Q0 = 2130903148;
    public boolean A0;
    public Runnable B0;
    public Runnable C0;
    public final Runnable D0;
    public final Runnable E0;
    public Runnable F0;
    public Handler P;
    public final boolean Q;
    public final String R;
    public final String S;
    public final String T;
    public final int U;
    public final int V;
    public final int W;
    public boolean X;
    public final int Y;
    public final int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f1920a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final int f1921b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final int[] f1922c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final SparseIntArray f1923d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final SparseIntArray f1924e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final SparseIntArray f1925f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final SparseIntArray f1926g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final SparseIntArray f1927h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final SparseIntArray f1928i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f1929j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final int f1930k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public l0 f1931l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public l0 f1932m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public l0 f1933n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public l0 f1934o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public l0 f1935p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public l0 f1936q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f1937r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f1938s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f1939t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f1940u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public q1.b f1941v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f1942w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final Runnable f1943x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final Runnable f1944y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f1945z0;

    /* JADX INFO: renamed from: f1.a$a, reason: collision with other inner class name */
    public class RunnableC0040a implements Runnable {
        public RunnableC0040a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f2196x) {
                return;
            }
            aVar.R();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.D();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1948a = -1;

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = this.f1948a;
            int i3 = u0.b.f17301a0;
            if (i2 != i3) {
                this.f1948a = i3;
                boolean z2 = i3 == 1;
                a aVar = a.this;
                if (aVar.A0 != z2) {
                    aVar.A0 = z2;
                    aVar.f2191s.removeCallbacks(aVar.f1944y0);
                    a aVar2 = a.this;
                    if (!aVar2.A0) {
                        aVar2.H(false);
                        return;
                    }
                    Handler handler = aVar2.f2191s;
                    if (handler != null) {
                        handler.postDelayed(aVar2.f1944y0, 600L);
                    }
                }
            }
        }
    }

    public class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1950a = -1;

        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = this.f1950a;
            int i3 = u0.b.f17318g;
            if (i2 != i3) {
                this.f1950a = i3;
                boolean z2 = i3 == 1;
                a aVar = a.this;
                if (aVar.A0 != z2) {
                    aVar.A0 = z2;
                    aVar.f2191s.removeCallbacks(aVar.f1944y0);
                    a aVar2 = a.this;
                    if (!aVar2.A0) {
                        aVar2.H(false);
                        return;
                    }
                    Handler handler = aVar2.f2191s;
                    if (handler != null) {
                        handler.postDelayed(aVar2.f1944y0, 600L);
                    }
                }
            }
        }
    }

    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1952a = false;

        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.e(a.G0, "==============================>> 2815 DataMain.sAccOn : " + u0.b.f17301a0 + " chipid : " + a.this.f2180h);
            boolean z2 = u0.b.f17301a0 == 1 && u0.b.f17315f == 1;
            if (this.f1952a != z2) {
                this.f1952a = z2;
                if (!z2) {
                    a.this.H(false);
                    return;
                }
                a aVar = a.this;
                Handler handler = aVar.f2191s;
                if (handler != null) {
                    handler.postDelayed(aVar.f1944y0, 600L);
                }
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.e(a.G0, " ========>>  flushParams  success!! ");
            if (a.this.f2190r) {
                u0.d.I3(137, 1);
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.P.removeCallbacks(this);
            a.this.P.postDelayed(this, 2000L);
            if (s0.l("img.read", false)) {
                s0.F("img.read", "false");
                int[] iArrA = s0.A(App.c(), R.raw.tp2815_mipi_4ch_720p4lane, 16);
                Log.e(a.G0, "==========>>> READ IIC DATA:");
                int length = iArrA.length / 2;
                for (int i2 = 0; i2 < length; i2++) {
                    int i3 = i2 * 2;
                    int i4 = iArrA[i3] & 255;
                    int iA = iArrA[i3 + 1];
                    if (i4 == 64) {
                        a.this.V(i4, iA);
                    } else if (i4 != 255) {
                        iA = a.this.A(i4);
                    }
                    Log.e(a.G0, String.format("[%02X - %02X]", Integer.valueOf(i4), Integer.valueOf(iA)));
                }
            }
        }
    }

    public a(int i2, p1.a aVar, int i3, Handler handler) {
        this(12, i2, aVar, i3, handler);
    }

    @Override // f1.q
    public int A(int i2) {
        return super.A(i2);
    }

    @Override // f1.q
    public boolean C(int i2, y.b bVar) {
        x xVarL2 = u0.i.l3().L2();
        if (!this.f1942w0 || i2 != 69) {
            return false;
        }
        Log.e("Signal", "   ==========>>>2815S register()  " + bVar + "  chipId : " + this.f2180h + " videoId: " + this.f2182j + " imageSignal: " + this.f2186n + " mSignalOn: " + this.f1939t0);
        if (xVarL2 != null) {
            xVarL2.G(bVar, i2, this.f1939t0, this.f2182j);
        }
        return true;
    }

    @Override // f1.q
    public void D() {
        super.D();
        this.f1939t0 = 0;
        if (this.f1942w0) {
            o.g().E(this.f2180h, this.f1939t0);
        }
        J(false);
        Log.e(G0, "==============================>> 2815 RESET Waiting onUEvent ");
        ToolsJni.cmd_33_reset_videoIc(this.f2180h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // f1.q
    public void H(boolean z2) {
        ?? r5 = z2;
        if (!this.f1945z0 && !this.A0) {
            r5 = z2;
            r5 = 0;
        }
        r5 = z2;
        Log.e(G0, " ========>>  setLoaded()  loaded: " + ((boolean) r5) + "  DataMain.sScreenOn = " + u0.b.f17318g);
        this.f2191s.removeCallbacks(this.E0);
        if (this.f2190r != r5) {
            this.f2190r = r5;
            s0.F("syu.imageic.inited", r5 != 0 ? "1" : "0");
            if (r5 == 0) {
                u0.d.I3(137, r5);
            }
        }
        if (r5 != 0) {
            this.f2191s.postDelayed(this.E0, 800L);
        }
    }

    @Override // f1.q
    public void I(boolean z2) {
        int i2;
        if (this.D) {
            Log.e(G0, "setReadyToReversing:  last readyToReversing  : " + this.f2196x + "    readyToReversing: " + z2);
        } else {
            Log.e(G0, this + " isSupportReversing:  " + this.D);
        }
        if (!this.D || this.f2196x == z2) {
            return;
        }
        R();
        this.f2196x = z2;
        boolean z3 = z2 && SystemProperties.getBoolean("persist.lesc.video.ignore", false);
        if (SystemClock.elapsedRealtime() > 50000) {
            i2 = z3 ? 0 : 2000;
        } else {
            i2 = ConnectivityManager.CONNECTIVITY_CHANGE_DELAY_DEFAULT;
        }
        this.f2187o = i2;
        if (z2) {
            this.f2198z = SystemClock.elapsedRealtime();
            S();
            return;
        }
        Log.e(G0, "   ==========>>> 003    reversing    :   HandlerMain.backcar(0);  chipid : " + this.f2180h);
        u0.d.C(0);
        if (!m()) {
            a();
        }
        Log.e(G0, "EXIT setReadyToReversing:  last readyToReversing  : " + this.f2196x + "    readyToReversing: " + z2 + "   recersingBeforeChannel : " + this.f2197y + " chipid : " + this.f2180h);
        if (this.f2197y != 0) {
            s0.C(150L);
            if (this.f2179g.contains(Integer.valueOf(this.f2197y))) {
                c(this.f2197y);
            }
            Q();
            this.f2197y = 0;
            this.f2198z = 2147483647L;
        }
    }

    @Override // f1.q
    public boolean M() {
        if (!this.f2190r) {
            D();
        }
        if (n()) {
            return true;
        }
        return this.f2190r;
    }

    @Override // f1.q
    public void Q() {
        if (this.f2189q) {
            return;
        }
        super.Q();
    }

    @Override // f1.q
    public void R() {
        if (u0.b.q4 == 0) {
            super.R();
        }
    }

    @Override // f1.q
    public void S() {
        Log.e(G0, "   ==========>>>syncReservingk()    loaded : " + this.f2190r + " readyToReversing: " + this.f2196x + " chip id = " + this.f2180h + " type : " + this.G);
        if (this.D) {
            if (!this.f2190r) {
                p();
            }
            if (this.f2196x) {
                if (!m()) {
                    this.f2197y = this.f2181i;
                    Log.e(G0, "  closeVideo 000");
                    R();
                    a();
                    c(E());
                }
                Q();
            }
        }
    }

    @Override // f1.q
    public void T(int i2, int i3) {
        if (i2 == 0) {
            i2 = 10;
        }
        super.T(i2, i3);
    }

    @Override // f1.q
    public int W(int i2, int i3, int i4) {
        return super.W(i2, i3, i4);
    }

    public synchronized boolean X(int i2) {
        boolean zQ;
        q.b bVar;
        if (this.f2194v) {
            return false;
        }
        if (i2 != -1) {
            s0.F("persist.syu.camera360.format", ProxyProperties.LOCAL_EXCL_LIST + i2);
        }
        boolean z2 = s0.m("persist.syu.ahd360", 1) == 1;
        Log.e(G0, "flushNtscPal  ntcsPal: " + i2 + "   i2cInvalid: " + this.f2194v + " ahd : " + z2);
        if (i2 == 0) {
            Log.e(G0, "flushNtscPal  NOR_CVBS_NTSC");
            zQ = q(s0.A(App.c(), P0, 16));
        } else if (i2 == 1) {
            Log.e(G0, "flushNtscPal  NOR_CVBS_PAL");
            zQ = q(s0.A(App.c(), Q0, 16));
        } else if (i2 == 2) {
            String str = G0;
            StringBuilder sb = new StringBuilder();
            sb.append("flushNtscPal ");
            sb.append(z2 ? "AHD_720P_25FPS" : "TVI_720P_25FPS");
            Log.e(str, sb.toString());
            zQ = q(s0.A(App.c(), z2 ? H0 : I0, 16));
        } else if (i2 == 3) {
            String str2 = G0;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("flushNtscPal ");
            sb2.append(z2 ? "AHD_720P_30FPS" : "TVI_720P_30FPS");
            Log.e(str2, sb2.toString());
            zQ = q(s0.A(App.c(), z2 ? J0 : K0, 16));
        } else if (i2 == 6) {
            Log.e(G0, "flushNtscPal  TVI_1080P_25FPS");
            zQ = q(s0.A(App.c(), z2 ? N0 : O0, 16));
        } else if (i2 == 7) {
            Log.e(G0, "flushNtscPal  TVI_1080P_30FPS");
            zQ = q(s0.A(App.c(), z2 ? L0 : M0, 16));
        } else if (i2 != 13) {
            String str3 = G0;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("flushNtscPal ");
            sb3.append(z2 ? "AHD_720P_25FPS" : "TVI_720P_25FPS");
            Log.e(str3, sb3.toString());
            zQ = q(s0.A(App.c(), H0, 16));
        } else {
            Log.e(G0, "flushNtscPal  NOR_AHD_DVD_NTSC");
            zQ = q(s0.A(App.c(), H0, 16));
        }
        if (zQ && (bVar = this.J) != null) {
            bVar.a(this, i2);
        }
        if (zQ) {
            e0(i2);
            this.f1937r0 = 0;
            u0.c.P.c(Integer.valueOf(i2));
        }
        return zQ;
    }

    public int Y(int i2) {
        int i3;
        synchronized (this.f2193u) {
            if (n()) {
                return 1;
            }
            V(64, i2 & 255);
            int iA = A(1) & 255;
            int i4 = this.f1924e0.get(i2, 0);
            int iC = s0.c(i4, 1);
            int iC2 = s0.c(i4, 0);
            if ((iA & 112) == 112) {
                if (iC < 3) {
                    iC++;
                }
                if (iC2 > 0) {
                    iC2--;
                }
            } else if ((iA & 96) == 96) {
                if (iC2 < 3) {
                    iC2++;
                }
                if (iC > 0) {
                    iC--;
                }
            } else if (iC > 0 || iC2 > 0) {
                if (iC == 3) {
                    iC = 0;
                } else if (iC > 0) {
                    iC--;
                }
                if (iC2 == 3) {
                    iC2 = 0;
                } else if (iC2 > 0) {
                    iC2--;
                }
            }
            this.f1924e0.put(i2, s0.x(iC, iC2));
            if (iC < 3 || iC2 > 0) {
                i3 = (iC2 < 3 || iC > 0) ? 0 : -1;
            } else {
                i3 = 1;
            }
            l0 l0Var = null;
            if (i2 == 0) {
                l0Var = this.f1933n0;
            } else if (i2 == 1) {
                l0Var = this.f1934o0;
            } else if (i2 == 2) {
                l0Var = this.f1935p0;
            } else if (i2 == 3) {
                l0Var = this.f1936q0;
            }
            if (l0Var != null && l0Var.c(1000)) {
                l0Var.a();
                Log.e(G0, "  hasSignalOfCameraAt()   index :" + i2 + " imagType :  " + this.f2181i + " last  imagFormat :  " + this.f2183k + " tmp signalOn : " + this.X + " colorCnt :  " + iC + " blackWhiteCnt : " + iC2 + String.format("    0x01 REG : %03X   0x03 REG : %03X", Integer.valueOf(iA), Integer.valueOf(A(3))) + " loaded:" + this.f2190r);
            }
            return i3;
        }
    }

    public final boolean Z(int i2) {
        return i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 6 || i2 == 7;
    }

    @Override // f1.q, e1.l
    public void a() {
        super.a();
        this.f2181i = 10;
    }

    public final int a0() {
        int iM = s0.m("persist.syu.camera360.format", 6);
        this.f2183k = iM;
        if (iM != 2 && iM != 6 && iM != 7 && iM != 3) {
            this.f2183k = 2;
        }
        return this.f2183k;
    }

    @Override // f1.q, e1.l
    public void b() {
        super.b();
        this.f1937r0 = 0;
        this.f1938s0 = 0;
    }

    public int b0(int i2) {
        int iC0;
        if (n()) {
            return this.f2183k;
        }
        synchronized (this.f2193u) {
            V(64, i2 & 255);
            int i3 = 3;
            int iA = A(3);
            int i4 = iA & 7;
            switch (i4) {
                case 0:
                    i3 = 5;
                    break;
                case 1:
                    i3 = 4;
                    break;
                case 2:
                    i3 = 7;
                    break;
                case 3:
                    i3 = 6;
                    break;
                case 4:
                    break;
                case 5:
                    i3 = 2;
                    break;
                case 6:
                    i3 = ((A(1) >> 2) & 1) != 0 ? 1 : 0;
                    break;
                case 7:
                default:
                    i3 = -1;
                    break;
            }
            iC0 = c0(i2, i3);
            int i5 = this.f1926g0.get(i2, -1);
            if (this.f1932m0.c(1000)) {
                Log.e(G0, String.format("index: %02X ntcsPal : %02X", Integer.valueOf(i2), Integer.valueOf(iA)) + "  flag = " + i4 + " format : " + iC0);
            }
            if (iC0 != i5) {
                this.f1926g0.put(i2, iC0);
            }
        }
        return iC0;
    }

    @Override // f1.q, e1.l
    public synchronized void c(int i2) {
        super.c(i2);
        Log.e(G0, "==============>>  openVideo  channel: " + i2);
        if (this.f2181i != i2) {
            this.f2181i = i2;
        }
        if (!this.f2190r) {
            p();
        }
    }

    public int c0(int i2, int i3) {
        int i4 = this.f1926g0.get(i2, -1);
        int i5 = this.f1928i0.get(i2, -1);
        int i6 = 0;
        int i7 = this.f1927h0.get(i2, 0);
        if (i4 == i3) {
            this.f1928i0.delete(i2);
            i3 = i4;
        } else if (i3 == i5) {
            int i8 = i7 + 1;
            if (i8 >= 3) {
                this.f1928i0.delete(i2);
            } else {
                i3 = i4;
                i6 = i8;
            }
        } else {
            this.f1928i0.put(i2, i3);
            i3 = i4;
            i6 = 1;
        }
        this.f1927h0.put(i2, i6);
        return i3;
    }

    @Override // f1.q, e1.l
    public void d() {
        Handler handler = this.f2191s;
        if (handler != null) {
            handler.removeCallbacks(this.f1944y0);
        }
        super.d();
    }

    public void d0(boolean z2) {
        this.f1942w0 = z2;
    }

    public final void e0(int i2) {
        q.c cVar = this.f2174b.get(i2);
        if (cVar == null || !cVar.a()) {
            return;
        }
        String strZ = z();
        if (g.f.n(12)) {
            strZ = this.f2180h == 0 ? "sys.fyt.main.vc_" : "sys.fyt.sub.vc_";
        }
        s0.F(strZ + "a.w", cVar.f2200a + ProxyProperties.LOCAL_EXCL_LIST);
        s0.F(strZ + "a.h", cVar.f2201b + ProxyProperties.LOCAL_EXCL_LIST);
        s0.F(strZ + "b.w", cVar.f2200a + ProxyProperties.LOCAL_EXCL_LIST);
        s0.F(strZ + "b.h", cVar.f2201b + ProxyProperties.LOCAL_EXCL_LIST);
        s0.F(strZ + "c.w", cVar.f2200a + ProxyProperties.LOCAL_EXCL_LIST);
        s0.F(strZ + "c.h", cVar.f2201b + ProxyProperties.LOCAL_EXCL_LIST);
        s0.F(strZ + "d.w", cVar.f2200a + ProxyProperties.LOCAL_EXCL_LIST);
        s0.F(strZ + "d.h", cVar.f2201b + ProxyProperties.LOCAL_EXCL_LIST);
    }

    public boolean f0(int i2) {
        boolean z2;
        synchronized (this.f2193u) {
            V(64, i2 & 255);
            z2 = true;
            if (((A(1) >> 7) & 1) != 0) {
                z2 = false;
            }
        }
        return z2;
    }

    @Override // e1.l
    public void h(int i2, int i3, int i4, int i5) {
        if (n() || this.f2194v || !this.f2190r) {
            return;
        }
        synchronized (this.f2193u) {
            V(64, i2 & 255);
            V(16, i3 & 255);
            V(17, i5 & 255);
            V(18, i4 & 255);
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00a3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    @Override // f1.q
    public int k() {
        int i2;
        int iKeyAt;
        if (!this.f2190r) {
            return 0;
        }
        if (u0.b.q4 == 0) {
            R();
            return 0;
        }
        int[] iArr = new int[4];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int[] iArr2 = this.f1922c0;
            if (i3 >= iArr2.length) {
                break;
            }
            int iY = Y(iArr2[i3]);
            if (f0(this.f1922c0[i3])) {
                iArr[i5] = this.f1922c0[i3];
                i5++;
            }
            if (iY == 1) {
                i4 |= 1 << i3;
            }
            i3++;
        }
        this.f1939t0 = i4;
        this.X = i5 >= 1;
        SparseIntArray sparseIntArray = new SparseIntArray();
        int i6 = this.f2183k;
        if (i6 != -1) {
            sparseIntArray.put(i6, i5);
            i2 = i5;
        } else {
            i2 = 0;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < i5; i8++) {
            int iB0 = b0(iArr[i8]);
            if (iB0 != -1 && Z(iB0)) {
                i7++;
                int i9 = this.f2183k;
                if (iB0 != i9) {
                    if (i9 != -1) {
                        sparseIntArray.put(i9, sparseIntArray.get(i9, 0) - 1);
                    }
                    sparseIntArray.put(iB0, sparseIntArray.get(iB0, 0) + 1);
                }
            }
        }
        if (i2 == 0) {
            i2 = i7;
        }
        if (i2 > 0) {
            int i10 = 0;
            iKeyAt = -1;
            for (int i11 = 0; i11 < sparseIntArray.size(); i11++) {
                int iValueAt = sparseIntArray.valueAt(i11);
                if (iValueAt > i10) {
                    iKeyAt = sparseIntArray.keyAt(i11);
                    i10 = iValueAt;
                }
            }
            if (i10 * 2 <= i2) {
                iKeyAt = -1;
            }
        } else {
            iKeyAt = -1;
        }
        if (this.f1932m0.c(1000)) {
            Log.e(G0, " checkSignal activeCnt : " + i5 + " validReads : " + i7 + " voteTotal : " + i2 + " format : " + iKeyAt + " imagFormat : " + this.f2183k + " signalOn : " + this.X);
        }
        if (iKeyAt != -1 && this.f2183k != iKeyAt) {
            this.f2183k = iKeyAt;
            this.f1938s0 = 0;
            Log.e(G0, "  CHECK SIGNAL  SURE : imagType : " + this.f2181i + "  imagFormat : " + this.f2183k + "  signalOn : " + this.X + "  loaded : " + this.f2190r);
            X(iKeyAt);
        }
        ?? r1 = i5 >= 1 ? 1 : 0;
        if (this.f1932m0.c(1000)) {
            this.f1932m0.a();
            Log.e(G0, " checkSignal hasSignal : " + ((boolean) r1) + " signalFlag : " + i4 + " format : " + iKeyAt + " imagFormat : " + this.f2183k + " fixCount : " + this.f1938s0);
        }
        return r1;
    }

    @Override // f1.q
    public boolean m() {
        Log.e(G0, "   ==========>>> reverseId() : " + E() + " videoId : " + this.f2182j + " chipid : " + this.f2180h);
        return E() == this.f2182j;
    }

    @Override // f1.q
    public void p() {
        int i2;
        if (n()) {
            return;
        }
        this.f2186n = true;
        a0();
        H(X(this.f2183k));
        if (!this.f2190r) {
            Log.e(G0, " ========>>  flushParams  error " + this.f2183k + " loaded:" + this.f2190r);
            this.f2183k = -1;
            return;
        }
        if (!m() && (i2 = this.f2181i) != 0) {
            a();
            c(i2);
        }
        S();
        if (this.f2190r && !this.f2196x && u0.b.q4 == 1) {
            Q();
            Log.e(G0, " ========>>  flushParams  check Start");
            this.f2191s.postDelayed(this.f1943x0, TimedRemoteCaller.DEFAULT_CALL_TIMEOUT_MILLIS);
        }
    }

    @Override // f1.q
    public boolean q(int[] iArr) {
        boolean z2;
        if (iArr == null || iArr.length < 2) {
            throw new RuntimeException("flushParams  data is NULL  or  data  size < 2 !!!! ");
        }
        Log.e(G0, "flushParams =============>> i2cInvalid : " + this.f2194v);
        if (this.f2194v) {
            return false;
        }
        synchronized (this.f2193u) {
            int length = iArr.length / 2;
            Log.e(G0, "flushParams  START  data  length = " + iArr.length);
            int i2 = 0;
            z2 = true;
            while (i2 < length) {
                int i3 = i2 * 2;
                int i4 = iArr[i3];
                int i5 = iArr[i3 + 1];
                int iV = V(i4, i5);
                boolean z3 = iV >= 0;
                Log.e(G0, String.format("[ %02X,  %02X]", Integer.valueOf(i4), Integer.valueOf(i5)) + "  result : " + z3 + " ret : " + iV);
                if (!z3) {
                    z2 = z3;
                    break;
                }
                i2++;
                z2 = z3;
            }
            if (z2) {
                z2 = V(64, 3) >= 0;
            }
            Log.e(G0, "flushParams  END  data  length = " + iArr.length + " result:" + z2 + " imagFormat: " + this.f2183k);
        }
        return z2;
    }

    @Override // f1.q, java.lang.Runnable
    public void run() {
        if (this.f2191s == null || !this.f2189q) {
            return;
        }
        this.f2191s.removeCallbacks(this);
        int iK = k();
        int i2 = 0;
        boolean z2 = iK == 1;
        boolean z3 = n() || z2;
        this.f2186n = z3;
        if (z3 && this.D && this.f2196x && this.f2198z != LinkQualityInfo.UNKNOWN_LONG && z2) {
            Log.e(G0, "  001  ==========>>>    reversing    :   HandlerMain.backcar(1);  chipid : " + this.f2180h);
            u0.d.C(1);
            a.f.p().t(LogType.REVERSING, "ENTER REVERSING  ===  HAS SIGNAL");
            Log.e(G0, "ENTER REVERSING HAS SIGNAL setReadyToReversing:  last readyToReversing  : " + this.f2196x + "    readyToReversing: " + this.f2196x + "   recersingBeforeChannel : " + this.f2197y + " chipid : " + this.f2180h);
            this.f2198z = LinkQualityInfo.UNKNOWN_LONG;
        }
        if (this.D && this.f2196x && SystemClock.elapsedRealtime() - this.f2198z >= this.f2187o) {
            this.f2183k = -1;
            Log.e(G0, "  imagFormat 002");
            p();
            Q();
            Log.e(G0, "   ==========>>>002    reversing    :   HandlerMain.backcar(1);  chipid : " + this.f2180h);
            u0.d.C(1);
            a.f.p().t(LogType.REVERSING, "ENTER REVERSING  ===  CHECK TIMEOUT");
            Log.e(G0, "ENTER REVERSING CHECK TIMEOUT setReadyToReversing:  last readyToReversing  : " + this.f2196x + "    readyToReversing: " + this.f2196x + "   recersingBeforeChannel : " + this.f2197y + " chipid : " + this.f2180h);
            this.f2198z = LinkQualityInfo.UNKNOWN_LONG;
        }
        o.g().D(this.f2180h, this.f2189q ? this.f2183k : -1);
        if (this.f1942w0) {
            o.g().E(this.f2180h, this.f2189q ? this.f1939t0 : 0);
        } else {
            o oVarG = o.g();
            int i3 = this.f2180h;
            if (this.f2189q && iK != 0) {
                i2 = 1;
            }
            oVarG.E(i3, i2);
        }
        if (this.f2189q) {
            this.f2191s.postDelayed(this, this.f2175c);
        }
    }

    public a(int i2, int i3, p1.a aVar, int i4, Handler handler) {
        super(i2, i3, aVar, i4, handler);
        this.P = null;
        this.Q = true;
        this.R = "persist.syu.camera360.format";
        this.S = "persist.syu.ahd360";
        this.T = "sys.syu.debug.camera";
        this.U = 16;
        this.V = 18;
        this.W = 17;
        this.X = false;
        this.Y = 3;
        this.Z = 2;
        this.f1920a0 = 0;
        this.f1921b0 = 1;
        this.f1922c0 = new int[]{2, 3, 1, 0};
        this.f1923d0 = new SparseIntArray();
        this.f1924e0 = new SparseIntArray();
        this.f1925f0 = new SparseIntArray();
        this.f1926g0 = new SparseIntArray();
        this.f1927h0 = new SparseIntArray();
        this.f1928i0 = new SparseIntArray();
        this.f1929j0 = 4;
        this.f1930k0 = 1000;
        this.f1931l0 = new l0();
        this.f1932m0 = new l0();
        this.f1933n0 = new l0();
        this.f1934o0 = new l0();
        this.f1935p0 = new l0();
        this.f1936q0 = new l0();
        this.f1937r0 = 0;
        this.f1938s0 = 0;
        this.f1939t0 = 0;
        this.f1940u0 = false;
        this.f1941v0 = null;
        this.f1942w0 = false;
        this.f1943x0 = new RunnableC0040a();
        this.f1944y0 = new b();
        this.f1945z0 = false;
        this.A0 = false;
        this.B0 = new c();
        this.C0 = new d();
        this.D0 = new e();
        this.E0 = new f();
        this.F0 = new g();
        int iM = s0.m("persist.syu.fourcamera2.truck", 4);
        this.f1945z0 = s0.l("persist.syu.360_power.independent", false);
        if (iM == 2) {
            this.f1929j0 = 2;
        }
        this.G = i2;
        this.f2182j = 10;
        this.f2184l = a0();
        Handler handler2 = new Handler(Looper.getMainLooper());
        this.P = handler2;
        handler2.post(this.F0);
        if (!this.f1945z0) {
            u0.c.f17381m.a(this.B0, 1);
            u0.c.f17373e.a(this.C0, 1);
        }
        this.f1940u0 = new File("/sdcard/test_360").exists();
    }
}

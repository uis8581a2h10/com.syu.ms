package com.android.fmradio;

import android.hardware.Camera;
import android.net.ProxyProperties;
import android.net.wifi.WifiEnterpriseConfig;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import app.App;
import base.Configure;
import com.google.gson.Gson;
import com.syu.ms.R;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import o1.h0;
import o1.s0;
import o1.x;
import z.k;

/* JADX INFO: loaded from: classes.dex */
public class b implements w0.g {
    public static int X = 10;
    public static int Y = 18;
    public static int Z = 0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static int f726a0 = 100;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static int f727b0 = 47;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static int f728c0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static int f729d0 = 100;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static int f730e0 = -1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static int f731f0 = 0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static int f732g0 = 1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static int f733h0 = 2;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static int f734i0 = 5;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static b f735j0;
    public boolean A;
    public boolean B;
    public boolean C;
    public int D;
    public RdsTextChars E;
    public final Object F;
    public h G;
    public i H;
    public i I;
    public i J;
    public g K;
    public Handler L;
    public long M;
    public FmNative N;
    public h0 O;
    public boolean P;
    public int Q;
    public final Runnable R;
    public final Runnable S;
    public final Runnable T;
    public final Runnable U;
    public Runnable V;
    public final Runnable W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile int f736a = f730e0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f737b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f738c = 8750;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f739d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f740e = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f741f = 65536;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f742g = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f743h = Z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f744i = f728c0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f745j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f746k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f747l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f748m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public SparseArray<h.a> f749n = new SparseArray<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public SparseIntArray f750o = new SparseIntArray();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f751p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f752q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.android.fmradio.a.C0017a f753r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public com.android.fmradio.a f754s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f755t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f756u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f757v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f758w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f759x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f760y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f761z;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            y0.j.a3().h3(0, 0);
        }
    }

    /* JADX INFO: renamed from: com.android.fmradio.b$b, reason: collision with other inner class name */
    public class RunnableC0018b implements Runnable {
        public RunnableC0018b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            y0.j jVarA3 = y0.j.a3();
            if (jVarA3 == null || jVarA3.g3(0)) {
                return;
            }
            jVarA3.h3(1, 0);
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f764a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f765b = -1;

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f764a = u0.b.f17315f == 1 && u0.b.f17301a0 == 1 && u0.b.f17318g != 0;
            b.this.L.removeCallbacks(this);
            boolean z2 = this.f764a;
            if (z2) {
                b bVar = b.this;
                if (!bVar.P) {
                    bVar.o0();
                    b bVar2 = b.this;
                    if (bVar2.P) {
                        return;
                    }
                    bVar2.L.postDelayed(this, 800L);
                    return;
                }
            }
            if (z2) {
                return;
            }
            b bVar3 = b.this;
            if (bVar3.P) {
                bVar3.R();
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = b.this;
            bVar.L.post(bVar.T);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.R();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f736a != b.f730e0) {
                b.this.n0();
            }
            Handler handler = b.this.L;
            if (handler != null) {
                handler.removeCallbacks(this);
                b.this.L.postDelayed(this, 1000L);
            }
        }
    }

    public class g extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f770b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f771c;

        public g() {
            super();
            this.f770b = b.this.f741f;
            this.f771c = false;
            this.f771c = b.this.e0(b.this.f737b);
        }

        public boolean a() {
            Log.e("NativeRadio", "Scan Channel stop!! mState : " + b.this.f736a);
            b.this.L.removeCallbacks(this);
            if (b.this.f736a == b.f730e0) {
                return false;
            }
            w0.f.z(0);
            if (b.this.f736a == b.f731f0) {
                return false;
            }
            b.this.G0(this.f770b);
            b.this.f736a = b.f731f0;
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = b.this.f736a;
            int i3 = b.f732g0;
            if (i2 != i3) {
                b.this.f736a = i3;
            }
            w0.f.z(1);
            b.this.L.removeCallbacks(this);
            if (this.f771c) {
                int i4 = this.f770b;
                int i5 = 65536;
                if (i4 >= 65536 && i4 < (b.this.f751p + 65536) - 1) {
                    i5 = i4 + 1;
                }
                this.f770b = i5;
            } else {
                int i6 = this.f770b;
                this.f770b = (i6 < 0 || i6 >= (b.this.f752q + 0) - 1) ? 0 : i6 + 1;
            }
            h.a aVar = b.this.f749n.get(this.f770b, null);
            Log.e("NativeRadio", "Scan Channel nextId : " + this.f770b + " station: " + aVar);
            if (aVar != null) {
                b bVar = b.this;
                bVar.E0(aVar.f2465c, false, bVar.f736a == b.f732g0, true);
                w0.f.f(aVar.f2464b);
            }
            int i7 = this.f770b;
            b bVar2 = b.this;
            if (i7 == bVar2.f741f) {
                a();
            } else if (bVar2.f736a == b.f732g0) {
                b.this.L.postDelayed(this, 3000L);
            }
        }
    }

    public class h extends j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f773b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f774c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f775d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f776e;

        public h(int i2, float f2) {
            super();
            this.f773b = 1;
            this.f775d = true;
            this.f776e = -1;
            this.f773b = i2;
            this.f774c = f2;
        }

        public boolean a() {
            if (b.this.f736a == b.f730e0) {
                return false;
            }
            b.this.L.removeCallbacks(this);
            this.f775d = false;
            Log.e("NativeRadio", "-------------- remove SearchRunner : " + this + " mState : " + b.this.f736a);
            if (b.this.f736a == b.f731f0) {
                return false;
            }
            b.this.N.opStopScan();
            Log.e("NativeRadio", "-------------- opStopScan SearchRunner : " + this);
            b.this.f736a = b.f731f0;
            w0.f.A(0);
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f775d) {
                int i2 = (int) (b.this.e0(this.f773b) ? this.f774c / 10.0f : this.f774c);
                w0.f.A(1);
                boolean zG = b.this.G(this.f773b, i2);
                Log.e("NativeRadio", "-------------------->>>>  SearchRunner start: " + i2 + " result: " + zG);
                if (zG) {
                    b bVar = b.this;
                    bVar.z(bVar.e0(this.f773b) ? 65536 : 0);
                } else {
                    b bVar2 = b.this;
                    bVar2.B0(bVar2.f738c);
                }
            }
        }
    }

    public class i extends h {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Boolean f778g;

        public i(b bVar, float f2, boolean z2) {
            this(f2, Boolean.valueOf(z2), 6);
        }

        @Override // com.android.fmradio.b.h
        public boolean a() {
            if (b.this.f736a == b.f730e0) {
                return false;
            }
            b.this.L.removeCallbacks(this);
            Log.e("NativeRadio", "-------------- remove SeekStationRunner : " + this + " cmdId: " + this.f776e + " mState : " + b.this.f736a);
            if (b.this.f736a == b.f731f0) {
                return false;
            }
            b.this.N.opStopScan();
            Log.e("NativeRadio", "-------------- opStopScan SeekStationRunner : " + this + " cmdId: " + this.f776e);
            b.this.f736a = b.f731f0;
            return true;
        }

        public void b() {
            b.this.L.removeCallbacks(this);
            c(20000L);
        }

        public void c(long j2) {
            Log.e("NativeRadio", "---->> Seek Task:" + this + " id: : " + this.f776e + " isEnable:" + this.f775d + " delay time: " + j2);
            b.this.L.postDelayed(this, j2);
        }

        /* JADX WARN: Code duplicated, block: B:63:0x0130  */
        @Override // com.android.fmradio.b.h, java.lang.Runnable
        public void run() {
            boolean z2;
            if (this.f775d && u0.b.D == 1) {
                b bVar = b.this;
                int i2 = bVar.f738c;
                float f2 = i2 > 5000 ? ((i2 * 10) + 2) / 1000.0f : i2;
                bVar.L.removeCallbacks(this);
                int i3 = this.f776e;
                if (i3 == 28) {
                    b bVar2 = b.this;
                    if (!bVar2.f761z) {
                        bVar2.B0(bVar2.f738c);
                        return;
                    }
                }
                if (i3 == 29) {
                    b bVar3 = b.this;
                    if (!bVar3.A) {
                        bVar3.B0(bVar3.f738c);
                        return;
                    }
                }
                Log.e("NativeRadio", "---->> SeekStationRunner startFreq : " + this.f774c + " cmdid : " + this.f776e + "  task:" + this);
                b bVar4 = b.this;
                float[] fArrS = bVar4.S(bVar4.f737b, f2, this.f778g, this.f776e);
                StringBuilder sb = new StringBuilder();
                sb.append("---->> findStation stations : ");
                sb.append(fArrS == null ? WifiEnterpriseConfig.EMPTY_VALUE : Integer.valueOf(fArrS.length));
                sb.append(" isEnable: ");
                sb.append(this.f775d);
                sb.append(" ptySeekRunner: ");
                sb.append(b.this.I);
                Log.e("NativeRadio", sb.toString());
                if (s0.g(fArrS, 0)) {
                    int i4 = (int) (fArrS[0] < 2000.0f ? fArrS[0] * 100.0f : fArrS[0]);
                    Log.e("NativeRadio", "---->> findStation findStation : " + i4);
                    b.this.C0(i4, true);
                    if (this.f776e != 28) {
                        b bVar5 = b.this;
                        if (bVar5.f761z) {
                            this.f775d = false;
                            if (bVar5.H == null) {
                                bVar5.H = new i(bVar5, bVar5.f738c, 28);
                            }
                            b.this.H.c(20000L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (this.f775d) {
                    int i5 = this.f776e;
                    boolean z3 = i5 == 29 && b.this.J == null;
                    boolean z4 = i5 == 6 && b.this.I == null;
                    if (i5 == 28) {
                        b bVar6 = b.this;
                        if (bVar6.I == null && bVar6.J == null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    if (z3 || z4 || z2) {
                        b bVar7 = b.this;
                        bVar7.B0(bVar7.f738c);
                    }
                    if (u0.b.D == 1) {
                        b bVar8 = b.this;
                        if (bVar8.f761z && this.f776e == 28) {
                            if (bVar8.H == this) {
                                b();
                                return;
                            }
                            this.f775d = false;
                            bVar8.H = new i(bVar8, bVar8.f738c, 28);
                            b.this.H.c(20000L);
                        }
                    }
                }
            }
        }

        public i(b bVar, float f2, int i2) {
            this(f2, null, i2);
        }

        public i(float f2, Boolean bool, int i2) {
            super(b.this.f737b, f2);
            this.f778g = null;
            this.f778g = bool;
            this.f776e = i2;
        }
    }

    public class j implements Runnable {
        public j() {
        }
    }

    public b() {
        com.android.fmradio.a aVar = com.android.fmradio.a.f713f;
        com.android.fmradio.a aVar2 = com.android.fmradio.a.f718k;
        this.f753r = new com.android.fmradio.a.C0017a(aVar, aVar2);
        this.f754s = new com.android.fmradio.a(0, 0, 0);
        this.f755t = false;
        this.f756u = false;
        this.f757v = false;
        this.f758w = true;
        this.f759x = false;
        this.f760y = false;
        this.f761z = false;
        this.A = false;
        this.B = false;
        this.C = false;
        this.D = 0;
        this.E = null;
        this.F = new Object();
        this.G = null;
        this.H = null;
        this.I = null;
        this.J = null;
        this.K = null;
        this.L = null;
        this.M = 0L;
        this.N = null;
        this.O = null;
        this.P = false;
        this.Q = 4;
        this.R = new a();
        this.S = new RunnableC0018b();
        this.T = new c();
        this.U = new d();
        this.V = new e();
        this.W = new f();
        X = Configure.Property.RADIO_LOC_FM_SENS_OFFSET.d(X);
        HandlerThread handlerThread = new HandlerThread("radio_work_thread");
        handlerThread.start();
        this.f753r = new com.android.fmradio.a.C0017a(aVar, aVar2);
        this.f754s = new com.android.fmradio.a(0, 0, 0);
        this.L = new Handler(handlerThread.getLooper());
        this.O = new h0("native_radio");
        this.N = FmNative.getInstance();
    }

    public static b j0() {
        if (f735j0 == null) {
            f735j0 = new b();
        }
        return f735j0;
    }

    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    @Override // w0.g
    public void A(int i2) {
        if (K()) {
            ?? r1 = 0;
            if (i2 == 1) {
                r1 = 1;
            } else if (i2 == 2) {
                r1 = !this.f747l;
            }
            if (this.f747l != r1) {
                this.f747l = r1;
                w0.f.k(r1);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    public void A0(int i2) {
        ?? r1 = i2 != 1 ? 0 : 1;
        this.C = r1;
        w0.f.y(r1);
    }

    @Override // w0.g
    public void B() {
        if (this.J != null && this.f736a == f733h0) {
            this.L.removeCallbacks(this.J);
            this.J.a();
            s0.C(150L);
            this.J = null;
            return;
        }
        if (N() && O() && M() && P()) {
            i iVar = new i(this, this.f738c, false);
            this.J = iVar;
            iVar.c(200L);
        }
    }

    public void B0(int i2) {
        C0(i2, true);
    }

    @Override // w0.g
    public void C(int i2) {
        if (i2 == 0) {
            k.s(1, 0, 98);
            return;
        }
        if (i2 == 1) {
            k.s(1, 0, 99);
        } else {
            if (i2 != 2) {
                return;
            }
            if (w0.d.C == 0) {
                C(1);
            } else {
                C(0);
            }
        }
    }

    public final void C0(int i2, boolean z2) {
        D0(i2, false, z2);
    }

    public void D0(int i2, boolean z2, boolean z3) {
        boolean zE0 = e0(this.f737b);
        int i3 = zE0 ? 65536 : 0;
        int i4 = zE0 ? this.f751p : this.f752q;
        int i5 = this.f741f;
        int i6 = i5 - i3;
        if (i6 >= 0 && i6 < i4) {
            int i7 = i6;
            do {
                h.a aVar = this.f749n.get(i3 + i7, null);
                if (aVar != null && aVar.f2465c == i2) {
                    G0(aVar.f2464b);
                    break;
                } else if (z3) {
                    i7++;
                    if (i7 >= i4) {
                        i7 = 0;
                    }
                } else {
                    i7--;
                    if (i7 < 0) {
                        i7 = i4 - 1;
                    }
                }
            } while (i7 != i6);
        } else {
            Log.e("NativeRadio", "---->> toFreq skip channel match : mChannelId=" + i5 + " startId=" + i3 + " cnt=" + i4 + " offset=" + i6);
        }
        E0(i2, z2, false, true);
    }

    public void E0(int i2, boolean z2, boolean z3, boolean z4) {
        i iVar;
        i iVar2;
        if (!z2) {
            Log.e("NativeRadio", "---->> toFreq : " + i2 + " seeking:" + z2 + " searching:" + z3 + " mState : " + this.f736a);
        }
        if (z2) {
            this.M = SystemClock.elapsedRealtime();
        }
        boolean z5 = this.f761z && this.H != null;
        if (!z2 && !z3) {
            O();
            N();
            L();
            M();
            P();
            if (z5 && (iVar2 = this.H) != null) {
                iVar2.b();
            }
        }
        if (z2 || z3 || this.f736a == f731f0) {
            com.android.fmradio.a aVar = this.f754s;
            int iMax = Math.max(aVar.f719a, Math.min(aVar.f720b, i2));
            if (!z2 && this.f738c != iMax) {
                this.f738c = iMax;
                this.O.q((this.f742g * 100) + 5 + (this.f737b * 10), iMax);
            } else if (z2) {
                if (z5) {
                    this.H.b();
                }
                if (z4) {
                    this.f738c = iMax;
                    this.O.q((this.f742g * 100) + 5 + (this.f737b * 10), iMax);
                } else if (this.f738c == this.f739d) {
                    this.f739d = 0;
                }
            }
            w0.f.h(iMax);
            if (!z2 || this.f736a == f731f0) {
                boolean z6 = this.f738c == this.f739d;
                if (z3 && z5 && (iVar = this.H) != null) {
                    iVar.b();
                }
                if (z6) {
                    return;
                }
                if (SystemClock.elapsedRealtime() - this.M > 300 && !y0.j.a3().g3(0)) {
                    k0();
                    s0.C(100L);
                }
                this.N.setFreq(iMax);
                this.f739d = iMax;
                F0();
            }
        }
    }

    public final void F0() {
        this.L.removeCallbacks(this.R);
        this.L.postDelayed(this.R, 300L);
    }

    public boolean G(int i2, int i3) {
        boolean z2;
        boolean z3;
        Log.e("NativeRadio", "autoScan ------------------->>>> start_freq " + i3);
        if (this.f736a == f730e0) {
            return false;
        }
        this.f736a = f734i0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean zT0 = i2 >= 4 ? t0(i2, i3, arrayList, arrayList2) : (i3 >= 740 || this.f736a != f734i0) ? t0(i2, i3, arrayList, arrayList2) : t0(i2, 875, arrayList, arrayList2);
        Log.e("NativeRadio", "autoScan -------->>>> fmList.size() " + arrayList.size() + "  amList.size() : " + arrayList2.size());
        if (!arrayList.isEmpty() || !arrayList2.isEmpty()) {
            int size = this.f749n.size();
            if (!arrayList.isEmpty()) {
                for (int i4 = 0; i4 < size; i4++) {
                    h.a aVar = new h.a(this.f749n.valueAt(i4));
                    if (f0(aVar.f2465c)) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z3 = false;
                                break;
                            }
                            h.a aVar2 = (h.a) it.next();
                            if (aVar2.f2464b == aVar.f2464b) {
                                aVar = new h.a(aVar2);
                                z3 = true;
                                break;
                            }
                        }
                        if (!z3) {
                            aVar.f2465c = 8750;
                            aVar.f2466d = 0;
                        }
                        Log.e("NativeRadio", "----->>> fm station:  " + aVar);
                        H0(aVar);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                for (int i5 = 0; i5 < size; i5++) {
                    h.a aVar3 = new h.a(this.f749n.valueAt(i5));
                    if (!f0(aVar3.f2465c)) {
                        Iterator it2 = arrayList2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z2 = false;
                                break;
                            }
                            h.a aVar4 = (h.a) it2.next();
                            if (aVar4.f2464b == aVar3.f2464b) {
                                aVar3 = new h.a(aVar4);
                                z2 = true;
                                break;
                            }
                        }
                        if (!z2) {
                            aVar3.f2465c = 522;
                            aVar3.f2466d = 0;
                        }
                        Log.e("NativeRadio", "----->>> fm station:  " + aVar3);
                        H0(aVar3);
                    }
                }
            }
            T();
            w0.e.f17813d.c();
            s0();
        }
        if (this.f736a != f734i0) {
            return false;
        }
        this.f736a = f731f0;
        w0.f.A(0);
        return zT0;
    }

    public final void G0(int i2) {
        if (this.f741f != i2) {
            this.f741f = i2;
            this.O.q(6, i2);
            w0.f.f(i2);
            Log.e("NativeRadio", "---->> updateChannel channel: " + i2);
        }
    }

    public void H(int i2) {
        int i3;
        com.android.fmradio.a aVar;
        if (i2 < 0 || i2 >= 2) {
            i3 = (i2 < 65536 || i2 >= 65539) ? 1 : (i2 - 65536) + 1;
        } else {
            i3 = i2 + 0 + 4;
        }
        Log.e("NativeRadio", "---->> band2Local mBand = " + this.f737b + " to localBand = " + i3 + " to UI value: " + i2);
        if (i3 != this.f737b) {
            this.f737b = i3;
            this.O.q(3, i3);
            this.O.e(3);
            G0(e0(this.f737b) ? 65536 : 0);
            w0.f.e(i2);
            if (!e0(this.f737b)) {
                aVar = this.f753r.f724b;
            } else if (this.f753r.f725c.b()) {
                com.android.fmradio.a.C0017a c0017a = this.f753r;
                int i4 = c0017a.f725c.f719a;
                com.android.fmradio.a aVar2 = c0017a.f723a;
                aVar = new com.android.fmradio.a(i4, aVar2.f720b, aVar2.f721c);
            } else {
                aVar = this.f753r.f723a;
            }
            if (aVar.equals(this.f754s)) {
                return;
            }
            this.f754s = aVar;
            w0.f.J(16, aVar.f719a, aVar.f720b, aVar.f721c, aVar.f722d);
            int iH = this.O.h((this.f742g * 100) + 5 + (this.f737b * 10), this.f754s.f719a);
            this.f738c = iH;
            B0(iH);
        }
    }

    public void H0(h.a aVar) {
        int iIndexOfKey = this.f749n.indexOfKey(aVar.f2464b);
        boolean z2 = iIndexOfKey < 0;
        this.f750o.put(aVar.f2464b, aVar.f2465c);
        if (!z2) {
            z2 = this.f749n.valueAt(iIndexOfKey).f2465c != aVar.f2465c;
        }
        if (z2) {
            this.f749n.put(aVar.f2464b, aVar);
            Log.e("NativeRadio", "updateChannel station: " + aVar);
            w0.f.J(4, aVar.f2464b, aVar.f2465c);
            w0.f.I(14, aVar.f2464b, aVar.f2467e);
        }
    }

    public int I(int i2) {
        if (i2 >= 1 && i2 <= 3) {
            return 65536 + (i2 - 1);
        }
        if (i2 < 4 || i2 > 5) {
            return 65536;
        }
        return (i2 + 0) - 4;
    }

    public int J(int i2, String str, int i3) {
        Bundle bundle = new Bundle();
        bundle.putInt(str, i3);
        return this.N.systemCtrl(i2, bundle, null);
    }

    public boolean K() {
        boolean z2 = false;
        boolean z3 = (N() && O() && L() && M()) ? false : true;
        if (!z3) {
            if (this.f761z && this.H != null) {
                z2 = true;
            }
            if (z2) {
                if (w0.d.f17801r == 1) {
                    this.H.a();
                }
                s0.C(150L);
                this.H.b();
            } else {
                P();
            }
        }
        return !z3;
    }

    public boolean L() {
        if (this.f736a == f730e0) {
            return false;
        }
        i iVar = this.J;
        if (iVar == null) {
            return true;
        }
        this.L.removeCallbacks(iVar);
        this.J.a();
        this.J = null;
        s0.C(150L);
        return true;
    }

    public boolean M() {
        if (this.f736a == f730e0) {
            return false;
        }
        i iVar = this.I;
        if (iVar == null) {
            return true;
        }
        this.L.removeCallbacks(iVar);
        this.I.a();
        this.I = null;
        s0.C(150L);
        return true;
    }

    public boolean N() {
        if (this.f736a == f730e0) {
            return false;
        }
        g gVar = this.K;
        if (gVar == null) {
            return true;
        }
        this.L.removeCallbacks(gVar);
        this.K.a();
        this.K = null;
        s0.C(150L);
        return true;
    }

    public boolean O() {
        if (this.f736a == f730e0) {
            return false;
        }
        h hVar = this.G;
        if (hVar == null) {
            return true;
        }
        this.L.removeCallbacks(hVar);
        this.G.a();
        this.G = null;
        s0.C(150L);
        return true;
    }

    public boolean P() {
        if (this.f736a == f730e0) {
            return false;
        }
        i iVar = this.H;
        if (iVar == null) {
            return true;
        }
        this.L.removeCallbacks(iVar);
        this.H.a();
        s0.C(150L);
        return true;
    }

    public void Q(boolean z2) {
        i iVar;
        Log.e("NativeRadio", "-------------->>> checkTaTask enable : " + z2);
        if (!z2 && (iVar = this.H) != null) {
            if (w0.d.f17801r == 1) {
                P();
            } else {
                this.L.removeCallbacks(iVar);
            }
            this.H = null;
            return;
        }
        if (z2) {
            K();
            Log.e("NativeRadio", "-------------->>> 01 checkTaTask enable : " + z2);
            i iVar2 = this.H;
            if (iVar2 == null || !iVar2.f775d) {
                this.H = new i(this, this.f738c, 28);
            }
            this.H.c(300L);
        }
    }

    public boolean R() {
        K();
        y0.h.Y(4096, true);
        s0.C(200L);
        boolean zCloseDev = this.N.closeDev(0);
        this.f736a = f730e0;
        s0.C(100L);
        y0.h.Y(4096, false);
        Log.e("NativeRadio", "---->> closeRadio result: " + zCloseDev);
        this.P = false;
        w0.f.m(0);
        return zCloseDev;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final float[] S(int i2, float f2, Boolean bool, int i3) {
        if (this.f736a == f730e0) {
            return new float[]{-1.0f, -1.0f};
        }
        Log.e("NativeRadio", "---->> findStation band : " + i2 + " startFreq:" + f2 + " up:" + bool + " type:" + i3 + " mState: " + this.f736a);
        this.f736a = f733h0;
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        bundle.putFloat("startfreq", f2);
        if (bool != null) {
            bundle.putInt("isup", bool.booleanValue() ? 1 : 0);
        }
        bundle.putInt("sensitivity", i2 >= 4 ? this.f744i : W());
        if (i2 > 3) {
            bundle.putInt("isuseam", 1);
        }
        this.N.systemCtrl(i3, bundle, bundle2);
        float[] floatArray = bundle2.getFloatArray("freqrssi");
        Log.e("NativeRadio", "---->> findStation fRet : " + Arrays.toString(floatArray) + " mState: " + this.f736a);
        if (this.f736a != f733h0) {
            return null;
        }
        this.f736a = f731f0;
        return floatArray;
    }

    public final synchronized void T() {
        int size = this.f749n.size();
        this.f751p = 0;
        this.f752q = 0;
        for (int i2 = 0; i2 < size; i2++) {
            if (65536 <= this.f749n.keyAt(i2)) {
                this.f751p++;
            } else {
                this.f752q++;
            }
        }
    }

    public String U(int[] iArr, String str, String str2) {
        String str3;
        synchronized (this.F) {
            str3 = ProxyProperties.LOCAL_EXCL_LIST;
            if (!s0.h(iArr, 0) || s0.t(str)) {
                try {
                    str3 = new String(s0.r(iArr), str2);
                } catch (Exception unused) {
                }
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                RdsTextChars.CharTable charTable = null;
                for (RdsTextChars.CharTable charTable2 : this.E.tables) {
                    if (s0.j(charTable2.table, str)) {
                        charTable = charTable2;
                        break;
                    }
                }
                if (charTable != null) {
                    for (int i2 : iArr) {
                        stringBuffer.append(charTable.a(String.format("%02X", Integer.valueOf(i2))));
                    }
                }
                str3 = stringBuffer.toString();
            }
        }
        return str3;
    }

    public int V() {
        return this.f746k ? f727b0 : this.f744i;
    }

    public int W() {
        int i2 = this.f746k ? Y : this.f743h;
        return this.f747l ? i2 + X : i2;
    }

    public int[] X(int i2, String str) {
        Bundle bundle = new Bundle();
        this.N.systemCtrl(i2, null, bundle);
        byte[] byteArray = bundle.getByteArray(str);
        return (byteArray == null || byteArray.length <= 0) ? new int[0] : s0.e(byteArray);
    }

    public boolean Y() {
        int iC0 = c0(22, "rdsonoff", -1);
        Log.e("NativeRadio", "------------------>>>  getRdsEnable  ret: " + iC0);
        if (iC0 == -1) {
            return s0.j(Camera.Parameters.FLASH_MODE_ON, s0.o("persist.fyt.fm.rdsstate", ProxyProperties.LOCAL_EXCL_LIST));
        }
        return iC0 == 1;
    }

    public String Z() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        int iSystemCtrl = this.N.systemCtrl(31, bundle, bundle2);
        String strU = ProxyProperties.LOCAL_EXCL_LIST;
        if (iSystemCtrl == 0) {
            bundle2.getInt("TextSize");
            try {
                byte[] byteArray = bundle2.getByteArray("Text");
                if (byteArray != null) {
                    strU = U(s0.e(byteArray), FmService.rdsTable, "ascii");
                }
            } catch (Exception unused) {
            }
        }
        Log.e("NativeRadio", "------------>>> RdsText : " + strU);
        return strU;
    }

    @Override // w0.g
    public void a() {
        this.L.removeCallbacks(this.U);
        u0.c.f17371c.a(this.U, 0);
        u0.c.f17381m.a(this.U, 0);
        u0.c.f17373e.a(this.U, 1);
    }

    public String a0(int i2) {
        boolean zF0 = f0(i2);
        String strU = ProxyProperties.LOCAL_EXCL_LIST;
        if (!zF0) {
            return ProxyProperties.LOCAL_EXCL_LIST;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("freq", i2);
        Bundle bundle2 = new Bundle();
        int iSystemCtrl = this.N.systemCtrl(32, bundle, bundle2);
        if (iSystemCtrl == 0) {
            try {
                byte[] byteArray = bundle2.getByteArray("FreqPSname");
                Log.e("NativeRadio", "=====>>> getRdsText freq: " + i2 + " ret: " + iSystemCtrl + " FmService.rdsTable: " + FmService.rdsTable + " codes: " + Arrays.toString(byteArray));
                if (byteArray != null) {
                    strU = U(s0.e(byteArray), FmService.rdsTable, "ascii");
                }
            } catch (Exception unused) {
            }
        }
        Log.e("NativeRadio", "=====>>> getRdsText freq: " + i2 + " ret: " + iSystemCtrl + " RdsText result: " + strU);
        return strU;
    }

    @Override // w0.g
    public void b() {
        this.L.removeCallbacks(this.U);
        u0.c.f17371c.d(this.U);
        u0.c.f17381m.d(this.U);
        u0.c.f17373e.d(this.U);
        this.L.post(this.V);
    }

    public int b0(int i2, String str) {
        return c0(i2, str, 0);
    }

    @Override // w0.g
    public void c() {
        G0(l0());
        z(this.f741f);
    }

    public int c0(int i2, String str, int i3) {
        Bundle bundle = new Bundle();
        this.N.systemCtrl(i2, null, bundle);
        return bundle.getInt(str, i3);
    }

    @Override // w0.g
    public void d() {
        int iMin;
        if (K()) {
            if (e0(this.f737b) && this.f753r.f725c.b() && this.f753r.f725c.a(this.f738c)) {
                int i2 = this.f738c;
                com.android.fmradio.a aVar = this.f753r.f725c;
                int i3 = aVar.f719a;
                iMin = i2 <= i3 ? com.android.fmradio.a.f713f.f720b : Math.max(i3, Math.min(aVar.f720b, i2 - aVar.f721c));
            } else {
                com.android.fmradio.a aVar2 = this.f754s;
                int i4 = aVar2.f719a;
                int i5 = this.f738c;
                iMin = i4 >= i5 ? aVar2.f720b : Math.min(aVar2.f720b, Math.max(i4, i5 - aVar2.f721c));
                if (e0(this.f737b) && this.f753r.f725c.b() && !com.android.fmradio.a.f715h.a(iMin)) {
                    iMin = this.f753r.f725c.f720b;
                }
            }
            B0(iMin);
        }
    }

    public int d0(int i2, boolean z2) {
        int i3 = z2 ? 65536 + i2 : i2 + 0;
        Log.e("NativeRadio", ">>> indexLocal2Ui index : " + i2 + " to ui station id: " + i3);
        return i3;
    }

    @Override // w0.g
    public void e(int i2) {
        if (K()) {
            B0(i2);
        }
    }

    public boolean e0(int i2) {
        return i2 <= 3;
    }

    @Override // w0.g
    public void f(int i2) {
        if (K() && i2 >= 0 && i2 < this.Q && this.f742g != i2) {
            q0(i2);
        }
    }

    public boolean f0(int i2) {
        return i2 >= com.android.fmradio.a.f714g.f719a && i2 <= com.android.fmradio.a.f713f.f720b;
    }

    @Override // w0.g
    public void g() {
        G0(p0());
        z(this.f741f);
    }

    public boolean g0() {
        return this.P;
    }

    @Override // w0.g
    public void h() {
        if (this.J != null && this.f736a == f733h0) {
            this.L.removeCallbacks(this.J);
            this.J.a();
            s0.C(150L);
            this.J = null;
            return;
        }
        if (N() && O() && M() && P()) {
            i iVar = new i(this, this.f738c, true);
            this.J = iVar;
            iVar.c(200L);
        }
    }

    public void h0() {
        this.f742g = this.O.h(4, s0.m("ro.fyt.area", 2));
        this.f737b = this.O.h(3, 1);
        q0(this.f742g);
        this.f746k = w0.d.f17806w == 1;
        boolean z2 = this.f755t && s0.j(s0.o("persist.fyt.fm.rdsstate", ProxyProperties.LOCAL_EXCL_LIST), Camera.Parameters.FLASH_MODE_ON);
        this.f759x = z2;
        this.f761z = z2 && b0(26, "TAconfig") == 1;
        this.f760y = b0(26, "AFconfig") == 1;
        Log.e("NativeRadio", "---->> NativeRadio  isRdsEnable: " + this.f759x + "  isRdsTaEnable : " + this.f761z);
        Y = s0.m("ro.fyt.fmsens", Y);
        f727b0 = s0.m("ro.fyt.amsens", f727b0);
        this.Q = s0.m("persist.fyt.radio.area.size", 4);
        this.f743h = this.O.h(2, Y);
        this.f744i = this.O.h(1, f727b0);
        Log.e("NativeRadio", "---->> NativeRadio  mFmSens: " + this.f743h + "  mAmSens : " + this.f744i);
        this.f738c = this.O.h((this.f742g * 100) + 5 + (this.f737b * 10), 8750);
        this.f741f = this.O.h(6, e0(this.f737b) ? 65536 : 0);
        this.f745j = this.O.h(8, 0);
        w0.f.e(I(this.f737b));
    }

    @Override // w0.g
    public void i() {
        int iMax;
        if (K()) {
            if (e0(this.f737b) && this.f753r.f725c.b() && this.f753r.f725c.a(this.f738c)) {
                int i2 = this.f738c;
                com.android.fmradio.a aVar = this.f753r.f725c;
                int i3 = aVar.f720b;
                iMax = i2 >= i3 ? com.android.fmradio.a.f713f.f719a : Math.max(aVar.f719a, Math.min(i3, i2 + aVar.f721c));
            } else {
                int i4 = this.f738c;
                com.android.fmradio.a aVar2 = this.f754s;
                int i5 = aVar2.f720b;
                iMax = i4 >= i5 ? aVar2.f719a : Math.max(aVar2.f719a, Math.min(i5, i4 + aVar2.f721c));
            }
            B0(iMax);
        }
    }

    public final void i0() {
        synchronized (this.F) {
            InputStream inputStreamOpenRawResource = null;
            try {
                inputStreamOpenRawResource = App.c().getResources().openRawResource(R.raw.rds_chars_table);
                this.E = (RdsTextChars) new Gson().fromJson((Reader) new BufferedReader(new InputStreamReader(inputStreamOpenRawResource)), RdsTextChars.class);
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                if (inputStreamOpenRawResource != null) {
                    inputStreamOpenRawResource.close();
                }
            } catch (Throwable th) {
                if (inputStreamOpenRawResource != null) {
                    try {
                        inputStreamOpenRawResource.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
            if (this.E != null) {
                Log.e("NativeRadio", "---->> RdsTextChars size : " + this.E.tables.size());
                for (RdsTextChars.CharTable charTable : this.E.tables) {
                    charTable.b();
                    Log.e("NativeRadio", "---->> RdsTextChar : " + charTable);
                }
            } else {
                Log.e("NativeRadio", "---->> RdsTextChars is NULL ");
            }
        }
    }

    @Override // w0.g
    public void j(int i2) {
        if (K()) {
            h.a aVar = new h.a(this.f738c, 0);
            aVar.f2464b = i2;
            if (!s0.t(this.f740e)) {
                aVar.f2467e = this.f740e;
            }
            Log.e("NativeRadio", "saveChannel station: " + aVar);
            H0(aVar);
            s0();
        }
    }

    @Override // w0.g
    public void k() {
        if (this.f736a == f730e0) {
            return;
        }
        if (this.K != null) {
            N();
            return;
        }
        if (P() && O() && L() && M()) {
            Log.e("NativeRadio", "----------------->>> scan");
            g gVar = new g();
            this.K = gVar;
            this.L.postDelayed(gVar, 300L);
        }
    }

    public final void k0() {
        this.L.removeCallbacks(this.S);
        this.L.postDelayed(this.S, 0L);
    }

    @Override // w0.g
    public void l(int i2, int i3) {
        if (i2 == 0) {
            if (i3 >= 0) {
                com.android.fmradio.a aVar = this.f754s;
                if (i3 <= aVar.f722d) {
                    B0((int) ((i3 * (aVar.f720b - aVar.f719a)) / aVar.f721c));
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 1) {
            com.android.fmradio.a aVar2 = this.f754s;
            if (i3 < aVar2.f719a || i3 > aVar2.f720b) {
                return;
            }
            B0(i3);
            return;
        }
        if (i2 != 3) {
            return;
        }
        com.android.fmradio.a aVar3 = this.f754s;
        if (i3 < aVar3.f719a || i3 > aVar3.f720b) {
            return;
        }
        B0(i3);
    }

    public int l0() {
        boolean zE0 = e0(this.f737b);
        int i2 = this.f741f;
        if (zE0) {
            if (i2 < 65536 || i2 >= (this.f751p + 65536) - 1) {
                return 65536;
            }
            return i2 + 1;
        }
        if (i2 < 0 || i2 >= (this.f752q + 0) - 1) {
            return 0;
        }
        return i2 + 1;
    }

    @Override // w0.g
    public boolean m(y.b bVar, int i2) {
        x xVarL2 = w0.i.X2().L2();
        if (i2 == 4) {
            int size = this.f749n.size();
            for (int i3 = 0; i3 < size; i3++) {
                h.a aVarValueAt = this.f749n.valueAt(i3);
                if (aVarValueAt != null) {
                    xVarL2.G(bVar, i2, aVarValueAt.f2464b, aVarValueAt.f2465c);
                }
            }
        } else {
            if (i2 != 14) {
                return false;
            }
            int size2 = this.f749n.size();
            for (int i4 = 0; i4 < size2; i4++) {
                h.a aVarValueAt2 = this.f749n.valueAt(i4);
                if (aVarValueAt2 != null) {
                    xVarL2.E(bVar, i2, aVarValueAt2.f2464b, aVarValueAt2.f2467e);
                }
            }
        }
        return true;
    }

    public void m0() {
        w0.f.x(Z());
    }

    @Override // w0.g
    public void n(int i2) {
        if (this.f755t && this.f759x) {
            int i3 = i2 == 1 ? 1 : 0;
            int iB0 = b0(26, "AFconfig");
            Log.e("NativeRadio", "---->> rdsAfEnable: to value: " + i2 + " toVar: " + i3 + " state: " + iB0);
            if (i3 != iB0) {
                w0.f.q(i3);
                this.f760y = i3 == 1;
                J(24, "configdata", i3);
            }
        }
    }

    public void n0() {
        if (e0(this.f737b)) {
            int i2 = 0;
            if (b0(19, "isforcemono") == 0) {
                i2 = b0(9, "monostero") == 1 ? 1 : 2;
            }
            w0.f.F(i2);
        }
    }

    @Override // w0.g
    public void o(int i2) {
        if (K() && this.f755t && this.f759x) {
            v0(i2);
        }
    }

    public boolean o0() {
        String[] strArrSplit;
        if (this.f736a != f730e0) {
            return true;
        }
        if (this.E == null) {
            i0();
        }
        y0.h.Y(4096, true);
        s0.C(200L);
        boolean zOpenDev = this.N.openDev(this.f738c);
        s0.C(100L);
        Log.e("NativeRadio", "---->> OpenDev result: " + zOpenDev + "  isRdsEnable: " + this.f759x);
        if (zOpenDev) {
            Log.e("NativeRadio", "---->> isRdsSupport: " + this.f755t + " isAreaSupport: " + this.f756u + " isAmSupport: " + this.f757v);
            String strO = s0.o("persist.fyt.fm.default", ProxyProperties.LOCAL_EXCL_LIST);
            if (!s0.t(strO) && (strArrSplit = strO.split(" ")) != null && strArrSplit.length >= 6) {
                Y = Integer.parseInt(strArrSplit[0]);
                Z = Integer.parseInt(strArrSplit[1]);
                f726a0 = Integer.parseInt(strArrSplit[2]);
                f727b0 = Integer.parseInt(strArrSplit[3]);
                f728c0 = Integer.parseInt(strArrSplit[4]);
                f729d0 = Integer.parseInt(strArrSplit[5]);
            }
            SparseIntArray sparseIntArrayK = this.O.k(10);
            this.f750o = sparseIntArrayK;
            if (sparseIntArrayK != null && sparseIntArrayK.size() > 0) {
                int size = this.f750o.size();
                for (int i2 = 0; i2 < size; i2++) {
                    int iKeyAt = this.f750o.keyAt(i2);
                    int iValueAt = this.f750o.valueAt(i2);
                    h.a aVar = new h.a(iValueAt, 0);
                    aVar.f2463a = f0(iValueAt) ? iKeyAt - 65536 : iKeyAt;
                    aVar.f2464b = iKeyAt;
                    aVar.f2467e = a0(iValueAt);
                    H0(aVar);
                }
            }
            T();
            h0();
            this.f739d = 0;
            this.f736a = f731f0;
            w0.f.h(this.f738c);
            w0.f.r(this.f759x ? 1 : 0);
            w0.f.D(this.f743h);
            w0.f.C(this.f744i);
            w0.f.o(this.f745j);
            w0.f.F(this.f758w ? 1 : 0);
            w0.f.j(this.f757v ? 1 : 0);
            w0.f.G(this.f756u ? 1 : 0);
            w0.f.q(this.f760y ? 1 : 0);
            w0.f.v(this.f761z ? 1 : 0);
            w0.f.y(this.C ? 1 : 0);
            B0(this.f738c);
            x0(this.f758w);
            w0.f.f(this.f741f);
        }
        this.P = zOpenDev;
        w0.f.m(zOpenDev ? 1 : 0);
        y0.h.Y(4096, false);
        return zOpenDev;
    }

    @Override // w0.g
    public void p(int i2) {
        Log.e("NativeRadio", "---->> stero: to value: " + i2);
        if (i2 == 0) {
            x0(false);
        } else if (i2 == 1) {
            x0(true);
        } else {
            if (i2 != 2) {
                return;
            }
            x0(!this.f758w);
        }
    }

    public int p0() {
        boolean zE0 = e0(this.f737b);
        int i2 = this.f741f;
        if (zE0) {
            if (i2 <= 65536 || i2 >= this.f751p + 65536) {
                i2 = this.f751p + 65536;
            }
        } else if (i2 <= 0 || i2 >= this.f752q + 0) {
            return (this.f752q + 0) - 1;
        }
        return i2 - 1;
    }

    @Override // w0.g
    public void q(int i2) {
    }

    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [boolean, int] */
    public void q0(int i2) {
        com.android.fmradio.a aVar;
        Log.e("NativeRadio", "-----------------radioArea  area: " + i2);
        Bundle bundle = new Bundle();
        bundle.putInt("setradioarea", i2 + 1);
        Bundle bundle2 = new Bundle();
        if (this.N.systemCtrl(20, bundle, bundle2) == 0) {
            int iM = s0.m("persist.fyt.fm.surport", this.f748m);
            this.f748m = iM;
            ?? r12 = (iM & 4) != 0 ? 1 : 0;
            this.f755t = r12;
            this.f756u = (iM & 8) != 0;
            this.f757v = (iM & 16) != 0;
            w0.f.H(r12);
            int[] intArray = bundle2.getIntArray("radiorangs");
            int[] intArray2 = bundle2.getIntArray("defaultband");
            Log.e("NativeRadio", Arrays.toString(intArray));
            Log.e("NativeRadio", Arrays.toString(intArray2));
            if (intArray != null && intArray.length >= 9) {
                this.f753r.f723a = new com.android.fmradio.a(intArray[1], intArray[0], intArray[2]);
                this.f753r.f724b = new com.android.fmradio.a(intArray[4], intArray[3], intArray[5]);
                this.f753r.f725c = new com.android.fmradio.a(intArray[7], intArray[6], intArray[8]);
            }
            if (this.f742g != i2 || this.f749n.size() <= 0) {
                this.f750o.clear();
                this.f749n.clear();
                w0.f.J(4, -1, -1);
                if (intArray2 != null && intArray2.length >= 30) {
                    int i3 = 0;
                    for (int i4 = 0; i4 < intArray2.length; i4++) {
                        h.a aVar2 = new h.a(intArray2[i4], 0);
                        if (!f0(aVar2.f2465c) && i3 == 0) {
                            i3 = i4;
                        }
                        int i5 = i4 - i3;
                        aVar2.f2463a = i5;
                        aVar2.f2464b = d0(i5, f0(aVar2.f2465c));
                        aVar2.f2467e = a0(aVar2.f2465c);
                        Log.e("NativeRadio", "---->>>  add Station : " + aVar2);
                        H0(aVar2);
                    }
                    T();
                    w0.e.f17813d.c();
                    s0();
                }
            }
        }
        this.f742g = i2;
        this.f739d = 0;
        this.O.q(4, i2);
        this.O.e(4);
        w0.f.c(i2);
        if (!e0(this.f737b)) {
            aVar = this.f753r.f724b;
        } else if (this.f753r.f725c.b()) {
            com.android.fmradio.a.C0017a c0017a = this.f753r;
            int i6 = c0017a.f725c.f719a;
            com.android.fmradio.a aVar3 = c0017a.f723a;
            aVar = new com.android.fmradio.a(i6, aVar3.f720b, aVar3.f721c);
        } else {
            aVar = this.f753r.f723a;
        }
        if (!aVar.equals(this.f754s)) {
            this.f754s = aVar;
            w0.f.J(16, aVar.f719a, aVar.f720b, aVar.f721c, aVar.f722d);
            int iH = this.O.h((this.f742g * 100) + 5 + (this.f737b * 10), this.f738c);
            this.f738c = iH;
            B0(iH);
        }
        Log.e("NativeRadio", "mRang : " + this.f754s + " oirt :" + this.f753r.f725c);
    }

    @Override // w0.g
    public void r(int i2) {
    }

    public void r0(y.b bVar) {
        com.android.fmradio.a aVar = this.f754s;
        bVar.H0(16, new int[]{aVar.f719a, aVar.f720b, aVar.f721c, aVar.f722d}, null, null);
    }

    @Override // w0.g
    public void reset() {
        K();
        this.O.c();
        this.f739d = 0;
        this.f758w = false;
        this.f759x = false;
        this.f760y = false;
        this.f761z = false;
        this.A = false;
        this.B = false;
        this.C = false;
        this.f749n.clear();
        this.f750o.clear();
        w0.f.J(4, -1, -1);
        h0();
        if (this.f755t) {
            u(this.f759x ? 1 : 0);
        }
        s(1);
        w0.f.r(this.f759x ? 1 : 0);
        w0.f.D(this.f743h);
        w0.f.C(this.f744i);
        w0.f.o(this.f745j);
        w0.f.F(this.f758w ? 1 : 0);
        w0.f.j(this.f757v ? 1 : 0);
        w0.f.G(this.f756u ? 1 : 0);
        w0.f.q(this.f760y ? 1 : 0);
        w0.f.v(this.f761z ? 1 : 0);
        w0.f.y(this.C ? 1 : 0);
        B0(this.f738c);
        w0.f.f(this.f741f);
    }

    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    @Override // w0.g
    public void s(int i2) {
        ?? r1 = i2 != 1 ? 0 : 1;
        if (this.f746k != r1) {
            this.f746k = r1;
            w0.f.d(r1);
        }
    }

    public void s0() {
        this.O.s(10, this.f750o);
        this.O.e(10);
    }

    @Override // w0.g
    public void save() {
        if (K()) {
            h.a aVar = this.f749n.get(this.f741f, null);
            aVar.f2465c = this.f738c;
            aVar.f2466d = 0;
            Log.e("NativeRadio", "----------------->>> save station : " + aVar);
            H0(aVar);
        }
    }

    @Override // w0.g
    public void t(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0110  */
    public final boolean t0(int i2, int i3, List<h.a> list, List<h.a> list2) {
        boolean z2;
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        bundle.putInt("param0", i3);
        int iV = i2 >= 4 ? V() : W();
        bundle.putInt("sensitivity", iV);
        Log.e("NativeRadio", "------------------->>>>scan  isFm " + e0(i2) + "  sens: " + iV);
        if (!e0(i2)) {
            bundle.putInt("isuseam", 1);
        }
        int iSystemCtrl = this.N.systemCtrl(1, bundle, bundle2);
        Log.e("NativeRadio", "scan XXXXXXX  ------------------->>>> systemCtrl start_freq: " + i3 + " ret: " + iSystemCtrl + " outparam : " + bundle2);
        if (iSystemCtrl == -1) {
            return false;
        }
        short[] shortArray = bundle2.getShortArray("param0");
        short[] shortArray2 = bundle2.getShortArray("param1");
        StringBuilder sb = new StringBuilder();
        sb.append("-------------------->>> scan result size :  ");
        sb.append(shortArray == null ? 0 : shortArray.length);
        sb.append(" start_freq: ");
        sb.append(i3);
        Log.e("NativeRadio", sb.toString());
        if (shortArray != null) {
            int length = shortArray.length;
            Log.e("NativeRadio", "-------------------->>>scan size :  " + length + " start_freq: " + i3);
            if (length > 0) {
                for (int i4 = 0; i4 < length; i4++) {
                    boolean z3 = !e0(this.f737b);
                    h.a aVar = new h.a(z3 ? shortArray[i4] : shortArray[i4] * 10, shortArray2[i4]);
                    if (z3) {
                        int size = list2.size();
                        aVar.f2463a = size;
                        aVar.f2464b = d0(size, false);
                        list2.add(aVar);
                    } else {
                        int size2 = list.size();
                        aVar.f2463a = size2;
                        aVar.f2464b = d0(size2, true);
                        aVar.f2467e = a0(aVar.f2465c);
                        list.add(aVar);
                    }
                }
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (!list.isEmpty()) {
            for (int i5 = 0; i5 < list.size(); i5++) {
                h.a aVar2 = list.get(i5);
                aVar2.f2463a = i5;
                aVar2.f2464b = d0(i5, true);
                H0(aVar2);
            }
        }
        if (!list2.isEmpty()) {
            for (int i6 = 0; i6 < list2.size(); i6++) {
                h.a aVar3 = list2.get(i6);
                aVar3.f2463a = i6;
                aVar3.f2464b = d0(i6, false);
                H0(aVar3);
            }
        }
        return z2;
    }

    @Override // w0.g
    public void u(int i2) {
        if (K()) {
            J(21, "rdsonoff", i2 != 1 ? 0 : 1);
            boolean zY = Y();
            if (this.f759x != zY) {
                this.f759x = zY;
            }
            w0.f.r(this.f759x ? 1 : 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    public void u0(String str) {
        String str2;
        if (this.f759x && e0(this.f737b)) {
            if (!this.f740e.equals(str)) {
                this.f740e = str;
            }
            if (s0.t(str)) {
                str2 = ProxyProperties.LOCAL_EXCL_LIST;
            } else {
                for (int i2 = 0; i2 < this.f749n.size(); i2++) {
                    h.a aVarValueAt = this.f749n.valueAt(i2);
                    if (aVarValueAt != null && aVarValueAt.f2465c == this.f738c) {
                        aVarValueAt.b(str);
                        break;
                    }
                }
                str2 = "PS:" + str;
            }
        } else {
            str2 = ProxyProperties.LOCAL_EXCL_LIST;
        }
        w0.f.n(str2);
    }

    @Override // w0.g
    public void v(int i2) {
        if (this.G != null) {
            O();
            return;
        }
        if (N() && P() && L() && M()) {
            Log.e("NativeRadio", "----------------->>> search");
            h hVar = new h(e0(this.f737b) ? 1 : 4, this.f754s.f719a);
            this.G = hVar;
            this.L.postDelayed(hVar, 300L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001c  */
    public void v0(int i2) {
        int i3 = this.f745j;
        if (i2 == 0) {
            i3 = 0;
        } else if (i2 != 1) {
            if (i2 != 2) {
                int i4 = i2 > 2 ? i2 - 3 : i3;
                if (i4 < 41) {
                    i3 = i4;
                }
            } else {
                i3++;
                if (i3 >= 41) {
                    i3 = 0;
                }
            }
        }
        Log.e("NativeRadio", "------------>>> ptyIndex to value : " + i3);
        if (i3 != this.f745j) {
            Log.e("NativeRadio", "------------>>> ptyIndex to value : " + i3);
            if (J(25, "configdata", i3) == 0) {
                w0(i3, true);
            }
        }
    }

    @Override // w0.g
    public void w(int i2) {
        if (this.f755t && this.f759x) {
            int i3 = 0;
            if (i2 != 0) {
                if (i2 == 1) {
                    i3 = 1;
                } else if (i2 == 2) {
                    i3 = !this.f761z ? 1 : 0;
                }
            }
            Log.e("NativeRadio", "-------------->>> rdsTaEnable toVar : " + i3);
            if (i3 != this.f761z) {
                J(23, "configdata", i3);
            }
        }
    }

    public void w0(int i2, boolean z2) {
        i iVar;
        Log.e("NativeRadio", "---->> setPtyId ptyIndex = " + this.f745j + " to pty = " + i2 + "  mState: " + this.f736a);
        if (this.f736a == f730e0) {
            return;
        }
        Log.e("NativeRadio", "---->> setPtyId ptyIndex = " + this.f745j + " to pty = " + i2 + "  value: " + c0(22, "PTYconfig", this.f745j));
        if (this.f745j != i2) {
            this.f745j = i2;
            this.A = i2 > 0;
            this.O.q(8, i2);
        }
        Log.e("NativeRadio", "setPtyId ptyIndex = " + this.f745j + " to pty = " + i2 + "  toSeek: " + z2 + " isRdsPtyEnable :" + this.A);
        if (z2 && this.f759x) {
            K();
            if (this.f761z && (iVar = this.H) != null) {
                iVar.b();
            }
            if (this.f759x && this.A) {
                i iVar2 = new i(this, this.f738c, 29);
                this.I = iVar2;
                iVar2.c(300L);
            }
        }
        w0.f.o(this.f745j);
    }

    @Override // w0.g
    public void x(int i2) {
        if (K()) {
            Log.e("NativeRadio", "---->> band value: " + i2);
            int i3 = this.f737b;
            if (i2 == -4) {
                x(I(i3 < 4 ? 4 : 1));
                return;
            }
            if (i2 == -3) {
                if (i3 != 1) {
                    i3 = 1;
                }
                x(I(i3));
            } else if (i2 == -2) {
                if (i3 != 4) {
                    i3 = 4;
                }
                x(I(i3));
            } else if (i2 != -1) {
                H(i2);
            } else {
                x(-4);
            }
        }
    }

    public boolean x0(boolean z2) {
        if ((c0(19, "isforcemono", 0) == 0) != z2) {
            J(10, "forcemono", !z2 ? 1 : 0);
        }
        boolean z3 = c0(19, "isforcemono", 0) == 0;
        this.f758w = z3;
        this.L.removeCallbacks(this.W);
        if (z3) {
            this.L.postDelayed(this.W, 100L);
        } else {
            w0.f.F(0);
        }
        return z3;
    }

    @Override // w0.g
    public void y(int i2, int i3) {
        int i4;
        int iMin = 0;
        if (i2 == 0) {
            if (i3 == -1) {
                i3 = Math.max(f728c0, Math.min(this.f744i + 1, f729d0));
            } else if (i3 == -2) {
                i3 = Math.min(f729d0, Math.max(this.f744i - 1, f728c0));
            } else if (i3 < f728c0 || i3 > f729d0) {
                i3 = 0;
            }
            Log.e("NativeRadio", "------------AM mAmSens : " + this.f744i + " to value: " + i3);
            if (i3 != this.f744i) {
                this.f744i = i3;
                this.O.q(1, i3);
                this.O.e(1);
                w0.f.C(i3);
                return;
            }
            return;
        }
        if (i2 != 1) {
            return;
        }
        int i5 = Z;
        if (i3 >= i5 && i3 <= (i4 = f726a0)) {
            if (((!this.f747l ? 1 : 0) & (i3 == 0 ? 1 : 0)) != 0) {
                i3 = 1;
            }
            iMin = Math.min(i4, Math.max(i3, i5));
        } else if (i3 == -1) {
            if (((!this.f747l ? 1 : 0) & (i5 == 0 ? 1 : 0)) != 0) {
                i5 = 1;
            }
            iMin = Math.max(i5, Math.min(this.f743h + 1, f726a0));
        } else if (i3 == -2) {
            if (((!this.f747l ? 1 : 0) & (i5 == 0 ? 1 : 0)) != 0) {
                i5 = 1;
            }
            iMin = Math.min(f726a0, Math.max(this.f743h - 1, i5));
        }
        Log.e("NativeRadio", "------------FM mFmSens : " + this.f743h + " to value: " + iMin);
        if (iMin != this.f743h) {
            this.f743h = iMin;
            this.O.q(2, iMin);
            this.O.e(2);
            w0.f.D(iMin);
        }
    }

    public void y0(int i2) {
        boolean z2 = i2 == 1;
        if (this.f761z != z2) {
            this.f761z = z2;
        }
        Q(this.f761z);
        w0.f.v(this.f761z ? 1 : 0);
    }

    @Override // w0.g
    public void z(int i2) {
        Log.e("NativeRadio", "selectChannel----->>> mState : " + this.f736a);
        if (K()) {
            if (e0(this.f737b) && i2 < 65536) {
                i2 = d0(i2 - 1, true);
            }
            h.a aVar = this.f749n.get(i2, null);
            Log.e("NativeRadio", "selectChannel stationId : " + i2 + " station: " + aVar);
            if (aVar != null) {
                B0(aVar.f2465c);
                Log.e("NativeRadio", "-------------------->>>station:  station.id: " + aVar.f2464b);
                G0(aVar.f2464b);
            }
        }
    }

    public void z0(int i2) {
        i iVar;
        if (this.D != i2) {
            this.D = i2;
            if (this.f759x && this.f761z) {
                Log.e("NativeRadio", "-------------->>> setTaState state : " + i2);
                int i3 = this.D;
                if (i3 == 0) {
                    if (this.f736a == f731f0 && w0.d.f17801r != 1) {
                        P();
                        this.H = null;
                    }
                    if (w0.d.f17801r == 0) {
                        Log.e("NativeRadio", "-------------->>> 00 setTaState state : " + i2);
                        i iVar2 = this.H;
                        if (iVar2 == null || !iVar2.f775d) {
                            this.H = new i(this, this.f738c, 28);
                        }
                        this.H.c(20000L);
                    }
                } else if (i3 == 1 && (iVar = this.H) != null) {
                    this.L.removeCallbacks(iVar);
                }
            }
        }
        w0.f.u(i2);
    }
}

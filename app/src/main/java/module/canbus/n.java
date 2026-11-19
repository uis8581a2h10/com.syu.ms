package module.canbus;

import android.drm.DrmManagerClient;
import android.net.wifi.BatchedScanSettings;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import k0.nt;
import k0.ot;
import k0.pt;
import k0.st;
import o1.o0;

/* JADX INFO: loaded from: classes2.dex */
public class n extends nt {
    public static int A;
    public static int B;
    public static int C;
    public static int D;
    public static final int[] E = {0, 2, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38};
    public static final int[] F = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20};
    public static final int[] G = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20};
    public static final o1.f<h> H = new o1.f<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f14530s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f14531t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f14532u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f14533v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f14534w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f14535x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f14536y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f14537z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14539c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f14540d = {new int[]{1, 2}, new int[]{2, 7}, new int[]{3, 8}, new int[]{4, 3}, new int[]{5, 4}, new int[]{6, 18}, new int[]{7, 13}, new int[]{8, 21}, new int[]{9, 18}, new int[]{10, 26}, new int[]{11, 12}, new int[]{12, 25}, new int[]{13, 6}, new int[]{14, 67}, new int[]{15, 68}, new int[]{16, 29}, new int[]{17, 0}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f14541e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f14542f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f14543g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f14544h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f14545i = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f14546j = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f14547k = 255;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14548l = 255;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f14549m = new e();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f14550n = new f();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f14551o = 100;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f14552p = new g();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f14553q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f14554r;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n.a3();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(n.this.f14544h);
            n.this.f14542f = (byte) 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n nVar = n.this;
            byte b2 = (byte) (nVar.f14542f - 1);
            nVar.f14542f = b2;
            if (b2 > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
                z.k.s(227, 255, 2, 127, 0);
            } else {
                l0.b0.p0(nVar.f14544h);
                n.this.f14542f = (byte) 5;
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.f17301a0;
            if (i2 == 0) {
                z.k.s(227, 130, 1, 0);
            } else {
                if (i2 != 1) {
                    return;
                }
                z.k.s(227, 130, 1, 1);
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n.this.f14546j = u0.b.f17354s0;
            if ((n.this.f14546j <= 22.5d && n.this.f14546j >= 0.0f) || (n.this.f14546j >= 337.5d && n.this.f14546j <= 360.0f)) {
                n.this.f14548l = 0;
            } else if (n.this.f14546j > 22.5d && n.this.f14546j < 67.5d) {
                n.this.f14548l = 1;
            } else if (n.this.f14546j >= 67.5d && n.this.f14546j <= 112.5d) {
                n.this.f14548l = 2;
            } else if (n.this.f14546j > 112.5d && n.this.f14546j < 157.5d) {
                n.this.f14548l = 3;
            } else if (n.this.f14546j >= 157.5d && n.this.f14546j <= 202.5d) {
                n.this.f14548l = 4;
            } else if (n.this.f14546j > 202.5d && n.this.f14546j < 247.5d) {
                n.this.f14548l = 5;
            } else if (n.this.f14546j >= 247.5d && n.this.f14546j <= 292.5d) {
                n.this.f14548l = 6;
            } else if (n.this.f14546j <= 292.5d || n.this.f14546j >= 337.5d) {
                n.this.f14548l = 15;
            } else {
                n.this.f14548l = 7;
            }
            if (n.this.f14548l != n.this.f14547k) {
                z.k.s(227, -119, 4, n.this.f14548l, 0, 0, 0);
                n nVar = n.this;
                nVar.f14547k = nVar.f14548l;
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            byte b2 = (byte) time.hour;
            byte b3 = (byte) time.minute;
            byte b4 = (byte) time.second;
            if (zIs24HourFormat && b2 > 12) {
                b2 = (byte) (b2 - 12);
            }
            z.k.s(227, 135, 7, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, (byte) ((b2 | ((zIs24HourFormat ? 1 : 0) << 7)) & 255), (byte) (b3 & 255), (byte) (b4 & 255), (byte) ((zIs24HourFormat ? 1 : 0) & 255));
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            if (pt.a() || (i2 = pt.f9195c) == 2 || i2 == 3) {
                n.D3(n.this);
                if (n.this.f14554r == 10) {
                    n.this.f14554r = 0;
                    n.this.N3();
                }
                if (n.this.f14551o > 100) {
                    n.I3(n.this);
                    if (n.this.f14553q == n.this.f14551o / 100) {
                        n.this.f14553q = 0;
                        return;
                    }
                }
                int i3 = u0.b.f17301a0;
                int i4 = u0.b.f17315f;
                int i5 = y0.f.f18050i;
                if (i3 == 0 || i4 == 0 || i5 == 1) {
                    int unused = n.f14531t = n.E[0];
                } else {
                    int unused2 = n.f14531t = n.E[o0.a(y0.f.f18032c, 0, 36)];
                }
                if (n.this.f8513a.f8825b == 1 && n.f14530s != n.f14531t) {
                    n.this.P3();
                }
                n nVar = n.this;
                if (nVar.f8513a.f8827d == 1) {
                    nVar.P2(null);
                    if (n.f14532u != n.f14535x || n.f14533v != n.f14536y || n.f14534w != n.f14537z) {
                        int unused3 = n.f14532u = n.f14535x;
                        int unused4 = n.f14533v = n.f14536y;
                        int unused5 = n.f14534w = n.f14537z;
                        n.this.O3();
                    }
                }
                n nVar2 = n.this;
                if (nVar2.f8513a.f8826c == 1) {
                    nVar2.R2(null);
                    if (n.A == n.C && n.B == n.D) {
                        return;
                    }
                    int unused6 = n.A = n.C;
                    int unused7 = n.B = n.D;
                    n.this.O3();
                }
            }
        }
    }

    public static class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f14563b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f14564c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14565d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f14566e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f14567f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f14568g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f14569h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f14570i;

        public h(int i2, int i3) {
            this.f14562a = i2;
            this.f14564c = i3;
        }

        public synchronized void a(int i2, int i3, int i4, int i5, int i6, int i7) {
            this.f14565d = i2;
            this.f14566e = i3;
            this.f14567f = i4;
            this.f14569h = i5;
            this.f14570i = i6;
            this.f14568g = i7;
            if (!this.f14563b) {
                this.f14563b = true;
                o1.k.a().postDelayed(this, this.f14564c);
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            z.k.s(227, 131, 7, this.f14565d, 10, 10, 10, this.f14566e, this.f14567f, 0);
            this.f14563b = false;
        }
    }

    public static /* synthetic */ int D3(n nVar) {
        int i2 = nVar.f14554r;
        nVar.f14554r = i2 + 1;
        return i2;
    }

    public static /* synthetic */ int I3(n nVar) {
        int i2 = nVar.f14553q;
        nVar.f14553q = i2 + 1;
        return i2;
    }

    public static void M3(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        h hVarC = H.c(i2);
        if (hVarC != null) {
            hVarC.a(i3, i4, i5, i6, i7, i8);
        }
    }

    public static void a3() {
        int[] iArr = new int[7];
        int i2 = 0;
        iArr[0] = 132;
        iArr[1] = 5;
        b3(iArr);
        int i3 = u0.b.D;
        if (i3 == 1) {
            int i4 = w0.d.f17793j & 255;
            int i5 = w0.d.f17791h;
            if (i5 == 0) {
                iArr[4] = 3;
            } else if (i5 != 1) {
                switch (i5) {
                    case 65536:
                        iArr[4] = 0;
                        break;
                    case 65537:
                        iArr[4] = 1;
                        break;
                    case 65538:
                        iArr[4] = 2;
                        break;
                }
            } else {
                iArr[4] = 4;
            }
            int i6 = i4 % 6;
            if (i6 != 0 || i4 == 0) {
                iArr[4] = iArr[4] + (i6 << 3);
            } else {
                iArr[4] = iArr[4] + 48;
            }
            int i7 = w0.d.f17792i;
            iArr[5] = (i7 >> 8) & 255;
            iArr[6] = i7 & 255;
        } else if (i3 != 4) {
            switch (i3) {
                case 8:
                case 9:
                case 10:
                    int i8 = u0.b.u3;
                    iArr[4] = i8 & 255;
                    iArr[5] = (i8 >> 8) & 255;
                    int i9 = (iArr[5] << 6) & 192;
                    int i10 = u0.b.w3;
                    iArr[5] = i9 + ((i10 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60);
                    iArr[6] = i10 % 60;
                    break;
            }
        } else {
            int i11 = o0.e.B;
            iArr[4] = i11 & 255;
            iArr[5] = (i11 >> 8) & 255;
            int i12 = (iArr[5] << 6) & 192;
            int i13 = o0.e.f16789r;
            iArr[5] = i12 & ((i13 % 60) + 255) & 255;
            iArr[6] = ((i13 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60) & 255;
        }
        int[] iArr2 = new int[8];
        iArr2[0] = 227;
        while (i2 < 7) {
            int i14 = i2 + 1;
            iArr2[i14] = iArr[i2];
            i2 = i14;
        }
        z.k.s(iArr2);
    }

    public static void b3(int[] iArr) {
        if (iArr == null || iArr.length < 3) {
            return;
        }
        switch (u0.b.D) {
            case 1:
                iArr[2] = 1;
                break;
            case 2:
                iArr[2] = 5;
                break;
            case 3:
                iArr[2] = 10;
                break;
            case 4:
                int i2 = o0.e.H;
                if (i2 == 1) {
                    iArr[2] = 2;
                } else if (i2 == 2) {
                    iArr[2] = 9;
                } else if (i2 == 3) {
                    iArr[2] = 8;
                }
                break;
            case 5:
                iArr[2] = 7;
                break;
            case 6:
                iArr[2] = 3;
                break;
            case 7:
                iArr[2] = 6;
                break;
            case 8:
            case 9:
            case 10:
                iArr[2] = 8;
                break;
            default:
                iArr[2] = 14;
                break;
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    public final void N3() {
        P3();
        O3();
    }

    public final synchronized void O3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        M3(1, f14531t, D, C, f14537z, f14536y, f14535x);
    }

    @Override // k0.nt
    public void P2(int[] iArr) {
        int i2;
        if ((pt.a() || (i2 = pt.f9195c) == 2 || i2 == 3) && this.f8513a.f8827d == 1) {
            int[] iArr2 = F;
            int[] iArr3 = y0.f.f18033c0;
            f14535x = iArr2[o0.a(iArr3[0], 0, 20)];
            f14536y = iArr2[o0.a(iArr3[1], 0, 20)];
            f14537z = iArr2[o0.a(iArr3[2], 0, 20)];
        }
    }

    public final synchronized void P3() {
        if (this.f8513a.f8825b == 0) {
            return;
        }
        int i2 = f14530s;
        int i3 = f14531t;
        if (i2 < i3) {
            f14530s = i2 + 1;
            this.f14554r = 0;
        } else if (i2 > i3) {
            f14530s = i2 - 1;
            this.f14554r = 0;
        } else {
            f14530s = i3;
        }
        M3(1, f14530s, D, C, f14537z, f14536y, f14535x);
    }

    @Override // k0.nt
    public void R2(int[] iArr) {
        int i2;
        if ((pt.a() || (i2 = pt.f9195c) == 2 || i2 == 3) && this.f8513a.f8826c == 1) {
            int[] iArr2 = G;
            C = iArr2[(o0.a(y0.f.f18056l, 0, 16) * 20) / 16];
            D = iArr2[(o0.a(y0.f.f18052j, 0, 16) * 20) / 16];
        }
    }

    @Override // k0.nt
    public void S2() {
        int i2;
        st.A(this.f14550n);
        if (pt.a() || (i2 = pt.f9195c) == 2 || i2 == 3) {
            w0.e.f17810a.a(this.f14541e, 1);
            l0.b0.b(this.f14541e);
            u0.c.f17388t.a(this.f14541e, 1);
            u0.c.f17387s.a(this.f14541e, 1);
            u0.c.f17369a.a(this.f14541e, 1);
            u0.c.f17381m.a(this.f14543g, 1);
        }
        int i3 = pt.f9195c;
        if (i3 == 1) {
            ot otVar = this.f8513a;
            otVar.f8824a = null;
            otVar.f8828e = 1;
            otVar.f8829f = 0;
            otVar.f8830g = 0;
            otVar.f8825b = 1;
            otVar.f8826c = 1;
            otVar.f8827d = 1;
            otVar.f8838o = 0;
            if (pt.a()) {
                init();
                l0.b0.a(this.f14552p);
                u0.c.f17381m.a(this.f14545i, 1);
                return;
            }
            return;
        }
        if (i3 == 2) {
            ot otVar2 = this.f8513a;
            otVar2.f8824a = new String[]{"com.syu.canbus"};
            otVar2.f8828e = 1;
            otVar2.f8829f = 0;
            otVar2.f8830g = 1;
            otVar2.f8825b = 0;
            otVar2.f8826c = 0;
            otVar2.f8827d = 0;
            otVar2.f8838o = 0;
            o1.h.f16860a.a(this.f14549m, 1);
            return;
        }
        if (i3 != 3) {
            ot otVar3 = this.f8513a;
            otVar3.f8824a = null;
            otVar3.f8828e = 1;
            otVar3.f8829f = 0;
            otVar3.f8830g = 0;
            otVar3.f8825b = 0;
            otVar3.f8826c = 0;
            otVar3.f8827d = 0;
            otVar3.f8838o = 0;
            return;
        }
        ot otVar4 = this.f8513a;
        otVar4.f8824a = new String[]{"com.syu.canbus"};
        otVar4.f8828e = 1;
        otVar4.f8829f = 0;
        otVar4.f8830g = 1;
        otVar4.f8825b = 1;
        otVar4.f8826c = 1;
        otVar4.f8827d = 1;
        otVar4.f8838o = 0;
        if (pt.a()) {
            init();
            l0.b0.a(this.f14552p);
            u0.c.f17381m.a(this.f14545i, 1);
        }
        o1.h.f16860a.a(this.f14549m, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        byte b2 = bArr[i2];
        if (b2 == 1) {
            if (pt.a() || (i4 = pt.f9195c) == 2 || i4 == 3) {
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f14539c = b3 & 255;
                int i5 = 0;
                while (true) {
                    iArr = this.f14540d;
                    if (i5 >= iArr.length) {
                        break;
                    }
                    int i6 = this.f14539c;
                    if (i6 == iArr[i5][0]) {
                        if (i6 == 0) {
                            break;
                        }
                        this.f14538b = i5;
                        break;
                    }
                    i5++;
                }
                int i7 = b4 & 255;
                if (i7 == 1) {
                    if (i5 < iArr.length) {
                        l0.b0.l0(iArr[i5][1], 0);
                        return;
                    }
                    return;
                } else {
                    if (i7 == 0) {
                        int i8 = this.f14538b;
                        if (i8 < iArr.length && i8 != 255) {
                            l0.b0.l0(iArr[i8][1], 1);
                        }
                        this.f14538b = 255;
                    }
                    return;
                }
            }
            return;
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 4) {
            if (pt.f9195c == 3 && (bArr[i2 + 2] & 255) == 1) {
                u0.d.R2(c3(bArr[i2 + 3] & 255));
                u0.d.S2(c3(bArr[i2 + 4] & 255));
                u0.d.T2(c3(bArr[i2 + 5] & 255));
                u0.d.U2(c3(bArr[i2 + 6] & 255));
                return;
            }
            return;
        }
        if (b2 == 5) {
            if (pt.f9195c == 3 && (bArr[i2 + 2] & 255) == 1) {
                u0.d.D2(c3(bArr[i2 + 3] & 255));
                u0.d.E2(c3(bArr[i2 + 4] & 255));
                u0.d.F2(c3(bArr[i2 + 5] & 255));
                u0.d.G2(c3(bArr[i2 + 6] & 255));
                return;
            }
            return;
        }
        switch (b2) {
            case 8:
                byte b5 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b5 >> 7) & 1);
                    st.z0(2, (b5 >> 6) & 1);
                } else {
                    st.z0(2, (b5 >> 7) & 1);
                    st.z0(1, (b5 >> 6) & 1);
                }
                st.z0(4, (b5 >> 5) & 1);
                st.z0(3, (b5 >> 4) & 1);
                st.z0(5, (b5 >> 3) & 1);
                break;
            case 9:
                int i9 = pt.f9195c;
                if (i9 == 2 || i9 == 3) {
                    int i10 = bArr[i2 + 2] & 255;
                    int i11 = bArr[i2 + 3] & 255;
                    u0.d.A3((i10 & 1) == 1 ? (i11 >= 80 ? ((int) ((((double) ((i11 * 5) - 400)) * 1.8d) + 320.0d)) + 1000 : 1000 - ((int) ((400.0d - (((double) (i11 * 5)) * 1.8d)) + 320.0d))) | 32768 : i11 >= 80 ? ((i11 * 5) + 1000) - 400 : 1000 - (400 - (i11 * 5)));
                }
                break;
            case 10:
                st.i(bArr[i2 + 2], bArr[i2 + 3], false, 540);
                break;
            case 11:
                int i12 = i2 + 2;
                st.z0(7, (bArr[i12] >> 6) & 3);
                st.z0(8, (bArr[i12] >> 4) & 3);
                st.z0(9, (bArr[i12] >> 2) & 3);
                st.z0(10, (bArr[i12] >> 1) & 1);
                st.z0(11, (bArr[i12] >> 0) & 1);
                int i13 = i2 + 3;
                st.z0(12, (bArr[i13] >> 7) & 1);
                st.z0(13, (bArr[i13] >> 6) & 1);
                st.z0(14, (bArr[i13] >> 5) & 1);
                st.z0(15, (bArr[i13] >> 4) & 1);
                st.z0(16, (bArr[i13] >> 3) & 1);
                st.z0(17, (bArr[i13] >> 2) & 1);
                st.z0(18, (bArr[i13] >> 0) & 3);
                int i14 = i2 + 4;
                st.z0(19, (bArr[i14] >> 6) & 3);
                st.z0(20, (bArr[i14] >> 5) & 1);
                st.z0(21, (bArr[i14] >> 4) & 1);
                st.z0(22, (bArr[i14] >> 2) & 3);
                st.z0(23, (bArr[i14] >> 0) & 3);
                int i15 = i2 + 5;
                st.z0(24, (bArr[i15] >> 7) & 1);
                st.z0(25, (bArr[i15] >> 6) & 1);
                int i16 = i2 + 6;
                st.z0(26, (bArr[i16] >> 7) & 1);
                st.z0(27, (bArr[i16] >> 6) & 1);
                st.z0(28, (bArr[i16] >> 4) & 1);
                st.z0(29, (bArr[i16] >> 3) & 1);
                st.z0(30, (bArr[i16] >> 2) & 1);
                st.z0(31, (bArr[i16] >> 1) & 1);
                st.z0(32, (bArr[i16] >> 0) & 1);
                int i17 = i2 + 7;
                st.z0(33, (bArr[i17] >> 4) & 3);
                st.z0(34, (bArr[i17] >> 2) & 3);
                st.z0(35, (bArr[i17] >> 0) & 3);
                int i18 = i2 + 8;
                st.z0(36, (bArr[i18] >> 4) & 15);
                st.z0(37, (bArr[i18] >> 0) & 15);
                int i19 = i2 + 9;
                st.z0(38, (bArr[i19] >> 7) & 1);
                st.z0(39, (bArr[i19] >> 6) & 1);
                st.z0(40, (bArr[i19] >> 5) & 1);
                st.z0(41, (bArr[i19] >> 4) & 1);
                st.z0(42, (bArr[i19] >> 3) & 1);
                st.z0(43, (bArr[i19] >> 2) & 1);
                st.z0(44, (bArr[i19] >> 1) & 1);
                st.z0(45, (bArr[i19] >> 0) & 1);
                int i20 = i2 + 10;
                st.z0(46, (bArr[i20] >> 6) & 1);
                st.z0(47, (bArr[i20] >> 5) & 1);
                st.z0(48, (bArr[i20] >> 4) & 1);
                st.z0(49, (bArr[i20] >> 2) & 3);
                st.z0(50, (bArr[i20] >> 1) & 1);
                st.z0(51, (bArr[i20] >> 0) & 1);
                int i21 = i2 + 11;
                st.z0(52, (bArr[i21] >> 4) & 1);
                st.z0(53, (bArr[i21] >> 3) & 1);
                st.z0(54, (bArr[i21] >> 2) & 1);
                st.z0(55, (bArr[i21] >> 1) & 1);
                st.z0(56, (bArr[i21] >> 0) & 1);
                int i22 = i2 + 12;
                st.z0(57, (bArr[i22] >> 5) & 1);
                st.z0(58, 3 & (bArr[i22] >> 3));
                st.z0(59, (bArr[i22] >> 2) & 1);
                st.z0(60, (bArr[i22] >> 1) & 1);
                st.z0(61, (bArr[i22] >> 0) & 1);
                st.z0(62, (bArr[i2 + 13] >> 0) & 1);
                break;
            case 12:
                int i23 = i2 + 2;
                st.z0(63, (bArr[i23] >> 6) & 3);
                st.z0(64, (bArr[i23] >> 4) & 3);
                st.z0(65, (bArr[i23] >> 2) & 3);
                st.z0(66, (bArr[i23] >> 1) & 1);
                st.z0(67, (bArr[i23] >> 0) & 1);
                int i24 = i2 + 3;
                st.z0(68, (bArr[i24] >> 7) & 1);
                st.z0(69, (bArr[i24] >> 6) & 1);
                st.z0(70, (bArr[i24] >> 5) & 1);
                st.z0(71, (bArr[i24] >> 4) & 1);
                st.z0(72, (bArr[i24] >> 3) & 1);
                st.z0(73, (bArr[i24] >> 2) & 1);
                st.z0(74, (bArr[i24] >> 0) & 3);
                int i25 = i2 + 4;
                st.z0(75, (bArr[i25] >> 6) & 3);
                st.z0(76, (bArr[i25] >> 5) & 1);
                st.z0(77, (bArr[i25] >> 4) & 1);
                st.z0(78, (bArr[i25] >> 2) & 3);
                st.z0(79, (bArr[i25] >> 0) & 3);
                int i26 = i2 + 5;
                st.z0(80, (bArr[i26] >> 7) & 1);
                st.z0(81, (bArr[i26] >> 6) & 1);
                int i27 = i2 + 6;
                st.z0(82, (bArr[i27] >> 7) & 1);
                st.z0(83, (bArr[i27] >> 6) & 1);
                st.z0(84, (bArr[i27] >> 4) & 1);
                st.z0(85, (bArr[i27] >> 3) & 1);
                st.z0(86, (bArr[i27] >> 2) & 1);
                st.z0(87, (bArr[i27] >> 1) & 1);
                st.z0(88, (bArr[i27] >> 0) & 1);
                int i28 = i2 + 7;
                st.z0(89, (bArr[i28] >> 4) & 3);
                st.z0(90, (bArr[i28] >> 2) & 3);
                st.z0(91, (bArr[i28] >> 0) & 3);
                int i29 = i2 + 8;
                st.z0(92, (bArr[i29] >> 4) & 15);
                st.z0(93, (bArr[i29] >> 0) & 15);
                int i30 = i2 + 9;
                st.z0(94, (bArr[i30] >> 7) & 1);
                st.z0(95, (bArr[i30] >> 6) & 1);
                st.z0(96, (bArr[i30] >> 5) & 1);
                st.z0(97, (bArr[i30] >> 4) & 1);
                st.z0(98, (bArr[i30] >> 3) & 1);
                st.z0(99, (bArr[i30] >> 2) & 1);
                st.z0(100, (bArr[i30] >> 1) & 1);
                st.z0(101, (bArr[i30] >> 0) & 1);
                int i31 = i2 + 10;
                st.z0(102, (bArr[i31] >> 6) & 1);
                st.z0(103, (bArr[i31] >> 5) & 1);
                st.z0(104, (bArr[i31] >> 4) & 1);
                st.z0(105, (bArr[i31] >> 2) & 3);
                st.z0(106, (bArr[i31] >> 1) & 1);
                st.z0(107, (bArr[i31] >> 0) & 1);
                int i32 = i2 + 11;
                st.z0(108, (bArr[i32] >> 4) & 1);
                st.z0(109, (bArr[i32] >> 3) & 1);
                st.z0(110, (bArr[i32] >> 2) & 1);
                st.z0(111, (bArr[i32] >> 1) & 1);
                st.z0(112, (bArr[i32] >> 0) & 1);
                int i33 = i2 + 12;
                st.z0(113, (bArr[i33] >> 5) & 1);
                st.z0(114, 3 & (bArr[i33] >> 3));
                st.z0(115, (bArr[i33] >> 2) & 1);
                st.z0(116, (bArr[i33] >> 1) & 1);
                st.z0(117, (bArr[i33] >> 0) & 1);
                st.z0(118, (bArr[i2 + 13] >> 0) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        int i2;
        st.r0(this.f14550n);
        if (pt.a() || (i2 = pt.f9195c) == 2 || i2 == 3) {
            l0.b0.p0(this.f14541e);
            w0.e.f17810a.d(this.f14541e);
            u0.c.f17388t.d(this.f14541e);
            u0.c.f17387s.d(this.f14541e);
            u0.c.f17369a.d(this.f14541e);
            u0.c.f17381m.d(this.f14543g);
            l0.b0.p0(this.f14544h);
        }
        l0.b0.o0(this.f14552p);
        u0.c.f17381m.d(this.f14545i);
        o1.h.f16860a.d(this.f14549m);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 119) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        int i3 = 57;
        if (i2 == 57) {
            z.k.s(227, 255, 2, iArr[0], 0);
            return;
        }
        if (iArr.length >= 2) {
            int i4 = iArr[1];
            switch (i2) {
                case 1:
                    i3 = 5;
                    break;
                case 2:
                    i3 = 4;
                    break;
                case 3:
                    i3 = 3;
                    break;
                case 4:
                    i3 = 2;
                    break;
                case 5:
                    i3 = 1;
                    break;
                case 6:
                    i3 = 12;
                    break;
                case 7:
                    i3 = 11;
                    break;
                case 8:
                    i3 = 10;
                    break;
                case 9:
                    i3 = 9;
                    break;
                case 10:
                    i3 = 8;
                    break;
                case 11:
                    i3 = 7;
                    break;
                case 12:
                    i3 = 6;
                    break;
                case 13:
                    i3 = 17;
                    break;
                case 14:
                    i3 = 16;
                    break;
                case 15:
                    i3 = 15;
                    break;
                case 16:
                    i3 = 14;
                    break;
                case 17:
                    i3 = 13;
                    break;
                case 18:
                    i3 = 18;
                    break;
                case 19:
                    i3 = 19;
                    break;
                case 20:
                    i3 = 41;
                    break;
                case 21:
                    i3 = 42;
                    break;
                case 22:
                    i3 = 37;
                    break;
                case 23:
                    i3 = 36;
                    break;
                case 24:
                    i3 = 35;
                    break;
                case 25:
                    i3 = 34;
                    break;
                case 26:
                    i3 = 33;
                    break;
                case 27:
                    i3 = 40;
                    break;
                case 28:
                    i3 = 39;
                    break;
                case 29:
                    i3 = 38;
                    break;
                case 30:
                    i3 = 43;
                    break;
                case 31:
                    i3 = 44;
                    break;
                case 32:
                    i3 = 56;
                    break;
                case 33:
                    i3 = 55;
                    break;
                case 34:
                    i3 = 54;
                    break;
                case 35:
                    i3 = 53;
                    break;
                case 36:
                    i3 = 52;
                    break;
                case 37:
                    i3 = 51;
                    break;
                case 38:
                    i3 = 50;
                    break;
                case 39:
                    i3 = 49;
                    break;
                case 40:
                    i3 = 62;
                    break;
                case 41:
                    i3 = 61;
                    break;
                case 42:
                    i3 = 59;
                    break;
                case 43:
                    i3 = 60;
                    break;
                case 44:
                    i3 = 58;
                    break;
                case 45:
                    break;
                case 46:
                    i3 = 69;
                    break;
                case 47:
                    i3 = 68;
                    break;
                case 48:
                    i3 = 67;
                    break;
                case 49:
                    i3 = 66;
                    break;
                case 50:
                    i3 = 65;
                    break;
                case 51:
                    i3 = 85;
                    break;
                case 52:
                    i3 = 84;
                    break;
                case 53:
                    i3 = 83;
                    break;
                case 54:
                    i3 = 82;
                    break;
                case 55:
                    i3 = 81;
                    break;
                case 56:
                    i3 = 97;
                    break;
                default:
                    i3 = 255;
                    break;
            }
            if (i3 == 255 || i4 == 255) {
                return;
            }
            z.k.s(227, 138, 2, i3, i4);
        }
    }

    @Override // k0.nt
    public void Z2(int i2) {
        int i3;
        if ((pt.a() || (i3 = pt.f9195c) == 2 || i3 == 3) && this.f8513a.f8825b == 1) {
            f14531t = E[o0.a(i2, 0, 36)];
        }
    }

    public int c3(int i2) {
        if (i2 == 255) {
            return 10;
        }
        return i2;
    }

    public final void init() {
        H.f(1, new h(1, 100));
    }
}

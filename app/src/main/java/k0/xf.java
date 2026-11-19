package k0;

import android.drm.DrmManagerClient;
import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class xf extends nt {
    public static int A;
    public static int B;
    public static int C;
    public static int D;
    public static final int[] E = {0, 3, 6, 9, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30, 32, 34, 36, 38, 40, 42, 44, 46, 48, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63};
    public static final int[] F = {2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};
    public static final int[] G = {0, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 14};
    public static final o1.f<h> H = new o1.f<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f12132s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f12133t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f12134u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f12135v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f12136w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f12137x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f12138y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f12139z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12141c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12142d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{5, 18}, new int[]{6, 12}, new int[]{7, 2}, new int[]{8, 13}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f12143e = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f12144f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f12145g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f12146h = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f12147i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f12148j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f12149k = new d();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f12150l = new e();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f12151m = new f();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12152n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f12153o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f12154p = 100;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f12155q = new g();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f12156r = 0;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(xf.this.f12145g);
            xf.this.f12143e = (byte) 5;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            xf xfVar = xf.this;
            xfVar.f12143e = (byte) (xfVar.f12143e - 1);
            xfVar.W3();
            xf xfVar2 = xf.this;
            if (xfVar2.f12143e <= 0) {
                l0.b0.p0(xfVar2.f12145g);
                xf.this.f12143e = (byte) 5;
            } else if (u0.b.f17301a0 == 1) {
                z.k.s(227, 198, 2, 0, 1);
                xf.this.W3();
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            long millis = time.toMillis(false) / 10000;
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            if (xf.this.f12147i == millis && xf.this.f12148j == zIs24HourFormat) {
                return;
            }
            xf.this.f12147i = millis;
            xf.this.f12148j = zIs24HourFormat ? 1 : 0;
            z.k.s(227, 130, 6, xf.this.O3((byte) (time.year + DrmManagerClient.ERROR_UNKNOWN)), xf.this.O3((byte) (time.month + 1)), xf.this.O3((byte) time.monthDay), xf.this.O3((byte) time.hour), xf.this.O3((byte) time.minute), 0);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.e();
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.s0();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = h0.c.E;
            int i3 = 3;
            boolean z2 = true;
            boolean z3 = i2 == 5 || i2 == 3 || i2 == 4;
            switch (i2) {
                case 0:
                default:
                    i3 = 0;
                    break;
                case 1:
                case 2:
                case 6:
                    break;
                case 3:
                    i3 = 2;
                    break;
                case 4:
                case 5:
                    i3 = 1;
                    break;
            }
            if (xf.this.f12152n != i3) {
                xf.this.f12152n = i3;
            } else {
                z2 = false;
            }
            if (z2) {
                if (xf.this.f12152n != 0) {
                    xf xfVar = xf.this;
                    xfVar.V3(xfVar.f12152n);
                }
                if (xf.this.f12153o != z3) {
                    xf.this.f12153o = z3;
                    xf.this.f12152n = 0;
                }
            }
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (xf.this.f12154p > 100) {
                xf.M3(xf.this);
                if (xf.this.f12156r == xf.this.f12154p / 100) {
                    xf.this.f12156r = 0;
                    return;
                }
            }
            int i2 = u0.b.f17301a0;
            int i3 = u0.b.f17315f;
            int i4 = y0.f.f18050i;
            if (i2 == 0 || i3 == 0 || i4 == 1) {
                int unused = xf.f12133t = xf.E[0];
            } else {
                int unused2 = xf.f12133t = xf.E[o1.o0.a(y0.f.f18032c, 0, 36)];
            }
            if (xf.this.f8513a.f8825b == 1 && xf.f12132s != xf.f12133t) {
                xf.this.U3();
            }
            if (xf.this.f8513a.f8827d == 1) {
                if (xf.f12134u != xf.f12137x) {
                    xf.this.Q3();
                }
                if (xf.f12135v != xf.f12138y) {
                    xf.this.S3();
                }
                if (xf.f12136w != xf.f12139z) {
                    xf.this.T3();
                }
            }
            if (xf.this.f8513a.f8826c == 1) {
                if (xf.A != xf.C) {
                    xf.this.R3();
                }
                if (xf.B != xf.D) {
                    xf.this.P3();
                }
            }
        }
    }

    public static class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f12166c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f12167d;

        public synchronized void a(int i2) {
            this.f12165b = i2;
            if (!this.f12166c) {
                this.f12166c = true;
                o1.k.a().postDelayed(this, this.f12167d);
            }
        }

        @Override // java.lang.Runnable
        public synchronized void run() {
            z.k.s(227, 132, 2, this.f12164a, this.f12165b);
            this.f12166c = false;
        }
    }

    public static /* synthetic */ int M3(xf xfVar) {
        int i2 = xfVar.f12156r;
        xfVar.f12156r = i2 + 1;
        return i2;
    }

    public static void N3(int i2, int i3) {
        h hVarC = H.c(i2);
        if (hVarC != null) {
            hVarC.a(i3);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    public final int O3(int i2) {
        return ((i2 / 10) * 16) + (i2 % 10);
    }

    @Override // k0.nt
    public void P2(int[] iArr) {
        if (this.f8513a.f8827d == 1) {
            int[] iArr2 = F;
            int[] iArr3 = y0.f.f18033c0;
            f12137x = iArr2[o1.o0.a(iArr3[0] >> 1, 0, 10)];
            f12138y = iArr2[o1.o0.a(iArr3[1] >> 1, 0, 10)];
            f12139z = iArr2[o1.o0.a(iArr3[2] >> 1, 0, 10)];
        }
    }

    public final synchronized void P3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        N3(2, D);
    }

    public final synchronized void Q3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        N3(4, f12137x);
    }

    @Override // k0.nt
    public void R2(int[] iArr) {
        if (this.f8513a.f8826c == 1) {
            int[] iArr2 = G;
            C = iArr2[o1.o0.a(y0.f.f18056l, 0, 16)];
            D = iArr2[o1.o0.a(y0.f.f18052j, 0, 16)];
        }
    }

    public final synchronized void R3() {
        if (this.f8513a.f8826c == 0) {
            return;
        }
        N3(1, C);
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8832i = 1;
        otVar.f8838o = 1;
        l0.b0.b(this.f12149k);
        y0.g.f18089d.a(this.f12150l, 1);
        y0.g.f18090e.a(this.f12150l, 1);
        w0.e.f17810a.a(this.f12149k, 1);
        u0.c.f17369a.a(this.f12149k, 1);
        u0.c.f17387s.a(this.f12149k, 1);
        u0.c.f17388t.a(this.f12149k, 1);
        h0.d.f2525c.a(this.f12151m, 1);
        st.A(this.f12146h);
        u0.c.f17381m.a(this.f12144f, 1);
    }

    public final synchronized void S3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        N3(6, f12138y);
    }

    public final synchronized void T3() {
        if (this.f8513a.f8827d == 0) {
            return;
        }
        N3(5, f12139z);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 22) {
            st.z0(98, ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 2] & 255));
            int i4 = i2 + 5;
            int i5 = i2 + 4;
            st.z0(99, ((bArr[i4] << 8) & 65280) | (bArr[i5] & 255));
            st.z0(1032, (65280 & (bArr[i4] << 8)) | (bArr[i5] & 255));
        }
        if (b2 == 28) {
            if (bArr[i2 + 2] == 2) {
                st.z0(109, bArr[i2 + 4] & 255);
                st.z0(110, bArr[i2 + 5] & 255);
                st.z0(112, bArr[i2 + 8] & 255);
                st.z0(111, bArr[i2 + 9] & 255);
                return;
            }
            return;
        }
        if (b2 == 49) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            byte b5 = bArr[i2 + 4];
            byte b6 = bArr[i2 + 5];
            st.z0(81, (b3 >> 7) & 1);
            st.z0(43, (b3 >> 6) & 1);
            st.z0(84, (b3 >> 5) & 1);
            st.z0(82, (b3 >> 4) & 1);
            st.z0(83, (b3 >> 3) & 1);
            st.z0(48, (b3 >> 2) & 1);
            st.z0(46, (b3 >> 1) & 1);
            st.z0(47, (b3 >> 0) & 1);
            st.z0(42, (b4 >> 7) & 1);
            int i6 = b5 & 255;
            if (b5 == -2) {
                st.z0(40, -2);
            } else if (b5 == -1) {
                st.z0(40, -3);
            } else {
                st.z0(40, i6);
            }
            int i7 = b6 & 255;
            if (b6 == -2) {
                st.z0(41, -2);
                return;
            } else if (b6 == -1) {
                st.z0(41, -3);
                return;
            } else {
                st.z0(41, i7);
                return;
            }
        }
        int i8 = 10;
        if (b2 == 65) {
            byte b7 = bArr[i2 + 2];
            if (b7 != 2) {
                if (b7 != 3) {
                    return;
                }
                int i9 = i2 + 3;
                st.z0(103, (bArr[i9] >> 7) & 1);
                st.z0(104, (bArr[i9] >> 6) & 1);
                return;
            }
            st.z0(100, ((bArr[i2 + 7] << 8) & 65280) | (bArr[i2 + 8] & 255));
            st.z0(102, bArr[i2 + 14] & 255);
            st.z0(101, ((bArr[i2 + 11] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 12] << 8) & 65280) | (bArr[i2 + 13] & 255));
            int i10 = ((bArr[i2 + 9] << 8) & 65280) | ((bArr[i2 + 10] << 0) & 255);
            u0.d.A3((i10 & 128) != 0 ? 1000 - ((65535 - i10) + 1) : i10 + 1000);
            return;
        }
        if (b2 == 116) {
            int i11 = i2 + 3;
            if (((bArr[i11] >> 7) & 1) == 1 || ((bArr[i2 + 4] >> 7) & 1) == 1) {
                o1.x.C(pt.f9201f, 115, new int[]{1}, null, null);
            }
            st.z0(114, (bArr[i11] >> 4) & 7);
            st.z0(113, (bArr[i2 + 4] >> 6) & 1);
            return;
        }
        switch (b2) {
            case 32:
                byte b8 = bArr[i2 + 2];
                byte b9 = bArr[i2 + 3];
                this.f12141c = b8 & 255;
                int i12 = 0;
                while (true) {
                    iArr = this.f12142d;
                    if (i12 < iArr.length) {
                        int i13 = this.f12141c;
                        if (i13 != iArr[i12][0]) {
                            i12++;
                        } else if (i13 != 0) {
                            this.f12140b = i12;
                        }
                    }
                }
                if ((b9 & 255) != 0 && i12 < iArr.length) {
                    l0.b0.l0(iArr[i12][1], 0);
                    l0.b0.l0(this.f12142d[i12][1], 1);
                    break;
                }
                break;
            case 33:
                byte b10 = bArr[i2 + 2];
                byte b11 = bArr[i2 + 3];
                int i14 = i2 + 4;
                byte b12 = bArr[i14];
                int i15 = i2 + 5;
                byte b13 = bArr[i15];
                byte b14 = bArr[i2 + 6];
                byte b15 = bArr[i2 + 7];
                st.z0(10, (b10 >> 7) & 1);
                st.z0(11, (b10 >> 6) & 1);
                st.z0(12, (b10 >> 5) & 1);
                st.z0(14, (b10 >> 2) & 1);
                st.z0(15, (b10 >> 1) & 1);
                st.z0(38, b10 & 1);
                int i16 = (b14 >> 7) & 1;
                st.z0(54, i16);
                st.z0(29, (b14 >> 4) & 3);
                st.z0(67, (b14 >> 3) & 1);
                st.z0(53, (b14 >> 2) & 1);
                st.z0(30, b14 & 3);
                st.z0(36, i16);
                st.z0(55, (b15 >> 3) & 1);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    b12 = bArr[i15];
                    b13 = bArr[i14];
                }
                byte b16 = b13;
                int i17 = b12 & 255;
                if (b12 == -2) {
                    st.z0(27, -2);
                } else if (b12 == -1) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, i17);
                }
                int i18 = b16 & 255;
                if (b16 == -2) {
                    st.z0(28, -2);
                } else if (b16 == -1) {
                    st.z0(28, -3);
                } else {
                    st.z0(28, i18);
                }
                st.z0(18, (b11 >> 7) & 1);
                st.z0(19, (b11 >> 6) & 1);
                st.z0(20, (b11 >> 5) & 1);
                st.z0(21, b11 & DhcpPacket.DHCP_DOMAIN_NAME);
                st.z0(22, (b15 >> 7) & 1);
                st.z0(23, (b15 >> 6) & 1);
                st.z0(24, (b15 >> 5) & 1);
                st.z0(13, (b10 >> 4) & 1);
                st.z0(26, (b10 >> 3) & 1);
                break;
            case 34:
                byte b17 = bArr[i2 + 2];
                byte b18 = bArr[i2 + 3];
                byte b19 = bArr[i2 + 4];
                byte b20 = bArr[i2 + 5];
                int i19 = b17 & 255;
                if (i19 > 10) {
                    i19 = 10;
                } else if (i19 == 0) {
                    i19 = 15;
                }
                u0.d.R2(i19);
                int i20 = b18 & 255;
                if (i20 > 10) {
                    i20 = 10;
                } else if (i20 == 0) {
                    i20 = 15;
                }
                u0.d.S2(i20);
                int i21 = b19 & 255;
                if (i21 > 10) {
                    i21 = 10;
                } else if (i21 == 0) {
                    i21 = 15;
                }
                u0.d.T2(i21);
                int i22 = b20 & 255;
                if (i22 <= 10) {
                    i8 = i22 == 0 ? 15 : i22;
                }
                u0.d.U2(i8);
                break;
            case 35:
                byte b21 = bArr[i2 + 2];
                byte b22 = bArr[i2 + 3];
                byte b23 = bArr[i2 + 4];
                byte b24 = bArr[i2 + 5];
                int i23 = b21 & 255;
                if (i23 > 10) {
                    i23 = 10;
                } else if (i23 == 0) {
                    i23 = 15;
                }
                u0.d.D2(i23);
                int i24 = b22 & 255;
                if (i24 > 10) {
                    i24 = 10;
                } else if (i24 == 0) {
                    i24 = 15;
                }
                u0.d.E2(i24);
                int i25 = b23 & 255;
                if (i25 > 10) {
                    i25 = 10;
                } else if (i25 == 0) {
                    i25 = 15;
                }
                u0.d.F2(i25);
                int i26 = b24 & 255;
                if (i26 <= 10) {
                    i8 = i26 == 0 ? 15 : i26;
                }
                u0.d.G2(i8);
                break;
            case 36:
                byte b25 = bArr[i2 + 3];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b25 >> 1) & 1);
                    st.z0(2, (b25 >> 0) & 1);
                } else {
                    st.z0(1, (b25 >> 0) & 1);
                    st.z0(2, (b25 >> 1) & 1);
                }
                st.z0(3, (b25 >> 2) & 1);
                st.z0(4, (b25 >> 3) & 1);
                st.z0(5, (b25 >> 4) & 1);
                st.z0(0, (b25 >> 5) & 1);
                break;
            case 37:
                st.z0(117, bArr[i2 + 2] & 1);
                break;
            case 38:
                st.l(bArr[i2 + 2], bArr[i2 + 3], false, 11436);
                break;
            case 39:
                st.z0(116, bArr[i2 + 3] & 255);
                break;
        }
    }

    public final synchronized void U3() {
        if (this.f8513a.f8825b == 0) {
            return;
        }
        int i2 = f12132s;
        int i3 = f12133t;
        if (i2 < i3) {
            i2++;
        } else if (i2 > i3) {
            i2--;
        }
        N3(7, i2);
    }

    public final void V3(int i2) {
        z.k.s(-29, -59, 1, (byte) i2);
    }

    @Override // k0.nt
    public void W2() {
        l0.b0.p0(this.f12149k);
        y0.g.f18089d.d(this.f12150l);
        y0.g.f18090e.d(this.f12150l);
        w0.e.f17810a.d(this.f12149k);
        u0.c.f17369a.d(this.f12149k);
        u0.c.f17387s.d(this.f12149k);
        u0.c.f17388t.d(this.f12149k);
        h0.d.f2525c.d(this.f12151m);
        u0.c.f17381m.d(this.f12144f);
        l0.b0.p0(this.f12145g);
        st.r0(this.f12146h);
    }

    public final void W3() {
        Time time = new Time(Time.getCurrentTimezone());
        time.setToNow();
        z.k.s(227, 130, 6, O3((byte) (time.year + DrmManagerClient.ERROR_UNKNOWN)), O3((byte) (time.month + 1)), O3((byte) time.monthDay), O3((byte) time.hour), O3((byte) time.minute), 0);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            b3(iArr[0], iArr[1]);
            return;
        }
        if (i2 == 3) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            a3(iArr[0], iArr[1]);
            return;
        }
        if (i2 == 4) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            d3(iArr[0], iArr[1]);
            return;
        }
        if (i2 == 5) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            c3(iArr[0], iArr[1]);
            return;
        }
        if (i2 == 6 && iArr != null && iArr.length > 0) {
            z.k.s(227, 196, 1, (byte) iArr[0]);
        }
    }

    @Override // k0.nt
    public void Z2(int i2) {
        if (this.f8513a.f8825b == 1) {
            f12133t = E[o1.o0.a(i2, 0, 36)];
        }
    }

    public final void a3(int i2, int i3) {
        z.k.s(227, 113, 2, (byte) i2, (byte) i3);
    }

    public final void b3(int i2, int i3) {
        z.k.s(227, 198, 2, (byte) i2, (byte) i3);
    }

    public final void c3(int i2, int i3) {
        z.k.s(227, 138, 2, (byte) i2, (byte) i3);
    }

    public final void d3(int i2, int i3) {
        z.k.s(227, 118, 2, (byte) i2, (byte) i3);
    }
}

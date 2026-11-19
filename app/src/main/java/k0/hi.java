package k0;

import android.net.ProxyProperties;
import android.net.wifi.BatchedScanSettings;
import android.os.SystemProperties;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class hi extends nt {
    public static int C = 0;
    public static int D = 3;
    public static int E = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6031b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6034e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6032c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f6033d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{7, 2}, new int[]{9, 18}, new int[]{10, 26}, new int[]{21, 6}, new int[]{22, 29}, new int[]{135, 0}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6035f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f6036g = {new int[]{1, 75}, new int[]{2, 74}, new int[]{3, 74}, new int[]{4, 22}, new int[]{5, 54}, new int[]{6, 54}, new int[]{7, 76}, new int[]{8, 53}, new int[]{9, 74}, new int[]{10, 54}, new int[]{11, -1}, new int[]{12, -1}, new int[]{13, -1}, new int[]{14, -1}, new int[]{15, -1}, new int[]{16, 5}, new int[]{17, 18}, new int[]{18, 26}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6037h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6038i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6039j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6040k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f6041l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6042m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f6043n = new b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f6044o = new c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f6045p = new d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f6046q = new e();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f6047r = new f();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f6048s = new g();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f6049t = new h();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f6050u = new i();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f6051v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f6052w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f6053x = ProxyProperties.LOCAL_EXCL_LIST;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public o1.g0 f6054y = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f6055z = 1;
    public final int A = 2;
    public final int B = 3;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            boolean zIs24HourFormat = DateFormat.is24HourFormat(App.c());
            if (hi.this.f6038i == time.hour && hi.this.f6039j == time.minute && hi.this.f6040k == zIs24HourFormat) {
                return;
            }
            z.k.s(227, -56, 4, time.minute, time.hour, zIs24HourFormat ? 1 : 0, 0);
            hi.this.f6038i = time.hour;
            hi.this.f6039j = time.minute;
            hi.this.f6040k = zIs24HourFormat ? 1 : 0;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(hi.this.f6044o);
            hi.this.f6042m = 5;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            hi hiVar = hi.this;
            int i2 = hiVar.f6042m - 1;
            hiVar.f6042m = i2;
            if (i2 <= 0) {
                l0.b0.p0(hiVar.f6044o);
                hi.this.f6042m = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                if (pt.f9195c == 10) {
                    hi hiVar2 = hi.this;
                    hiVar2.B3(hiVar2.f6054y.b(1, 1));
                }
                hi hiVar3 = hi.this;
                hiVar3.z3(hiVar3.f6054y.b(2, 3));
                hi hiVar4 = hi.this;
                hiVar4.A3(hiVar4.f6054y.b(3, 3));
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            switch (pt.f9191a) {
                case 262599:
                case 9306566:
                    z.k.s(227, -30, 1, 9);
                    break;
                case 328135:
                case 9437638:
                    z.k.s(227, -30, 1, 8);
                    break;
                case 5374391:
                    z.k.s(227, -30, 1, 0);
                    break;
                case 5439927:
                    z.k.s(227, -30, 1, 1);
                    break;
                case 5505463:
                    z.k.s(227, -30, 1, 2);
                    break;
                case 5570999:
                    z.k.s(227, -30, 1, 3);
                    break;
                case 5636535:
                    z.k.s(227, -30, 1, 4);
                    break;
                case 5702071:
                    z.k.s(227, -30, 1, 5);
                    break;
                case 5767607:
                    z.k.s(227, -30, 1, 6);
                    break;
                case 5833143:
                    z.k.s(227, -30, 1, 7);
                    break;
                case 5898679:
                    z.k.s(227, -30, 1, 8);
                    break;
                case 5964215:
                    z.k.s(227, -30, 1, 9);
                    break;
                case 9241030:
                    z.k.s(227, -30, 1, 5);
                    break;
                case 9372102:
                    z.k.s(227, -30, 1, 4);
                    break;
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            hi.this.b3();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            hi.this.d3();
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            hi.this.y3((byte) 112, u0.b.l3);
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            hi.this.y3((byte) 113, u0.b.m3);
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2;
            boolean z2;
            int i3 = h0.c.E;
            boolean z3 = true;
            boolean z4 = i3 == 5 || i3 == 3 || i3 == 4;
            switch (i3) {
                case 0:
                default:
                    i2 = 0;
                    break;
                case 1:
                case 2:
                case 6:
                    i2 = 2;
                    break;
                case 3:
                case 4:
                case 5:
                    i2 = 1;
                    break;
            }
            if (hi.this.f6051v != i2) {
                hi.this.f6051v = i2;
                z2 = true;
            } else {
                z2 = false;
            }
            if (hi.this.f6053x.equals(h0.c.f2498h)) {
                z3 = z2;
            } else {
                hi.this.f6053x = h0.c.f2498h;
                if (hi.this.f6053x == null) {
                    hi.this.f6053x = ProxyProperties.LOCAL_EXCL_LIST;
                    z3 = z2;
                }
            }
            if (z3) {
                hi hiVar = hi.this;
                hiVar.C3(hiVar.f6051v, hi.this.f6053x);
                if (hi.this.f6052w != z4) {
                    hi.this.f6052w = z4;
                    hi.this.f6051v = 0;
                }
            }
        }
    }

    public final void A3(int i2) {
        E = i2;
        z.k.s(227, -112, 2, 34, i2);
        st.z0(178, E);
        int iB = this.f6054y.b(3, 0);
        int i3 = E;
        if (iB != i3) {
            this.f6054y.g(3, i3);
        }
    }

    public final void B3(int i2) {
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 > 1) {
            i2 = 1;
        }
        C = i2;
        st.z0(142, i2);
        int iB = this.f6054y.b(1, 0);
        int i3 = C;
        if (iB != i3) {
            this.f6054y.g(1, i3);
        }
    }

    public final void C3(int i2, String str) {
        if (str == null) {
            return;
        }
        char[] charArray = str.toCharArray();
        int[] iArr = new int[charArray.length + 5];
        iArr[0] = -29;
        iArr[1] = -59;
        iArr[2] = (byte) (charArray.length + 2);
        iArr[3] = (byte) i2;
        iArr[4] = 1;
        for (int i3 = 0; i3 < str.length(); i3++) {
            iArr[5 + i3] = (byte) charArray[i3];
        }
        z.k.s(iArr);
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
        switch (iArr[0]) {
            case 33:
                if (iArr[1] == 0) {
                    if (pt.f9203g[10] == 1) {
                        a3(1);
                    }
                } else if (pt.f9203g[10] == 0) {
                    a3(1);
                }
                break;
            case 34:
                if (iArr[1] == 0) {
                    if (pt.f9203g[11] == 1) {
                        a3(23);
                    }
                } else if (pt.f9203g[11] == 0) {
                    a3(23);
                }
                break;
            case 35:
                if (iArr[1] == 0) {
                    if (pt.f9203g[13] == 1) {
                        a3(21);
                    }
                } else if (pt.f9203g[13] == 0) {
                    a3(21);
                }
                break;
            case 36:
                if (iArr[1] == 0) {
                    if (pt.f9203g[65] == 1) {
                        a3(19);
                    }
                } else if (pt.f9203g[65] == 0) {
                    a3(19);
                }
                break;
            case 37:
                if (iArr[1] == 0) {
                    if (pt.f9203g[16] == 1) {
                        a3(20);
                    }
                } else if (pt.f9203g[16] == 0) {
                    a3(20);
                }
                break;
            case 38:
                if (iArr[1] == 0) {
                    if (pt.f9203g[12] == 1) {
                        a3(35);
                    }
                } else if (pt.f9203g[12] == 0) {
                    a3(34);
                }
                break;
            case 39:
                int i2 = iArr[1];
                if (i2 == -2) {
                    a3(9);
                    break;
                } else if (i2 == -1) {
                    a3(10);
                    break;
                }
                break;
            case 41:
                if (iArr[1] == 0) {
                    a3(2);
                } else {
                    a3(3);
                }
                break;
            case 42:
                if (iArr[1] == 0) {
                    a3(4);
                } else {
                    a3(5);
                }
                break;
        }
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8832i = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        otVar.f8840q = 0;
        switch (pt.f9191a) {
            case 5374391:
            case 5439927:
            case 5767607:
            case 5833143:
                otVar.f8840q = 1;
                break;
            case 8585655:
            case 8651191:
                otVar.f8832i = 1;
                break;
        }
        st.A(this.f6045p);
        st.A(this.f6046q);
        st.A(this.f6041l);
        u0.c.f17381m.a(this.f6043n, 1);
        y0.g.f18089d.a(this.f6047r, 1);
        y0.g.f18090e.a(this.f6047r, 1);
        w0.e.f17810a.a(this.f6046q, 1);
        w0.e.f17814e.a(this.f6046q, 1);
        u0.c.f17383o.a(this.f6048s, 1);
        u0.c.f17384p.a(this.f6049t, 1);
        h0.d.f2525c.a(this.f6050u, 1);
        h0.d.f2523a.a(this.f6050u, 1);
        this.f8513a.f8836m = new int[]{33, 34, 35, 36, 37, 38, 39, 41, 42};
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int[][] iArr2;
        int i5;
        byte b2 = bArr[i2];
        if (b2 == 41) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            if (this.f6037h) {
                return;
            }
            int i6 = pt.f9191a;
            if (i6 != 4915639 && i6 != 11207095) {
                st.i(b3, b4, true, 5696);
                return;
            }
            st.i(b3, b4, true, 6362);
        }
        if (b2 == 125) {
            int i7 = bArr[i2 + 2] & 255;
            if (i7 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i8 = i2 + 3;
                    l0.c0.b((bArr[i8] >> 3) & 1, (bArr[i8] >> 4) & 1, 0);
                    return;
                } else {
                    int i9 = i2 + 3;
                    l0.c0.a((bArr[i9] >> 3) & 1, (bArr[i9] >> 4) & 1, 0);
                    return;
                }
            }
            if (i7 == 3) {
                int i10 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i10);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i10}, null, null);
                return;
            } else {
                if (i7 != 8) {
                    return;
                }
                st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                this.f6037h = true;
                return;
            }
        }
        if (b2 == 47) {
            byte b5 = bArr[i2 + 2];
            byte b6 = bArr[i2 + 3];
            this.f6035f = b5 & 255;
            int i11 = 0;
            while (true) {
                iArr = this.f6036g;
                if (i11 >= iArr.length) {
                    break;
                }
                int i12 = this.f6035f;
                if (i12 == iArr[i11][0]) {
                    if (i12 == 0) {
                        break;
                    }
                    this.f6034e = i11;
                    break;
                }
                i11++;
            }
            if ((b6 & 255) != 0) {
                if (i11 < iArr.length) {
                    l0.b0.l0(iArr[i11][1], 0);
                    return;
                }
                return;
            }
            int i13 = this.f6034e;
            if (i13 < iArr.length) {
                i4 = 255;
                if (i13 != 255) {
                    l0.b0.l0(iArr[i13][1], 1);
                }
            } else {
                i4 = 255;
            }
            this.f6034e = i4;
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 112) {
            int i14 = i2 + 2;
            st.z0(103, (bArr[i14] >> 7) & 1);
            st.z0(99, (bArr[i14] >> 6) & 1);
            st.z0(111, (bArr[i14] >> 5) & 1);
            st.z0(107, (bArr[i14] >> 4) & 1);
            st.z0(104, (bArr[i14] >> 3) & 1);
            st.z0(100, (bArr[i14] >> 2) & 1);
            st.z0(112, (bArr[i14] >> 1) & 1);
            st.z0(108, (bArr[i14] >> 0) & 1);
            st.z0(102, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 3] & 255));
            st.z0(98, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(110, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 7] & 255));
            st.z0(106, ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 9] & 255));
            int i15 = i2 + 11;
            st.z0(105, (bArr[i15] >> 7) & 1);
            st.z0(101, (bArr[i15] >> 6) & 1);
            st.z0(113, (bArr[i15] >> 5) & 1);
            st.z0(109, (bArr[i15] >> 4) & 1);
            return;
        }
        if (b2 == 113) {
            st.z0(115, ((bArr[i2 + 3] << 8) & 65280) | (bArr[i2 + 2] & 255));
            st.z0(116, ((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 4] & 255));
            st.z0(117, (bArr[i2 + 6] & 255) | ((bArr[i2 + 8] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 7] << 8) & 65280));
            return;
        }
        switch (b2) {
            case 32:
                byte b7 = bArr[i2 + 2];
                byte b8 = bArr[i2 + 3];
                this.f6032c = b7 & 255;
                int i16 = 0;
                while (true) {
                    iArr2 = this.f6033d;
                    if (i16 < iArr2.length) {
                        int i17 = this.f6032c;
                        if (i17 != iArr2[i16][0]) {
                            i16++;
                        } else if (i17 != 0) {
                            this.f6031b = i16;
                        }
                    }
                }
                if (this.f6032c == 22) {
                    if ((b8 & 255) == 1) {
                        z.k.s(227, -57, 1, 1);
                    }
                } else if ((b8 & 255) == 0) {
                    int i18 = this.f6031b;
                    if (i18 < iArr2.length) {
                        i5 = 255;
                        if (i18 != 255) {
                            l0.b0.l0(iArr2[i18][1], 1);
                        }
                    } else {
                        i5 = 255;
                    }
                    this.f6031b = i5;
                } else if (i16 < iArr2.length) {
                    l0.b0.l0(iArr2[i16][1], 0);
                }
                break;
            case 33:
                int i19 = bArr[i2 + 2] & 255;
                int i20 = bArr[i2 + 3] & 255;
                int i21 = i2 + 4;
                int i22 = bArr[i21] & 255;
                int i23 = i2 + 5;
                int i24 = bArr[i23] & 255;
                int i25 = bArr[i2 + 6] & 255;
                int i26 = bArr[i2 + 7] & 255;
                st.z0(10, (i19 >> 7) & 1);
                st.z0(11, (i19 >> 6) & 1);
                st.z0(12, (i19 >> 5) & 1);
                st.z0(16, (i19 >> 4) & 1);
                st.z0(13, (i19 >> 3) & 1);
                st.z0(14, (i19 >> 2) & 1);
                st.z0(15, (i19 >> 1) & 1);
                st.z0(18, (i20 >> 7) & 1);
                st.z0(19, (i20 >> 6) & 1);
                st.z0(20, (i20 >> 5) & 1);
                st.z0(21, 15 & i20);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i22 = bArr[i23] & 255;
                    i24 = bArr[i21] & 255;
                }
                if (i22 == 0) {
                    st.z0(27, -2);
                } else if (i22 == 127) {
                    st.z0(27, -3);
                } else if (i22 < 31 || i22 > 64) {
                    st.z0(27, -1);
                } else {
                    st.z0(27, i22);
                }
                if (i24 == 0) {
                    st.z0(28, -2);
                } else if (i24 == 127) {
                    st.z0(28, -3);
                } else if (i24 < 31 || i24 > 64) {
                    st.z0(28, -1);
                } else {
                    st.z0(28, i24);
                }
                st.z0(65, (i25 >> 4) & 1);
                st.z0(53, (i25 >> 2) & 1);
                st.z0(37, (i25 >> 6) & 1);
                u0.d.A3((i26 & 128) != 0 ? 1000 - ((256 - i26) * 10) : 1000);
                break;
            case 34:
                u0.d.R2(l0.c0.e1(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.e1(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.e1(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.e1(bArr[i2 + 5] & 255));
                break;
            case 35:
                int i27 = i2 + 2;
                int i28 = bArr[i27] & 255;
                int i29 = i2 + 3;
                int i30 = bArr[i29] & 255;
                int i31 = i2 + 4;
                int i32 = bArr[i31] & 255;
                int i33 = i2 + 5;
                int i34 = bArr[i33] & 255;
                if (i28 == 0 && i30 == 0 && i32 == 0 && i34 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i28 || l0.c0.f13058h != i30 || l0.c0.f13059i != i32 || l0.c0.f13060j != i34) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i28;
                l0.c0.f13058h = i30;
                l0.c0.f13059i = i32;
                l0.c0.f13060j = i34;
                u0.d.D2(l0.c0.e1(bArr[i27] & 255));
                u0.d.E2(l0.c0.e1(bArr[i29] & 255));
                u0.d.F2(l0.c0.e1(bArr[i31] & 255));
                u0.d.G2(l0.c0.e1(bArr[i33] & 255));
                break;
            case 36:
                byte b9 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(2, (b9 >> 6) & 1);
                    st.z0(1, (b9 >> 7) & 1);
                } else {
                    st.z0(2, (b9 >> 7) & 1);
                    st.z0(1, (b9 >> 6) & 1);
                }
                st.z0(4, (b9 >> 5) & 1);
                st.z0(3, (b9 >> 4) & 1);
                st.z0(5, (b9 >> 3) & 1);
                st.z0(0, (b9 >> 2) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f6043n);
        l0.b0.p0(this.f6044o);
        st.r0(this.f6045p);
        st.r0(this.f6046q);
        y0.g.f18089d.d(this.f6047r);
        y0.g.f18090e.d(this.f6047r);
        w0.e.f17810a.d(this.f6046q);
        w0.e.f17814e.d(this.f6046q);
        u0.c.f17383o.d(this.f6048s);
        u0.c.f17384p.d(this.f6049t);
        h0.d.f2525c.d(this.f6050u);
        h0.d.f2523a.d(this.f6050u);
        st.r0(this.f6041l);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 185) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, -32, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1003) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, -57, 1, 1);
            return;
        }
        if (i2 == 2) {
            if (iArr == null || iArr.length <= 0) {
                return;
            }
            z.k.s(227, -125, 2, iArr[0], iArr[1]);
            return;
        }
        if (i2 != 3) {
            return;
        }
        if (iArr[0] == 34) {
            A3(iArr[1]);
        } else if (iArr[0] == 35) {
            z3(iArr[1]);
        } else {
            z.k.s(227, -112, 2, iArr[0], iArr[1]);
        }
    }

    public final void a3(int i2) {
        z.k.s(227, -32, 2, i2, 1);
        a.i.a0(100L);
        z.k.s(227, -32, 2, i2, 0);
    }

    public final void b3() {
        int[] iArr = new int[10];
        int i2 = 0;
        iArr[0] = 192;
        iArr[1] = 8;
        c3(iArr);
        int i3 = u0.b.D;
        if (i3 == 1) {
            int i4 = w0.d.f17792i;
            int i5 = w0.d.f17793j & 255;
            int i6 = w0.d.f17791h;
            if (i6 == 65536) {
                iArr[4] = 1;
            } else if (i6 == 65537) {
                iArr[4] = 2;
            } else if (i6 == 65538) {
                iArr[4] = 0;
            } else if (i6 == 0) {
                iArr[4] = 17;
            } else if (i6 == 1) {
                iArr[4] = 18;
            }
            iArr[5] = i4 & 255;
            iArr[6] = (i4 >> 8) & 255;
            iArr[7] = (i5 % 6) + 1;
            iArr[8] = 0;
            iArr[9] = 0;
        } else if (i3 != 4) {
            if (i3 == 8 || i3 == 9) {
                int i7 = u0.b.v3;
                iArr[4] = i7 & 255;
                iArr[5] = (i7 >> 8) & 255;
                int i8 = u0.b.u3;
                iArr[6] = i8 & 255;
                iArr[7] = (i8 >> 8) & 255;
                int i9 = u0.b.w3;
                iArr[8] = i9 / 60;
                iArr[9] = i9 % 60;
            }
        } else if (o0.e.H == 1) {
            iArr[4] = 0;
            iArr[5] = o0.e.B & 255;
            iArr[6] = o0.e.C & 255;
            int i10 = o0.e.f16789r;
            iArr[7] = i10 / BatchedScanSettings.MAX_INTERVAL_SEC;
            iArr[8] = (i10 % BatchedScanSettings.MAX_INTERVAL_SEC) / 60;
            iArr[9] = i10 % 60;
        } else {
            int i11 = o0.e.C;
            iArr[4] = i11 & 255;
            iArr[5] = (i11 >> 8) & 255;
            int i12 = o0.e.B;
            iArr[6] = i12 & 255;
            iArr[7] = (i12 >> 8) & 255;
            int i13 = o0.e.f16789r;
            iArr[8] = i13 / 60;
            iArr[9] = i13 % 60;
        }
        int[] iArr2 = new int[11];
        iArr2[0] = 227;
        while (i2 < 10) {
            int i14 = i2 + 1;
            iArr2[i14] = iArr[i2];
            i2 = i14;
        }
        z.k.s(iArr2);
    }

    public final void c3(int[] iArr) {
        if (iArr == null || iArr.length < 3) {
            return;
        }
        switch (u0.b.D) {
            case 1:
                iArr[2] = 1;
                iArr[3] = 1;
                break;
            case 2:
                iArr[2] = 11;
                iArr[3] = 0;
                break;
            case 3:
                iArr[2] = 11;
                iArr[3] = 16;
                break;
            case 4:
                int i2 = o0.e.H;
                if (i2 == 1) {
                    iArr[2] = 2;
                    iArr[3] = 16;
                } else if (i2 == 2) {
                    iArr[2] = 9;
                    iArr[3] = 16;
                } else if (i2 == 3) {
                    iArr[2] = 9;
                    iArr[3] = 16;
                }
                break;
            case 5:
                iArr[2] = 7;
                iArr[3] = 48;
                break;
            case 6:
                iArr[2] = 3;
                iArr[3] = 48;
                break;
            case 7:
                iArr[2] = 6;
                iArr[3] = 18;
                break;
            case 8:
            case 9:
            case 10:
                iArr[2] = 8;
                iArr[3] = 16;
                break;
            default:
                iArr[2] = 0;
                iArr[3] = 0;
                break;
        }
    }

    public final void d3() {
        int i2 = 0;
        int[] iArr = {196, 1, y0.f.C0};
        if (y0.f.f18050i == 1 || y0.f.C0 == 0) {
            iArr[2] = 128;
        }
        if (y0.f.C0 > 36) {
            iArr[2] = 36;
        }
        int[] iArr2 = new int[4];
        iArr2[0] = 227;
        while (i2 < 3) {
            int i3 = i2 + 1;
            iArr2[i3] = iArr[i2];
            i2 = i3;
        }
        z.k.s(iArr2);
    }

    public final void y3(byte b2, String str) {
        if (str == null) {
            return;
        }
        int length = str.length();
        int i2 = length << 1;
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < length; i3++) {
            int iCodePointAt = str.codePointAt(i3);
            int i4 = i3 << 1;
            bArr[i4] = (byte) ((iCodePointAt >> 8) & 255);
            bArr[i4 + 1] = (byte) (iCodePointAt & 255);
        }
        int[] iArr = new int[(i2 & 255) + 5];
        iArr[0] = -29;
        iArr[1] = b2;
        iArr[2] = (byte) (i2 + 1);
        iArr[3] = 17;
        for (int i5 = 0; i5 < i2; i5++) {
            iArr[4 + i5] = bArr[i5];
        }
        z.k.s(iArr);
    }

    public final void z3(int i2) {
        D = i2;
        z.k.s(227, -112, 2, 35, i2);
        st.z0(177, D);
        int iB = this.f6054y.b(2, 0);
        int i3 = D;
        if (iB != i3) {
            this.f6054y.g(2, i3);
        }
    }
}

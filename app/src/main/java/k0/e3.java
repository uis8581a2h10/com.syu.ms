package k0;

import android.net.ProxyProperties;
import android.net.dhcp.DhcpPacket;
import android.opengl.GLES10;
import android.os.Process;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class e3 extends nt {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f4573v;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4576d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4579g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o1.g0 f4574b = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4575c = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4577e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[][] f4578f = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{7, 2}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{23, 5}, new int[]{24, 63}, new int[]{19, 3}, new int[]{20, 4}, new int[]{22, 29}, new int[]{129, 7}, new int[]{130, 8}, new int[]{134, 12}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4580h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[][] f4581i = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 4}, new int[]{4, 3}, new int[]{7, 54}, new int[]{8, 13}, new int[]{9, 18}, new int[]{10, 26}, new int[]{11, 9}, new int[]{12, 1}, new int[]{49, 0}, new int[]{50, 6}, new int[]{51, 74}, new int[]{52, 75}, new int[]{53, -1}, new int[]{54, 53}, new int[]{55, 18}, new int[]{56, 40}, new int[]{57, 41}, new int[]{58, 42}, new int[]{59, 43}, new int[]{60, 44}, new int[]{61, 45}, new int[]{62, 29}, new int[]{63, 25}, new int[]{64, 5}, new int[]{65, 16}, new int[]{66, 54}};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4582j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f4583k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f4584l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte f4585m = 5;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f4586n = new d();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f4587o = new e();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f4588p = new f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f4589q = new g();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Runnable f4590r = new h();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Runnable f4591s = new i();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Runnable f4592t = new j();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Runnable f4593u = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e3.this.g3(h0.c.f2498h);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.e();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.s0();
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e3 e3Var = e3.this;
            e3Var.f4585m = (byte) 5;
            l0.b0.b(e3Var.f4587o);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e3 e3Var = e3.this;
            byte b2 = (byte) (e3Var.f4585m - 1);
            e3Var.f4585m = b2;
            if (b2 > 0) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
                z.k.s(227, 144, 2, 48, 0);
            } else {
                l0.b0.p0(e3Var.f4587o);
                e3.this.f4585m = (byte) 5;
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z.k.s(227, -112, 2, 22, 0);
            z.k.s(227, -112, 2, 113, 0);
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 200, 4, 0, !DateFormat.is24HourFormat(App.c()) ? 1 : 0, time.hour, time.minute);
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e3.this.e3((byte) 2, u0.b.l3);
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e3.this.e3((byte) 4, u0.b.m3);
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e3.this.e3((byte) 3, u0.b.n3);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8838o = 1;
        if (pt.a()) {
            y0.g.f18089d.a(this.f4584l, 1);
            y0.g.f18090e.a(this.f4584l, 1);
            w0.e.f17810a.a(this.f4583k, 1);
            u0.c.f17369a.a(this.f4583k, 1);
            u0.c.f17387s.a(this.f4583k, 1);
            u0.c.f17388t.a(this.f4583k, 1);
            l0.b0.b(this.f4583k);
        }
        this.f4574b.a();
        st.A(this.f4589q);
        f3(this.f4574b.b(1, 0));
        u0.c.f17383o.a(this.f4590r, 1);
        u0.c.f17384p.a(this.f4591s, 1);
        u0.c.f17385q.a(this.f4592t, 1);
        h0.d.f2525c.a(this.f4593u, 1);
        u0.c.f17381m.a(this.f4586n, 1);
        if (o1.q0.v()) {
            st.z(this.f4588p);
        }
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        byte b2 = bArr[i2];
        if (b2 == -48) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
        }
        if (b2 == 22) {
            int i4 = i2 + 3;
            int i5 = i2 + 2;
            st.z0(98, ((bArr[i4] << 8) & 65280) | (bArr[i5] & 255));
            st.z0(1032, (bArr[i5] & 255) | ((bArr[i4] << 8) & 65280));
            return;
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 113) {
            int i6 = i2 + 3;
            int i7 = i2 + 2;
            st.z0(99, ((bArr[i6] << 8) & 65280) | (bArr[i7] & 255));
            st.z0(1032, (bArr[i7] & 255) | ((bArr[i6] << 8) & 65280));
            return;
        }
        if (b2 == 125) {
            int i8 = bArr[i2 + 2] & 255;
            if (i8 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i9 = i2 + 3;
                    l0.c0.b((bArr[i9] >> 3) & 1, (bArr[i9] >> 4) & 1, 0);
                    return;
                } else {
                    int i10 = i2 + 3;
                    l0.c0.a((bArr[i10] >> 3) & 1, (bArr[i10] >> 4) & 1, 0);
                    return;
                }
            }
            if (i8 == 3) {
                int i11 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i11);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i11}, null, null);
                return;
            } else {
                if (i8 != 8) {
                    return;
                }
                st.i(bArr[i2 + 3], bArr[i2 + 4], true, 540);
                this.f4582j = true;
                return;
            }
        }
        if (b2 == 41) {
            if (this.f4582j) {
                return;
            }
            st.i(bArr[i2 + 2], bArr[i2 + 3], true, GLES10.GL_AMBIENT);
            return;
        }
        if (b2 == 42) {
            byte b5 = bArr[i2 + 2];
            byte b6 = bArr[i2 + 3];
            this.f4580h = b5 & 255;
            int i12 = 0;
            while (true) {
                iArr = this.f4581i;
                if (i12 >= iArr.length) {
                    break;
                }
                int i13 = this.f4580h;
                if (i13 == iArr[i12][0]) {
                    if (i13 == 0) {
                        break;
                    }
                    this.f4579g = i12;
                    break;
                }
                i12++;
            }
            int i14 = b6 & 255;
            if (i14 == 1) {
                if (i12 < iArr.length) {
                    l0.b0.l0(iArr[i12][1], 0);
                    return;
                }
                return;
            } else {
                if (i14 == 0) {
                    int i15 = this.f4579g;
                    if (i15 < iArr.length && i15 != 255) {
                        l0.b0.l0(iArr[i15][1], 1);
                    }
                    this.f4579g = 255;
                    return;
                }
                return;
            }
        }
        switch (b2) {
            case 32:
                byte b7 = bArr[i2 + 2];
                byte b8 = bArr[i2 + 3];
                this.f4577e = b7 & 255;
                int i16 = 0;
                while (true) {
                    iArr2 = this.f4578f;
                    if (i16 < iArr2.length) {
                        int i17 = this.f4577e;
                        if (i17 != iArr2[i16][0]) {
                            i16++;
                        } else if (i17 != 0) {
                            this.f4576d = i16;
                        }
                    }
                }
                int i18 = b8 & 255;
                if (i18 != 1) {
                    if (i18 == 0) {
                        int i19 = this.f4576d;
                        if (i19 < iArr2.length && i19 != 255) {
                            l0.b0.l0(iArr2[i19][1], 1);
                        }
                        this.f4576d = 255;
                    }
                } else if (i16 < iArr2.length) {
                    l0.b0.l0(iArr2[i16][1], 0);
                }
                break;
            case 33:
                byte b9 = bArr[i2 + 2];
                st.z0(10, (b9 >> 7) & 1);
                st.z0(11, (b9 >> 6) & 1);
                int[] iArr3 = new int[1];
                iArr3[0] = (b9 & 32) == 0 ? 0 : 1;
                st.z0(12, iArr3);
                st.z0(13, (b9 >> 3) & 1);
                st.z0(14, (b9 >> 2) & 1);
                st.z0(16, (b9 >> 0) & 1);
                byte b10 = bArr[i2 + 3];
                st.z0(18, (b10 >> 7) & 1);
                st.z0(19, (b10 >> 6) & 1);
                st.z0(20, (b10 >> 5) & 1);
                int i20 = b10 & DhcpPacket.DHCP_DOMAIN_NAME;
                if (i20 > 7) {
                    i20 = 7;
                }
                st.z0(21, i20);
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    byte b11 = bArr[i2 + 5];
                    int i21 = i2 + 6;
                    if ((bArr[i21] & 2) == 0) {
                        if (b11 == -1) {
                            st.z0(27, -3);
                        } else if (b11 != 0) {
                            st.z0(27, b11 & 255);
                        } else {
                            st.z0(27, -2);
                        }
                    }
                    byte b12 = bArr[i2 + 4];
                    if ((bArr[i21] & 2) == 0) {
                        if (b12 == -1) {
                            st.z0(28, -3);
                        } else if (b12 != 0) {
                            st.z0(28, b12 & 255);
                        } else {
                            st.z0(28, -2);
                        }
                    }
                } else {
                    byte b13 = bArr[i2 + 4];
                    int i22 = i2 + 6;
                    if ((bArr[i22] & 2) == 0) {
                        if (b13 == -1) {
                            st.z0(27, -3);
                        } else if (b13 != 0) {
                            st.z0(27, b13 & 255);
                        } else {
                            st.z0(27, -2);
                        }
                    }
                    byte b14 = bArr[i2 + 5];
                    if ((bArr[i22] & 2) == 0) {
                        if (b14 == -1) {
                            st.z0(28, -3);
                        } else if (b14 != 0) {
                            st.z0(28, b14 & 255);
                        } else {
                            st.z0(28, -2);
                        }
                    }
                }
                byte b15 = bArr[i2 + 6];
                st.z0(65, (b15 >> 7) & 1);
                st.z0(37, (b15 >> 0) & 1);
                break;
            case 34:
                if (pt.a()) {
                    u0.d.R2(a3(bArr[i2 + 2] & 255));
                    u0.d.S2(a3(bArr[i2 + 3] & 255));
                    u0.d.T2(a3(bArr[i2 + 4] & 255));
                    u0.d.U2(a3(bArr[i2 + 5] & 255));
                }
                break;
            case 35:
                if (pt.a()) {
                    int i23 = i2 + 2;
                    int i24 = bArr[i23] & 255;
                    int i25 = i2 + 3;
                    int i26 = bArr[i25] & 255;
                    int i27 = i2 + 4;
                    int i28 = bArr[i27] & 255;
                    int i29 = i2 + 5;
                    int i30 = bArr[i29] & 255;
                    if (i24 == 0 && i26 == 0 && i28 == 0 && i30 == 0) {
                        u0.d.C2(0);
                    } else if ((l0.c0.f13057g != i24 || l0.c0.f13058h != i26 || l0.c0.f13059i != i28 || l0.c0.f13060j != i30) && u0.b.f17342o == 0) {
                        u0.d.C2(1);
                        l0.c0.f13061k = 4;
                        l0.b0.b(l0.c0.f13062l);
                    }
                    l0.c0.f13057g = i24;
                    l0.c0.f13058h = i26;
                    l0.c0.f13059i = i28;
                    l0.c0.f13060j = i30;
                    u0.d.D2(a3(bArr[i23] & 255));
                    u0.d.E2(a3(bArr[i25] & 255));
                    u0.d.F2(a3(bArr[i27] & 255));
                    u0.d.G2(a3(bArr[i29] & 255));
                }
                break;
            case 36:
                byte b16 = bArr[i2 + 2];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b16 >> 7) & 1);
                    st.z0(2, (b16 >> 6) & 1);
                } else {
                    st.z0(1, (b16 >> 6) & 1);
                    st.z0(2, (b16 >> 7) & 1);
                }
                st.z0(3, (b16 >> 4) & 1);
                st.z0(4, (b16 >> 5) & 1);
                st.z0(5, (b16 >> 3) & 1);
                st.z0(0, (b16 >> 2) & 1);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f4574b.j();
        st.r0(this.f4589q);
        u0.c.f17383o.d(this.f4590r);
        u0.c.f17384p.d(this.f4591s);
        u0.c.f17385q.d(this.f4592t);
        h0.d.f2525c.d(this.f4593u);
        st.q0(this.f4588p);
        l0.b0.p0(this.f4583k);
        y0.g.f18089d.d(this.f4584l);
        y0.g.f18090e.d(this.f4584l);
        w0.e.f17810a.d(this.f4583k);
        u0.c.f17369a.d(this.f4583k);
        u0.c.f17387s.d(this.f4583k);
        u0.c.f17388t.d(this.f4583k);
        u0.c.f17381m.d(this.f4586n);
        l0.b0.p0(this.f4587o);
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
        if (i2 == 1005 && iArr != null && iArr.length > 0) {
            f3(iArr[0]);
        }
    }

    public final int a3(int i2) {
        if (i2 == 0) {
            return 15;
        }
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 3;
        }
        if (i2 != 3) {
            return i2 != 4 ? 15 : 9;
        }
        return 6;
    }

    public final void e3(byte b2, String str) {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        int[] iArr = new int[36];
        iArr[0] = 227;
        iArr[1] = 203;
        iArr[2] = 33;
        iArr[3] = b2;
        int length = str.length() <= 15 ? str.length() : 15;
        for (int i2 = 0; i2 < length; i2++) {
            int iCodePointAt = str.codePointAt(i2);
            int i3 = i2 << 1;
            iArr[i3 + 5] = (iCodePointAt >> 8) & 255;
            iArr[i3 + 4] = iCodePointAt & 255;
        }
        z.k.s(iArr);
    }

    public final void f3(int i2) {
        if (i2 < 0) {
            i2 = 0;
        } else if (i2 > 3) {
            i2 = 3;
        }
        f4573v = i2;
        if (i2 == 0) {
            z.k.s(227, -58, 2, 64, 1);
        } else if (i2 == 1) {
            z.k.s(227, -58, 2, 64, 0);
        } else if (i2 == 2) {
            z.k.s(227, -58, 2, 64, 2);
        } else if (i2 == 3) {
            z.k.s(227, -58, 2, 64, 3);
        }
        st.z0(Process.MEDIA_UID, f4573v);
        int iB = this.f4574b.b(1, 0);
        int i3 = f4573v;
        if (iB != i3) {
            this.f4574b.g(1, i3);
        }
    }

    public final void g3(String str) {
        if (str == null) {
            return;
        }
        int length = str.length() <= 32 ? str.length() : 32;
        int[] iArr = new int[36];
        iArr[0] = -29;
        iArr[1] = -53;
        iArr[2] = 33;
        iArr[3] = 1;
        int i2 = length + 4;
        for (int i3 = 4; i3 < i2; i3++) {
            iArr[i3] = (byte) (str.charAt(i3 - 4) & 255);
        }
        iArr[i2] = 15;
        z.k.s(iArr);
    }
}

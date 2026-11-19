package k0;

import android.content.pm.PackageManager;
import android.net.ProxyProperties;
import android.os.SystemProperties;
import android.text.format.DateFormat;
import android.text.format.Time;
import app.App;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public class xk extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12218b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12221e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12219c = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f12220d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, 26}, new int[]{8, 3}, new int[]{9, 4}, new int[]{12, 2}, new int[]{15, 29}, new int[]{16, 6}, new int[]{23, 1}, new int[]{43, 5}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12222f = 255;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f12223g = {new int[]{1, 0}, new int[]{16, 16}, new int[]{43, 5}, new int[]{44, 2}, new int[]{47, 9}, new int[]{57, 25}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12224h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12225i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Runnable f12226j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Runnable f12227k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f12228l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f12229m = new d();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f12230n = new e();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12231o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f12232p = new f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f12233q = new g();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            xk.this.a3();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            xk.this.d3((byte) -110, u0.b.l3);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            xk.this.d3((byte) -109, u0.b.n3);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            xk.this.d3((byte) -108, u0.b.m3);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            long millis = time.toMillis(false) / 10000;
            z.k.s(227, 10, -53, 0, (byte) time.hour, (byte) time.minute, (byte) time.second, 0, DateFormat.is24HourFormat(App.c()) ? (byte) 1 : (byte) 0, 0, 0, 0, 0);
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(xk.this.f12233q);
            xk xkVar = xk.this;
            xkVar.f12231o = 5;
            xkVar.f12224h = 0;
            xkVar.f12225i = 0;
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            xk xkVar = xk.this;
            int i2 = xkVar.f12231o - 1;
            xkVar.f12231o = i2;
            if (i2 <= 0) {
                l0.b0.p0(xkVar.f12233q);
                xk.this.f12231o = 5;
                return;
            }
            if (u0.b.f17301a0 == 1) {
                if (i2 <= 1) {
                    int i3 = y0.f.f18032c;
                    z.k.s(227, 13, 145, 32, (i3 / 10) + 48, (i3 % 10) + 48, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0);
                }
                int i4 = pt.f9191a;
                if (i4 == 3932606) {
                    z.k.s(227, 2, 36, 2, 83);
                } else {
                    if (i4 != 4129212) {
                        return;
                    }
                    z.k.s(227, 2, 36, 1, 83);
                }
            }
        }
    }

    public static int b3() {
        int i2 = 3;
        switch (u0.b.D) {
            case 0:
            case 7:
            default:
                i2 = 9;
                break;
            case 1:
                int i3 = w0.d.f17791h;
                if (i3 - 65536 == 0) {
                    i2 = 1;
                } else if (1 == i3 - 65536) {
                    i2 = 2;
                } else if (2 != i3 - 65536) {
                    if (i3 + 0 != 0) {
                        i2 = 1 != i3 - 0 ? 9 : 5;
                    } else {
                        i2 = 4;
                    }
                }
                break;
            case 2:
                i2 = 10;
                break;
            case 3:
                i2 = 133;
                break;
            case 4:
                int i4 = o0.e.H;
                if (i4 == 1) {
                    i2 = 13;
                } else if (i4 != 2) {
                    i2 = i4 != 3 ? 9 : 13;
                } else {
                    i2 = 25;
                }
                break;
            case 5:
                i2 = 12;
                break;
            case 6:
                i2 = 8;
                break;
            case 8:
            case 9:
            case 10:
                i2 = 13;
                break;
        }
        if (u0.b.f17342o == 1) {
            return 16;
        }
        if (u0.b.f17315f == 0) {
            return 0;
        }
        return i2;
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 0;
        otVar.f8830g = 0;
        otVar.f8838o = 1;
        otVar.f8840q = 0;
        otVar.f8832i = 0;
        otVar.f8831h = 0;
        u0.c.f17381m.a(this.f12232p, 1);
        if (pt.f9191a != 4129212) {
            return;
        }
        this.f8513a.f8832i = 1;
        st.A(this.f12230n);
        u0.c.f17383o.a(this.f12227k, 1);
        u0.c.f17384p.a(this.f12229m, 1);
        u0.c.f17385q.a(this.f12228l, 1);
        w0.e.f17810a.a(this.f12226j, 1);
        w0.e.f17814e.a(this.f12226j, 1);
        u0.c.f17369a.a(this.f12226j, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        int[][] iArr2;
        byte b2 = bArr[i2 + 1];
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
        }
        if (b2 == 26) {
            int i8 = i2 + 4;
            l0.c0.N1((bArr[i8] >> 0) & 1, (bArr[i8] >> 1) & 1, (bArr[i8] >> 2) & 1);
            return;
        }
        if (b2 == 65) {
            u0.d.R2(l0.c0.E0(bArr[i2 + 2] & 255));
            u0.d.S2(l0.c0.E0(bArr[i2 + 3] & 255));
            u0.d.T2(l0.c0.E0(bArr[i2 + 4] & 255));
            u0.d.U2(l0.c0.E0(bArr[i2 + 5] & 255));
            int i9 = i2 + 6;
            int i10 = bArr[i9] & 255;
            int i11 = i2 + 7;
            int i12 = bArr[i11] & 255;
            int i13 = i2 + 8;
            int i14 = bArr[i13] & 255;
            int i15 = i2 + 9;
            int i16 = bArr[i15] & 255;
            if (i10 == 255 && i12 == 255 && i14 == 255 && i16 == 255) {
                u0.d.C2(0);
            } else if ((l0.c0.f13057g != i10 || l0.c0.f13058h != i12 || l0.c0.f13059i != i14 || l0.c0.f13060j != i16) && u0.b.f17342o == 0) {
                u0.d.C2(1);
                l0.c0.f13061k = 4;
                l0.b0.b(l0.c0.f13062l);
            }
            l0.c0.f13057g = i10;
            l0.c0.f13058h = i12;
            l0.c0.f13059i = i14;
            l0.c0.f13060j = i16;
            u0.d.D2(l0.c0.E0(bArr[i9] & 255));
            u0.d.E2(l0.c0.E0(bArr[i11] & 255));
            u0.d.F2(l0.c0.E0(bArr[i13] & 255));
            u0.d.G2(l0.c0.E0(bArr[i15] & 255));
            return;
        }
        if (b2 == 97) {
            int i17 = i2 + 2;
            st.z0(103, (bArr[i17] >> 4) & 7);
            st.z0(104, (bArr[i17] >> 2) & 3);
            st.z0(105, (bArr[i17] >> 1) & 1);
            st.z0(106, (bArr[i17] >> 0) & 1);
            st.z0(107, 255 & (bArr[i2 + 3] >> 0));
            st.z0(108, (bArr[i2 + 4] >> 0) & 15);
            int i18 = i2 + 5;
            st.z0(109, (bArr[i18] >> 4) & 7);
            st.z0(110, (bArr[i18] >> 3) & 1);
            st.z0(111, (bArr[i18] >> 2) & 1);
            st.z0(112, (bArr[i18] >> 0) & 3);
            int i19 = i2 + 6;
            st.z0(113, (bArr[i19] >> 5) & 1);
            st.z0(114, (bArr[i19] >> 4) & 1);
            st.z0(115, (bArr[i19] >> 1) & 7);
            st.z0(116, (bArr[i19] >> 0) & 1);
            int i20 = i2 + 7;
            st.z0(117, (bArr[i20] >> 4) & 15);
            st.z0(118, (bArr[i20] >> 3) & 1);
            int i21 = i2 + 8;
            st.z0(119, (bArr[i21] >> 7) & 1);
            st.z0(120, (bArr[i21] >> 6) & 1);
            st.z0(121, (bArr[i21] >> 5) & 1);
            st.z0(122, (bArr[i21] >> 4) & 1);
            st.z0(123, (bArr[i21] >> 3) & 1);
            st.z0(124, (bArr[i21] >> 2) & 1);
            st.z0(125, (bArr[i21] >> 1) & 1);
            st.z0(126, (bArr[i21] >> 0) & 1);
            return;
        }
        if (b2 == 33) {
            this.f12222f = bArr[i2 + 2] & 255;
            int i22 = bArr[i2 + 3] & 255;
            int i23 = 0;
            while (true) {
                iArr = this.f12223g;
                if (i23 >= iArr.length) {
                    break;
                }
                int i24 = this.f12222f;
                if (i24 == iArr[i23][0]) {
                    if (i24 == 0) {
                        break;
                    }
                    this.f12221e = i23;
                    break;
                }
                i23++;
            }
            int i25 = i22 & 255;
            if (i25 == 1) {
                if (i23 < iArr.length) {
                    l0.b0.l0(iArr[i23][1], 0);
                    return;
                }
                return;
            } else {
                if (i25 == 0) {
                    int i26 = this.f12221e;
                    if (i26 < iArr.length && i26 != 255) {
                        l0.b0.l0(iArr[i26][1], 1);
                    }
                    this.f12221e = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 34) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            if (b3 != 1) {
                if (b3 == 2 && b4 != (i4 = this.f12225i)) {
                    if (b4 > i4) {
                        for (int i27 = 0; i27 < b4 - this.f12225i; i27++) {
                            l0.b0.l0(31, 0);
                        }
                        l0.b0.l0(31, 1);
                    } else if (b4 < i4) {
                        for (int i28 = 0; i28 < this.f12225i - b4; i28++) {
                            l0.b0.l0(30, 0);
                        }
                        l0.b0.l0(30, 1);
                    }
                    this.f12225i = b4;
                    return;
                }
                return;
            }
            int i29 = this.f12224h;
            if (b4 != i29) {
                if (b4 > i29) {
                    for (int i30 = 0; i30 < b4 - this.f12224h; i30++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                } else if (b4 < i29) {
                    for (int i31 = 0; i31 < this.f12224h - b4; i31++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                }
                this.f12224h = b4;
                return;
            }
            return;
        }
        if (b2 == 49) {
            int i32 = i2 + 2;
            st.z0(10, (bArr[i32] >> 6) & 1);
            st.z0(11, (bArr[i32] >> 0) & 1);
            int i33 = i2 + 3;
            st.z0(12, (bArr[i33] >> 4) & 1);
            st.z0(13, (bArr[i33] >> 3) & 1);
            int i34 = i2 + 4;
            st.z0(65, (bArr[i34] >> 4) & 1);
            st.z0(16, (bArr[i34] >> 5) & 1);
            byte b5 = bArr[i2 + 6];
            if (b5 != 1) {
                if (b5 == 2) {
                    i5 = 0;
                    i7 = 1;
                } else if (b5 == 3) {
                    i5 = 0;
                    i7 = 0;
                    i6 = 1;
                } else if (b5 != 4) {
                    i5 = 0;
                    i7 = 0;
                } else {
                    i7 = 0;
                    i5 = 1;
                    i6 = 1;
                }
                i6 = i7;
            } else {
                i5 = 0;
                i6 = 0;
                i7 = 1;
            }
            st.z0(18, i5);
            st.z0(19, i7);
            st.z0(20, i6);
            st.z0(21, bArr[i2 + 7] & 255);
            int i35 = bArr[i2 + 8] & 255;
            if (i35 == 254) {
                st.z0(27, -2);
                return;
            } else if (i35 == 255) {
                st.z0(27, -3);
                return;
            } else {
                st.z0(27, i35 * 5);
                return;
            }
        }
        if (b2 == 50) {
            st.z0(100, bArr[i2 + 11] & 255);
            st.z0(101, bArr[i2 + 12] & 255);
            st.z0(102, bArr[i2 + 13] & 255);
            return;
        }
        switch (b2) {
            case 17:
                byte b6 = bArr[i2 + 4];
                byte b7 = bArr[i2 + 5];
                this.f12219c = b6 & 255;
                int i36 = 0;
                while (true) {
                    iArr2 = this.f12220d;
                    if (i36 < iArr2.length) {
                        int i37 = this.f12219c;
                        if (i37 != iArr2[i36][0]) {
                            i36++;
                        } else if (i37 != 0) {
                            this.f12218b = i36;
                        }
                    }
                }
                int i38 = b7 & 255;
                if (i38 == 1) {
                    if (i36 < iArr2.length) {
                        l0.b0.l0(iArr2[i36][1], 0);
                    }
                } else if (i38 == 0) {
                    int i39 = this.f12218b;
                    if (i39 < iArr2.length && i39 != 255) {
                        l0.b0.l0(iArr2[i39][1], 1);
                    }
                    this.f12218b = 255;
                }
                int i40 = bArr[i2 + 6] & 255;
                st.z0(1031, i40);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i40}, null, null);
                st.i(bArr[i2 + 9] & 255, bArr[i2 + 8] & 255, true, 540);
                break;
            case 18:
                byte b8 = bArr[i2 + 4];
                if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                    st.z0(1, (b8 >> 6) & 1);
                    st.z0(2, (b8 >> 7) & 1);
                } else {
                    st.z0(1, (b8 >> 7) & 1);
                    st.z0(2, (b8 >> 6) & 1);
                }
                st.z0(3, (b8 >> 5) & 1);
                st.z0(4, (b8 >> 4) & 1);
                st.z0(5, (b8 >> 3) & 1);
                st.z0(0, (b8 >> 2) & 1);
                break;
            case 19:
                st.z0(99, (bArr[i2 + 5] & 255) | ((bArr[i2 + 4] << 8) & 65280));
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f12232p);
        l0.b0.p0(this.f12233q);
        st.r0(this.f12230n);
        u0.c.f17383o.d(this.f12227k);
        u0.c.f17384p.d(this.f12229m);
        u0.c.f17385q.d(this.f12228l);
        w0.e.f17810a.d(this.f12226j);
        w0.e.f17814e.d(this.f12226j);
        u0.c.f17369a.d(this.f12226j);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 127) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            z.k.s(227, 2, 61, iArr[0], iArr[1]);
            return;
        }
        if (i2 == 1) {
            z.k.s(227, 4, 111, iArr[0], iArr[1], iArr[2], iArr[3]);
        } else if (i2 == 2) {
            z.k.s(227, 3, 106, 5, 1, iArr[0]);
        } else {
            if (i2 != 3) {
                return;
            }
            z.k.s(227, 2, PackageManager.INSTALL_PARSE_FAILED_UNEXPECTED_EXCEPTION, 1, iArr[0]);
        }
    }

    public void a3() {
        int[] iArr = new int[15];
        int i2 = 0;
        for (int i3 = 0; i3 < 15; i3++) {
            iArr[i3] = 32;
        }
        iArr[0] = 13;
        iArr[1] = 145;
        iArr[2] = b3();
        if (u0.b.D == 1) {
            iArr[3] = 48;
            iArr[4] = ((w0.d.f17793j & 255) % 6) + 1 + 48;
            int i4 = w0.d.f17791h;
            if (i4 - 65536 == 0 || 1 == i4 - 65536 || 2 == i4 - 65536) {
                int i5 = w0.d.f17792i;
                iArr[10] = i5 / 10000 == 0 ? (i5 / 10000) + 32 : (i5 / 10000) + 48;
                iArr[11] = ((i5 % 10000) / 1000) + 48;
                iArr[12] = ((i5 % 1000) / 100) + 48;
                iArr[13] = 46;
                iArr[14] = ((i5 % 100) / 10) + 48;
            } else {
                int i6 = w0.d.f17792i;
                if ((i6 % 10000) / 1000 == 1) {
                    iArr[11] = ((i6 % 10000) / 1000) + 48;
                    iArr[12] = ((i6 % 1000) / 100) + 48;
                    iArr[13] = ((i6 % 100) / 10) + 48;
                    iArr[14] = (i6 % 10) + 48;
                } else {
                    iArr[12] = ((i6 % 1000) / 100) + 48;
                    iArr[13] = ((i6 % 100) / 10) + 48;
                    iArr[14] = (i6 % 10) + 48;
                }
            }
        }
        int[] iArr2 = new int[16];
        iArr2[0] = 227;
        while (i2 < 15) {
            int i7 = i2 + 1;
            iArr2[i7] = (byte) iArr[i2];
            i2 = i7;
        }
        z.k.s(iArr2);
    }

    public final void d3(byte b2, String str) {
        if (str == null) {
            str = ProxyProperties.LOCAL_EXCL_LIST;
        }
        int[] iArr = new int[51];
        int i2 = 0;
        iArr[0] = 227;
        iArr[1] = 48;
        iArr[2] = b2;
        try {
            byte[] bytes = str.getBytes("utf-8");
            while (true) {
                if (i2 >= (bytes.length > 48 ? 48 : bytes.length)) {
                    break;
                }
                iArr[i2 + 3] = bytes[i2];
                i2++;
            }
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
        }
        z.k.s(iArr);
    }
}

package k0;

import android.net.dhcp.DhcpPacket;
import android.os.SystemProperties;

/* JADX INFO: loaded from: classes2.dex */
public class da extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4260c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f4261d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{7, 2}, new int[]{14, 34}, new int[]{15, 35}, new int[]{16, 32}, new int[]{17, 33}, new int[]{18, 29}, new int[]{20, 2}, new int[]{30, 2}, new int[]{240, 7}, new int[]{i.a.Theme_actionModeShareDrawable, 8}, new int[]{52, 21}, new int[]{51, 1}, new int[]{63, 0}, new int[]{84, 11}, new int[]{87, 1}, new int[]{90, 12}, new int[]{91, 25}, new int[]{86, 39}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4262e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f4263f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Runnable f4264g = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Runnable f4265h = new c();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.f();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.c0.B0();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            da.this.b3(u0.b.N3);
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        if (pt.a()) {
            y0.g.f18089d.a(this.f4264g, 1);
            y0.g.f18090e.a(this.f4264g, 1);
            w0.e.f17810a.a(this.f4263f, 1);
            w0.e.f17814e.a(this.f4263f, 1);
            u0.c.f17388t.a(this.f4263f, 1);
            u0.c.f17387s.a(this.f4263f, 1);
            u0.c.f17369a.a(this.f4263f, 1);
        }
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8832i = 0;
        otVar.f8830g = 1;
        otVar.f8838o = 1;
        u0.c.f17392x.a(this.f4265h, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        byte b2 = bArr[i2];
        if (b2 == 22) {
            int i4 = i2 + 2;
            int i5 = i2 + 3;
            st.z0(113, ((bArr[i4] & 255) + ((bArr[i5] << 8) & 65280)) / 100);
            st.z0(1031, ((bArr[i4] & 255) + ((bArr[i5] << 8) & 65280)) / 100);
            return;
        }
        if (b2 != 41) {
            if (b2 == 48) {
                st.M(new String(bArr, i2 + 2, i3 - 2));
                return;
            }
            if (b2 == 53) {
                st.i(bArr[i2 + 2], bArr[i2 + 3], true, 12600);
                return;
            }
            if (b2 == 101) {
                int i6 = i2 + 2;
                int i7 = i2 + 3;
                st.z0(114, (bArr[i6] & 255) + ((bArr[i7] << 8) & 65280));
                st.z0(1032, (bArr[i6] & 255) + ((bArr[i7] << 8) & 65280));
                return;
            }
            if (b2 == 103) {
                st.z0(17, bArr[i2 + 2] & 1);
                int i8 = i2 + 3;
                st.z0(29, bArr[i8] & 3);
                st.z0(30, (bArr[i8] >> 2) & 3);
                st.z0(31, (bArr[i8] >> 4) & 3);
                st.z0(32, (bArr[i8] >> 6) & 3);
                return;
            }
            switch (b2) {
                case 32:
                    if (pt.a()) {
                        byte b3 = bArr[i2 + 2];
                        byte b4 = bArr[i2 + 3];
                        this.f4260c = b3 & 255;
                        int i9 = 0;
                        while (true) {
                            iArr = this.f4261d;
                            if (i9 < iArr.length) {
                                int i10 = this.f4260c;
                                if (i10 != iArr[i9][0]) {
                                    i9++;
                                } else if (i10 != 0) {
                                    this.f4259b = i9;
                                }
                            }
                        }
                        if ((b4 & 255) == 0) {
                            if (i9 <= iArr.length) {
                                l0.b0.l0(iArr[this.f4259b][1], 1);
                            }
                        } else if (i9 < iArr.length) {
                            l0.b0.l0(iArr[i9][1], 0);
                        }
                    }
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
                        u0.d.D2(a3(bArr[i2 + 2] & 255));
                        u0.d.E2(a3(bArr[i2 + 3] & 255));
                        u0.d.F2(a3(bArr[i2 + 4] & 255));
                        u0.d.G2(a3(bArr[i2 + 5] & 255));
                    }
                    break;
                case 36:
                    byte b5 = bArr[i2 + 2];
                    byte b6 = bArr[i2 + 4];
                    byte b7 = bArr[i2 + 5];
                    byte b8 = bArr[i2 + 7];
                    if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                        st.z0(1, (b5 >> 7) & 1);
                        st.z0(2, (b5 >> 6) & 1);
                    } else {
                        st.z0(1, (b5 >> 6) & 1);
                        st.z0(2, (b5 >> 7) & 1);
                    }
                    st.z0(4, (b5 >> 5) & 1);
                    st.z0(3, (b5 >> 4) & 1);
                    st.z0(5, (b5 >> 3) & 1);
                    st.z0(0, (b5 >> 2) & 1);
                    st.z0(119, (b6 >> 7) & 1);
                    st.z0(120, (b6 >> 4) & 7);
                    st.z0(117, (b6 >> 3) & 1);
                    st.z0(116, (b6 >> 2) & 1);
                    st.z0(121, (b6 >> 1) & 1);
                    st.z0(115, (b6 >> 0) & 1);
                    st.z0(118, (b7 >> 7) & 1);
                    o1.x.B(pt.f9201f, 123, new int[]{(b7 >> 6) & 1});
                    st.z0(124, (b8 >> 0) & 1);
                    st.z0(122, (b8 >> 1) & 1);
                    break;
            }
            return;
        }
        byte b9 = bArr[i2 + 2];
        byte b10 = bArr[i2 + 3];
        byte b11 = bArr[i2 + 4];
        byte b12 = bArr[i2 + 5];
        int i11 = i2 + 6;
        byte b13 = bArr[i11];
        int i12 = i2 + 7;
        byte b14 = bArr[i12];
        byte b15 = bArr[i2 + 8];
        byte b16 = bArr[i2 + 9];
        int[] iArr2 = new int[1];
        iArr2[0] = (b9 & 128) == 0 ? 0 : 1;
        st.z0(10, iArr2);
        int[] iArr3 = new int[1];
        iArr3[0] = (b9 & 64) == 0 ? 0 : 1;
        st.z0(11, iArr3);
        int[] iArr4 = new int[1];
        iArr4[0] = (b9 & 32) == 0 ? 0 : 1;
        st.z0(12, iArr4);
        int[] iArr5 = new int[1];
        iArr5[0] = (b9 & 8) == 0 ? 0 : 1;
        st.z0(13, iArr5);
        int[] iArr6 = new int[1];
        iArr6[0] = (b9 & 4) == 0 ? 0 : 1;
        st.z0(14, iArr6);
        int[] iArr7 = new int[1];
        iArr7[0] = (b9 & 2) == 0 ? 0 : 1;
        st.z0(15, iArr7);
        int[] iArr8 = new int[1];
        iArr8[0] = (b9 & 1) == 0 ? 0 : 1;
        st.z0(16, iArr8);
        int[] iArr9 = new int[1];
        iArr9[0] = (b10 & 128) == 0 ? 0 : 1;
        st.z0(18, iArr9);
        int[] iArr10 = new int[1];
        iArr10[0] = (b10 & 64) == 0 ? 0 : 1;
        st.z0(19, iArr10);
        int[] iArr11 = new int[1];
        iArr11[0] = (b10 & 32) == 0 ? 0 : 1;
        st.z0(20, iArr11);
        int i13 = b10 & DhcpPacket.DHCP_DOMAIN_NAME;
        st.z0(21, i13 <= 7 ? i13 : 7);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            st.z0(27, b12 & 255);
            st.z0(28, b11 & 255);
        } else {
            st.z0(27, b11 & 255);
            st.z0(28, b12 & 255);
        }
        st.z0(53, (b13 >> 2) & 1);
        st.z0(37, (b13 >> 6) & 1);
        if (pt.a()) {
            l0.f0.e(bArr[i11], bArr[i12]);
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17392x.d(this.f4265h);
        y0.g.f18089d.d(this.f4264g);
        y0.g.f18090e.d(this.f4264g);
        w0.e.f17810a.d(this.f4263f);
        w0.e.f17814e.d(this.f4263f);
        u0.c.f17388t.d(this.f4263f);
        u0.c.f17387s.d(this.f4263f);
        u0.c.f17369a.d(this.f4263f);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 132) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }

    public final int a3(int i2) {
        if (i2 == 0) {
            return 15;
        }
        return (i2 * 10) / 30;
    }

    public final void b3(int i2) {
        if (i2 == 1 || i2 == 2) {
            z.k.s(227, 39, 2, 27, 0);
        } else if (i2 == 6) {
            z.k.s(227, 39, 2, 4, 0);
        } else {
            z.k.s(227, 39, 2, 2, 0);
        }
    }
}

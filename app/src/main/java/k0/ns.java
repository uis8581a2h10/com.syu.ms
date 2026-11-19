package k0;

import android.text.Spanned;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class ns extends nt {
    public static int A = 1;
    public static int B = 1;
    public static int C = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static int f8486r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static int f8487s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static int f8488t = 1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static int f8489u = 1;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static int f8490v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static int f8491w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static int f8492x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static int f8493y = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f8494z = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8495b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8496c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8497d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f8498e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f8499f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8500g = 6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8501h = 7;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f8502i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f8503j = 9;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8504k = 10;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f8505l = 11;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f8506m = 12;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public o1.g0 f8507n = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8508o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f8509p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Runnable f8510q = new b();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ns nsVar = ns.this;
            nsVar.f8508o = 10;
            l0.b0.b(nsVar.f8510q);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ns nsVar = ns.this;
            int i2 = nsVar.f8508o - 1;
            nsVar.f8508o = i2;
            if (i2 <= 0) {
                l0.b0.p0(nsVar.f8510q);
                ns.this.f8508o = 10;
                return;
            }
            if (i2 == 2) {
                z.k.s(227, 129, 1, u0.b.f17301a0);
            }
            if (ns.this.f8508o == 1) {
                z.k.s(227, 144, 2, 48, 0);
            }
            if (u0.b.f17301a0 == 1) {
                ns nsVar2 = ns.this;
                nsVar2.a3(nsVar2.f8507n.b(1, 1));
                ns nsVar3 = ns.this;
                nsVar3.b3(nsVar3.f8507n.b(2, 1));
                ns nsVar4 = ns.this;
                nsVar4.c3(nsVar4.f8507n.b(3, 1));
                ns nsVar5 = ns.this;
                nsVar5.d3(nsVar5.f8507n.b(4, 1));
                ns nsVar6 = ns.this;
                nsVar6.k3(nsVar6.f8507n.b(5, 0));
                ns nsVar7 = ns.this;
                nsVar7.l3(nsVar7.f8507n.b(6, 0));
                ns nsVar8 = ns.this;
                nsVar8.e3(nsVar8.f8507n.b(7, 1));
                ns nsVar9 = ns.this;
                nsVar9.f3(nsVar9.f8507n.b(8, 1));
                ns nsVar10 = ns.this;
                nsVar10.g3(nsVar10.f8507n.b(9, 1));
                ns nsVar11 = ns.this;
                nsVar11.h3(nsVar11.f8507n.b(10, 1));
                ns nsVar12 = ns.this;
                nsVar12.i3(nsVar12.f8507n.b(11, 1));
                ns nsVar13 = ns.this;
                nsVar13.j3(nsVar13.f8507n.b(12, 1));
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f8507n.a();
        u0.c.f17381m.a(this.f8509p, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8832i = 0;
        otVar.f8835l = 0;
        otVar.f8825b = 0;
        otVar.f8826c = 0;
        otVar.f8827d = 0;
        otVar.f8838o = 0;
        otVar.f8831h = 0;
        otVar.f8839p = 0;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        switch (bArr[i2]) {
            case 48:
                st.M(new String(bArr, i2 + 2, i3 - 2));
                break;
            case 50:
                st.z0(1, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
                st.z0(2, (bArr[i2 + 9] & 255) | ((bArr[i2 + 8] << 8) & 65280));
                break;
            case 51:
                st.z0(3, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
                st.z0(4, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                st.z0(5, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
                st.z0(6, (bArr[i2 + 9] & 255) | ((bArr[i2 + 8] << 8) & 65280));
                break;
            case 52:
                st.z0(7, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
                st.z0(8, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                st.z0(9, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
                st.z0(10, (bArr[i2 + 9] & 255) | ((bArr[i2 + 8] << 8) & 65280));
                break;
            case 53:
                st.z0(11, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
                st.z0(12, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                st.z0(13, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
                st.z0(14, (bArr[i2 + 9] & 255) | ((bArr[i2 + 8] << 8) & 65280));
                break;
            case 54:
                st.z0(52, (bArr[i2 + 3] & 255) | ((bArr[i2 + 2] << 8) & 65280));
                break;
            case 55:
                byte b2 = bArr[i2 + 2];
                if (b2 == 1) {
                    st.z0(15, (bArr[i2 + 3] >> 0) & 3);
                    break;
                } else if (b2 == 2) {
                    st.z0(16, ((bArr[i2 + 3] << 24) & (-16777216)) | ((bArr[i2 + 4] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 5] << 8) & 65280) | (bArr[i2 + 6] & 255));
                    st.z0(17, (bArr[i2 + 10] & 255) | ((bArr[i2 + 7] << 24) & (-16777216)) | ((bArr[i2 + 8] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 9] << 8) & 65280));
                    break;
                }
                break;
            case 56:
                st.z0(18, (bArr[i2 + 2] >> 0) & 15);
                st.z0(19, (bArr[i2 + 3] >> 0) & 255);
                st.z0(20, (bArr[i2 + 4] >> 0) & 15);
                break;
            case 57:
                st.z0(21, (bArr[i2 + 2] >> 0) & 255);
                st.z0(22, (bArr[i2 + 3] >> 0) & 255);
                st.z0(23, (bArr[i2 + 4] >> 0) & 255);
                st.z0(24, (bArr[i2 + 5] >> 0) & 255);
                st.z0(25, (bArr[i2 + 6] >> 0) & 255);
                st.z0(26, (bArr[i2 + 7] >> 0) & 255);
                break;
            case 58:
                st.z0(28, bArr[i2 + 4] & 255);
                st.z0(29, bArr[i2 + 5] & 255);
                st.z0(30, bArr[i2 + 7] & 255);
                st.z0(31, bArr[i2 + 8] & 255);
                st.z0(32, bArr[i2 + 10] & 255);
                st.z0(33, bArr[i2 + 11] & 255);
                st.z0(34, bArr[i2 + 13] & 255);
                st.z0(35, bArr[i2 + 14] & 255);
                st.z0(36, bArr[i2 + 16] & 255);
                st.z0(37, bArr[i2 + 17] & 255);
                st.z0(38, bArr[i2 + 19] & 255);
                st.z0(39, bArr[i2 + 20] & 255);
                st.z0(27, (bArr[i2 + 2] >> 0) & 255);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(this.f8509p);
        l0.b0.p0(this.f8510q);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 53) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0) {
            if (st.m0(iArr, 5)) {
                z.k.s(227, 199, 5, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4]);
            }
            return;
        }
        if (i2 == 1) {
            if (st.m0(iArr, 6)) {
                z.k.s(227, 200, 6, iArr[0], iArr[1], iArr[2], iArr[3], iArr[4], iArr[5]);
                st.z0(22, (iArr[1] >> 0) & 255);
                st.z0(23, (iArr[2] >> 0) & 255);
                st.z0(24, (iArr[3] >> 0) & 255);
                return;
            }
            return;
        }
        if (i2 == 2) {
            if (st.m0(iArr, 3)) {
                z.k.s(227, 201, 3, iArr[0], iArr[1], iArr[2]);
                return;
            }
            return;
        }
        if (i2 == 3) {
            if (st.m0(iArr, 2)) {
                z.k.s(227, 144, 2, iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 != 1040) {
            switch (i2) {
                case 99:
                    if (st.m0(iArr, 2)) {
                        switch (iArr[0]) {
                            case 1:
                                e3(iArr[1]);
                                break;
                            case 2:
                                f3(iArr[1]);
                                break;
                            case 3:
                                g3(iArr[1]);
                                break;
                            case 4:
                                h3(iArr[1]);
                                break;
                            case 5:
                                i3(iArr[1]);
                                break;
                            case 6:
                                j3(iArr[1]);
                                break;
                        }
                    }
                    break;
                case 100:
                    if (st.m0(iArr, 2)) {
                        int i3 = iArr[0];
                        if (i3 == 1) {
                            a3(iArr[1]);
                            break;
                        } else if (i3 == 2) {
                            b3(iArr[1]);
                            break;
                        } else if (i3 == 3) {
                            c3(iArr[1]);
                            break;
                        } else if (i3 == 4) {
                            d3(iArr[1]);
                            break;
                        }
                    }
                    break;
                case 101:
                    if (st.m0(iArr, 1)) {
                        k3(iArr[0]);
                    }
                    break;
                case 102:
                    if (st.m0(iArr, 1)) {
                        l3(iArr[0]);
                    }
                    break;
            }
        }
        a.f.p().t(LogType.CANBUS, "FinalCanbus.C_CMD_6606 --- " + o1.b0.e(iArr, 0, iArr.length));
        int i4 = iArr[0];
        if (i4 == 30) {
            int i5 = iArr[1];
            if (i5 == 1) {
                z.k.s(227, 199, 5, 1, iArr[2], (pt.f9203g[19] >> 0) & 3, 0, 0);
                return;
            }
            if (i5 == 2) {
                z.k.s(227, 199, 5, 2, iArr[2], (pt.f9203g[19] >> 2) & 3, 0, 0);
                return;
            } else if (i5 == 3) {
                z.k.s(227, 199, 5, 3, iArr[2], (pt.f9203g[19] >> 4) & 3, 0, 0);
                return;
            } else {
                if (i5 != 4) {
                    return;
                }
                z.k.s(227, 199, 5, 4, iArr[2], (pt.f9203g[19] >> 6) & 3, 0, 0);
                return;
            }
        }
        if (i4 != 31) {
            return;
        }
        switch (iArr[1]) {
            case 1:
                int[] iArr2 = pt.f9203g;
                if (iArr2[29] != 2) {
                    if (iArr[2] == 1) {
                        if (iArr2[28] == 0 || iArr2[27] == 0) {
                            z.k.s(227, 201, 3, 1, 1, iArr2[29]);
                        } else {
                            z.k.s(227, 201, 3, 1, 0, iArr2[29]);
                        }
                    }
                } else if (iArr[2] != 1) {
                    z.k.s(227, 201, 3, 1, 0, iArr2[29]);
                } else {
                    z.k.s(227, 201, 3, 1, 1, iArr2[29]);
                }
                break;
            case 2:
                int[] iArr3 = pt.f9203g;
                if (iArr3[31] != 2) {
                    if (iArr[2] == 1) {
                        if (iArr3[30] == 0 || iArr3[27] == 0) {
                            z.k.s(227, 201, 3, 2, 1, iArr3[31]);
                        } else {
                            z.k.s(227, 201, 3, 2, 0, iArr3[31]);
                        }
                    }
                } else if (iArr[2] != 1) {
                    z.k.s(227, 201, 3, 2, 0, iArr3[31]);
                } else {
                    z.k.s(227, 201, 3, 2, 1, iArr3[31]);
                }
                break;
            case 3:
                int[] iArr4 = pt.f9203g;
                if (iArr4[33] != 2) {
                    if (iArr[2] == 1) {
                        if (iArr4[32] == 0 || iArr4[27] == 0) {
                            z.k.s(227, 201, 3, 3, 1, iArr4[33]);
                        } else {
                            z.k.s(227, 201, 3, 3, 0, iArr4[33]);
                        }
                    }
                } else if (iArr[2] != 1) {
                    z.k.s(227, 201, 3, 3, 0, iArr4[33]);
                } else {
                    z.k.s(227, 201, 3, 3, 1, iArr4[33]);
                }
                break;
            case 4:
                int[] iArr5 = pt.f9203g;
                if (iArr5[35] != 2) {
                    if (iArr[2] == 1) {
                        if (iArr5[34] == 0 || iArr5[27] == 0) {
                            z.k.s(227, 201, 3, 4, 1, iArr5[35]);
                        } else {
                            z.k.s(227, 201, 3, 4, 0, iArr5[35]);
                        }
                    }
                } else if (iArr[2] != 1) {
                    z.k.s(227, 201, 3, 4, 0, iArr5[35]);
                } else {
                    z.k.s(227, 201, 3, 4, 1, iArr5[35]);
                }
                break;
            case 5:
                int[] iArr6 = pt.f9203g;
                if (iArr6[37] != 2) {
                    if (iArr[2] == 1) {
                        if (iArr6[36] == 0 || iArr6[27] == 0) {
                            z.k.s(227, 201, 3, 5, 1, iArr6[37]);
                        } else {
                            z.k.s(227, 201, 3, 5, 0, iArr6[37]);
                        }
                    }
                } else if (iArr[2] != 1) {
                    z.k.s(227, 201, 3, 5, 0, iArr6[37]);
                } else {
                    z.k.s(227, 201, 3, 5, 1, iArr6[37]);
                }
                break;
            case 6:
                int[] iArr7 = pt.f9203g;
                if (iArr7[39] != 2) {
                    if (iArr[2] == 1) {
                        if (iArr7[38] == 0 || iArr7[27] == 0) {
                            z.k.s(227, 201, 3, 6, 1, iArr7[39]);
                        } else {
                            z.k.s(227, 201, 3, 6, 0, iArr7[39]);
                        }
                    }
                } else if (iArr[2] != 1) {
                    z.k.s(227, 201, 3, 6, 0, iArr7[39]);
                } else {
                    z.k.s(227, 201, 3, 6, 1, iArr7[39]);
                }
                break;
            case 7:
                if (pt.f9203g[27] != 0) {
                    z.k.s(227, 201, 3, 0, 0, 0);
                } else {
                    z.k.s(227, 201, 3, 0, 1, 0);
                }
                break;
            case 8:
                z.k.s(227, 144, 2, 58, 255);
                break;
            case 9:
                z.k.s(227, 144, 2, 56, 255);
                break;
        }
    }

    public final void a3(int i2) {
        st.z0(40, i2);
        f8486r = i2;
        int iB = this.f8507n.b(1, 1);
        int i3 = f8486r;
        if (iB != i3) {
            this.f8507n.g(1, i3);
        }
    }

    public final void b3(int i2) {
        st.z0(41, i2);
        f8487s = i2;
        int iB = this.f8507n.b(2, 1);
        int i3 = f8487s;
        if (iB != i3) {
            this.f8507n.g(2, i3);
        }
    }

    public final void c3(int i2) {
        st.z0(42, i2);
        f8488t = i2;
        int iB = this.f8507n.b(3, 1);
        int i3 = f8488t;
        if (iB != i3) {
            this.f8507n.g(3, i3);
        }
    }

    public final void d3(int i2) {
        st.z0(43, i2);
        f8489u = i2;
        int iB = this.f8507n.b(4, 0);
        int i3 = f8489u;
        if (iB != i3) {
            this.f8507n.g(4, i3);
        }
    }

    public final void e3(int i2) {
        st.z0(46, i2);
        f8492x = i2;
        int iB = this.f8507n.b(7, 1);
        int i3 = f8492x;
        if (iB != i3) {
            this.f8507n.g(7, i3);
        }
    }

    public final void f3(int i2) {
        st.z0(47, i2);
        f8493y = i2;
        int iB = this.f8507n.b(8, 1);
        int i3 = f8493y;
        if (iB != i3) {
            this.f8507n.g(8, i3);
        }
    }

    public final void g3(int i2) {
        st.z0(48, i2);
        f8494z = i2;
        int iB = this.f8507n.b(9, 1);
        int i3 = f8494z;
        if (iB != i3) {
            this.f8507n.g(9, i3);
        }
    }

    public final void h3(int i2) {
        st.z0(49, i2);
        A = i2;
        int iB = this.f8507n.b(10, 1);
        int i3 = A;
        if (iB != i3) {
            this.f8507n.g(10, i3);
        }
    }

    public final void i3(int i2) {
        st.z0(50, i2);
        B = i2;
        int iB = this.f8507n.b(11, 1);
        int i3 = B;
        if (iB != i3) {
            this.f8507n.g(11, i3);
        }
    }

    public final void j3(int i2) {
        st.z0(51, i2);
        C = i2;
        int iB = this.f8507n.b(12, 1);
        int i3 = C;
        if (iB != i3) {
            this.f8507n.g(12, i3);
        }
    }

    public final void k3(int i2) {
        st.z0(44, i2);
        f8490v = i2;
        int iB = this.f8507n.b(5, 0);
        int i3 = f8490v;
        if (iB != i3) {
            this.f8507n.g(5, i3);
        }
    }

    public final void l3(int i2) {
        st.z0(45, i2);
        f8491w = i2;
        int iB = this.f8507n.b(6, 0);
        int i3 = f8491w;
        if (iB != i3) {
            this.f8507n.g(6, i3);
        }
    }
}

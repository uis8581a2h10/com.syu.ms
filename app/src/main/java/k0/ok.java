package k0;

import android.content.pm.PackageManager;
import android.os.SystemProperties;
import java.util.Locale;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class ok extends nt {
    public static int A = 0;
    public static int B = 1;
    public static int C = 1;
    public static int D;
    public static int E;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static int f8672z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8674c = 255;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f8675d = {new int[]{1, 12}, new int[]{2, 3}, new int[]{3, 4}, new int[]{4, 8}, new int[]{5, 7}, new int[]{6, 12}, new int[]{9, 2}, new int[]{16, 1}, new int[]{17, 13}, new int[]{18, 18}, new int[]{19, 24}, new int[]{20, 54}, new int[]{21, -1}, new int[]{22, -1}, new int[]{23, -1}, new int[]{24, 58}, new int[]{25, 26}, new int[]{32, 5}, new int[]{33, 34}, new int[]{34, 35}, new int[]{35, 32}, new int[]{36, 33}, new int[]{37, 29}, new int[]{38, 6}, new int[]{39, 5}, new int[]{40, 5}, new int[]{64, 62}, new int[]{129, -1}, new int[]{130, -1}, new int[]{145, -1}, new int[]{146, -1}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8676e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8677f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8678g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8679h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8680i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8681j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f8682k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f8683l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f8684m = new b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public o1.g0 f8685n = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f8686o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f8687p = 2;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f8688q = 3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f8689r = 4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f8690s = 5;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f8691t = 6;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f8692u = 15;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f8693v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Runnable f8694w = new c();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f8695x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Runnable f8696y = new d();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(ok.this.f8684m);
            ok okVar = ok.this;
            okVar.f8682k = 10;
            okVar.f8695x = 0;
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ok okVar = ok.this;
            int i2 = okVar.f8682k - 1;
            okVar.f8682k = i2;
            if (i2 <= 0) {
                l0.b0.p0(okVar.f8684m);
                ok.this.f8682k = 11;
                return;
            }
            z.k.s(227, 1, 129, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                ok okVar2 = ok.this;
                okVar2.c3(okVar2.f8685n.b(1, 1));
                ok okVar3 = ok.this;
                okVar3.e3(okVar3.f8685n.b(2, 0));
                ok okVar4 = ok.this;
                okVar4.f3(okVar4.f8685n.b(3, 1));
                ok okVar5 = ok.this;
                okVar5.d3(okVar5.f8685n.b(4, 0));
                ok okVar6 = ok.this;
                okVar6.b3(okVar6.f8685n.b(5, 0));
                ok okVar7 = ok.this;
                okVar7.p3(okVar7.f8685n.b(15, 0));
                ok okVar8 = ok.this;
                okVar8.o3(okVar8.f8685n.b(6, 0));
                switch (pt.f9191a) {
                    case 983486:
                        z.k.s(227, 2, 148, 0, 0);
                        break;
                    case 1049022:
                        z.k.s(227, 2, 148, 33, 0);
                        break;
                    case 1114558:
                        z.k.s(227, 2, 148, 34, 0);
                        break;
                    case 1442238:
                        z.k.s(227, 2, 148, 48, 0);
                        break;
                    case 1507774:
                        z.k.s(227, 2, 148, 49, 0);
                        break;
                    case 1573310:
                        z.k.s(227, 2, 148, 50, 0);
                        break;
                    case 1638846:
                        z.k.s(227, 2, 148, 51, 0);
                        break;
                    case 3211710:
                        z.k.s(227, 2, 148, 52, 0);
                        break;
                    case 3277246:
                        z.k.s(227, 2, 148, 53, 0);
                        break;
                    case 7012796:
                        z.k.s(227, 2, 148, 16, 0);
                        break;
                }
                if (o1.u.a0()) {
                    return;
                }
                z.k.s(227, 2, 146, 0, 0);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ok.this.f8693v == 1) {
                z.k.s(227, 1, 144, 22);
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ok okVar = ok.this;
            int i2 = okVar.f8695x + 1;
            okVar.f8695x = i2;
            if (i2 % 2 == 0) {
                if (u0.b.f17342o == 1 || o1.u.S("com.syu.fourcamera2") || SystemProperties.getInt("persist.lsec.fourcamera2.show", 0) != 0) {
                    z.k.s(227, 1, 144, 97);
                }
            }
        }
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
        int i2 = iArr[0];
        a.f.p().t(LogType.CANBUS, "Air codeCmd = " + iArr[0] + "      value = " + iArr[1]);
        if (i2 == 41) {
            if (iArr[1] != 0) {
                a3(5);
                return;
            }
            a3(6);
        }
        if (i2 == 42) {
            if (iArr[1] != 0) {
                a3(7);
                return;
            } else {
                a3(8);
                return;
            }
        }
        if (i2 == 55) {
            if (iArr[1] < 15) {
                z.k.s(227, 3, -79, 160, 0, 0);
                return;
            }
            if (iArr[1] >= 18 && iArr[1] <= 32) {
                z.k.s(227, 3, -79, 160, 0, ((iArr[1] - 14) * 2) - 1);
                return;
            } else {
                if (iArr[1] > 32) {
                    z.k.s(227, 3, -79, 160, 0, 255);
                    return;
                }
                return;
            }
        }
        if (i2 == 56) {
            if (iArr[1] < 15) {
                z.k.s(227, 3, -79, 161, 0, 0);
                return;
            }
            if (iArr[1] >= 18 && iArr[1] <= 32) {
                z.k.s(227, 3, -79, 161, 0, ((iArr[1] - 14) * 2) - 1);
                return;
            } else {
                if (iArr[1] > 32) {
                    z.k.s(227, 3, -79, 161, 0, 255);
                    return;
                }
                return;
            }
        }
        switch (i2) {
            case 33:
                if (iArr[1] == 0) {
                    if (pt.f9203g[10] == 1) {
                        a3(2);
                    }
                } else if (pt.f9203g[10] == 0) {
                    a3(14);
                }
                break;
            case 34:
                if (iArr[1] == 0) {
                    if (pt.f9203g[11] == 1) {
                        a3(4);
                    }
                } else if (pt.f9203g[11] == 0) {
                    a3(3);
                }
                break;
            case 35:
                if (iArr[1] == 0) {
                    if (pt.f9203g[13] == 1) {
                        a3(14);
                    }
                } else if (pt.f9203g[13] == 0) {
                    a3(14);
                }
                break;
            case 36:
                if (iArr[1] == 0) {
                    if (pt.f9203g[65] == 1) {
                        a3(16);
                    }
                } else if (pt.f9203g[65] == 0) {
                    a3(15);
                }
                break;
            case 37:
                if (iArr[1] == 0) {
                    if (pt.f9203g[16] == 1) {
                        a3(18);
                    }
                } else if (pt.f9203g[16] == 0) {
                    a3(17);
                }
                break;
            case 38:
                if (iArr[1] == 0) {
                    if (pt.f9203g[12] == 1) {
                        a3(19);
                    }
                } else if (pt.f9203g[12] == 0) {
                    a3(20);
                }
                break;
            case 39:
                if (iArr[1] == -1) {
                    a3(9);
                } else if (iArr[1] != -2) {
                    z.k.s(227, 3, -79, 162, 0, iArr[1]);
                } else {
                    a3(11);
                }
                break;
        }
    }

    @Override // k0.nt
    public void S2() {
        this.f8685n.a();
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8838o = 1;
        otVar.f8840q = 0;
        otVar.f8832i = 1;
        otVar.f8835l = 1;
        u0.c.f17381m.a(this.f8683l, 1);
        st.z(this.f8694w);
        l0.b0.a(this.f8696y);
        this.f8513a.f8836m = new int[]{33, 34, 35, 36, 37, 38, 39, 41, 42, 68, 67, 55, 56, 59, 70};
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        byte b2 = bArr[i2 + 1];
        if (b2 == 1) {
            int i6 = i2 + 2;
            st.z0(118, (bArr[i6] >> 6) & 1);
            st.z0(119, (bArr[i6] >> 7) & 1);
        }
        if (b2 == 18) {
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                int i7 = i2 + 6;
                st.z0(1, (bArr[i7] >> 6) & 1);
                st.z0(2, (bArr[i7] >> 7) & 1);
            } else {
                int i8 = i2 + 6;
                st.z0(1, (bArr[i8] >> 7) & 1);
                st.z0(2, (bArr[i8] >> 6) & 1);
            }
            int i9 = i2 + 6;
            st.z0(3, (bArr[i9] >> 5) & 1);
            st.z0(4, (bArr[i9] >> 4) & 1);
            st.z0(5, (bArr[i9] >> 3) & 1);
            st.z0(104, bArr[i2 + 5] & 255);
            int i10 = i2 + 7;
            st.z0(106, bArr[i10] & 255);
            int i11 = i2 + 8;
            st.z0(102, (bArr[i11] >> 6) & 3);
            int i12 = i2 + 10;
            st.z0(98, bArr[i12] & 255);
            st.z0(116, bArr[i2 + 4] & 255);
            st.z0(109, bArr[i10] & 255);
            st.z0(110, (bArr[i11] >> 6) & 3);
            st.z0(111, (bArr[i11] >> 4) & 3);
            if (this.f8677f != ((bArr[i11] >> 3) & 1)) {
                int i13 = (bArr[i11] >> 3) & 1;
                this.f8677f = i13;
                int i14 = u0.b.f17352r0;
                if (i14 == 0) {
                    int i15 = this.f8676e;
                    if (i15 == 1 || i13 == 1) {
                        if (!o1.u.S(a.b.Q)) {
                            st.z0(166, 1);
                            this.f8678g = true;
                            SystemProperties.set("persist.lesc.video.ignore", "true");
                            a.i.a0(200L);
                            o1.u.z();
                        }
                    } else if (i15 == 0 && i13 == 0) {
                        if (o1.u.S(a.b.Q) && this.f8678g) {
                            st.z0(166, 0);
                            a.i.a0(350L);
                            SystemProperties.set("persist.lesc.video.ignore", "false");
                        }
                        this.f8678g = false;
                    }
                } else if (i14 == 1 && st.l0()) {
                    byte b3 = bArr[i2 + 3];
                    int i16 = this.f8677f;
                    if (i16 == 1) {
                        if (b3 == 1) {
                            if (!o1.u.S("com.syu.fourcamera2")) {
                                this.f8678g = true;
                            }
                            st.a(1);
                        } else if (!o1.u.S("com.syu.fourcamera2")) {
                            c.f.e().c(590);
                            this.f8678g = true;
                        }
                    } else if (this.f8676e == 0 && i16 == 0) {
                        if (this.f8678g && o1.u.S("com.syu.fourcamera2")) {
                            c.f.e().c(614);
                        }
                        this.f8678g = false;
                    }
                }
            }
            int i17 = i2 + 9;
            u0.d.B3(((bArr[i17] >> 7) & 1) == 1 ? 1000 - ((bArr[i17] & 127) * 5) : ((bArr[i17] & 127) * 5) + 1000);
            if (u0.b.P == 0) {
                if (bArr[i12] != 0) {
                    st.b(1);
                    return;
                } else {
                    st.b(0);
                    return;
                }
            }
            return;
        }
        if (b2 == 22) {
            int i18 = i2 + 2;
            int i19 = i2 + 3;
            st.z0(105, ((bArr[i18] << 8) & 65280) | (bArr[i19] & 255));
            st.z0(1031, ((bArr[i18] << 8) & 65280) | (bArr[i19] & 255));
            o1.x.C(pt.f9201f, 1049, new int[]{1, (bArr[i19] & 255) | ((bArr[i18] << 8) & 65280)}, null, null);
            st.z0(107, (bArr[i2 + 5] & 255) | ((bArr[i2 + 4] << 8) & 65280));
            return;
        }
        if (b2 == 34) {
            this.f8674c = bArr[i2 + 2] & 255;
            int i20 = bArr[i2 + 3] & 255;
            int i21 = 0;
            while (true) {
                iArr = this.f8675d;
                if (i21 >= iArr.length) {
                    break;
                }
                int i22 = this.f8674c;
                if (i22 == iArr[i21][0]) {
                    if (i22 == 0) {
                        break;
                    }
                    this.f8673b = i21;
                    break;
                }
                i21++;
            }
            int i23 = this.f8674c;
            if (i23 == 4) {
                if (f8672z == 1 && (i20 & 255) == 1) {
                    l0.b0.l0(8, 0);
                    l0.b0.l0(8, 1);
                    return;
                }
                return;
            }
            if (i23 == 5) {
                if (f8672z == 1 && (i20 & 255) == 1) {
                    l0.b0.l0(7, 0);
                    l0.b0.l0(7, 1);
                    return;
                }
                return;
            }
            if (i23 == 129) {
                for (int i24 = 0; i24 < (i20 & 255); i24++) {
                    l0.b0.l0(31, 0);
                }
                l0.b0.l0(31, 1);
                return;
            }
            if (i23 == 130) {
                for (int i25 = 0; i25 < (i20 & 255); i25++) {
                    l0.b0.l0(30, 0);
                }
                l0.b0.l0(30, 1);
                return;
            }
            if (i23 == 145) {
                if (f8672z == 1) {
                    for (int i26 = 0; i26 < (i20 & 255); i26++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                    return;
                }
                return;
            }
            if (i23 == 146) {
                if (f8672z == 1) {
                    for (int i27 = 0; i27 < (i20 & 255); i27++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                    return;
                }
                return;
            }
            switch (i23) {
                case 48:
                    if ((i20 & 255) == 1) {
                        if (u0.b.f17352r0 != 0) {
                            if (o1.u.S("com.syu.fourcamera2")) {
                                c.f.e().c(614);
                            } else {
                                c.f.e().c(590);
                            }
                            break;
                        } else {
                            int i28 = this.f8677f;
                            if (i28 == 0) {
                                if (!o1.u.S(a.b.Q)) {
                                    o1.u.z();
                                    this.f8679h = true;
                                }
                                break;
                            } else if (i28 == 1 && this.f8679h && o1.u.S(a.b.Q)) {
                                l0.b0.l0(6, 0);
                                l0.b0.l0(6, 1);
                                this.f8679h = false;
                                break;
                            }
                        }
                    }
                    break;
                case 49:
                    if ((i20 & 255) == 1) {
                        if (u0.b.f17352r0 != 0) {
                            c.f.e().c(591);
                        } else if (!o1.u.S(a.b.Q)) {
                            o1.u.z();
                        }
                    }
                    break;
                case 50:
                    if ((i20 & 255) == 1) {
                        if (u0.b.f17352r0 != 0) {
                            c.f.e().c(592);
                        } else if (!o1.u.S(a.b.Q)) {
                            o1.u.z();
                        }
                    }
                    break;
                case 51:
                    if ((i20 & 255) == 1) {
                        if (u0.b.f17352r0 != 0) {
                            c.f.e().c(595);
                        } else if (!o1.u.S(a.b.Q)) {
                            o1.u.z();
                        }
                    }
                    break;
                case 52:
                    if ((i20 & 255) == 1) {
                        if (u0.b.f17352r0 != 0) {
                            c.f.e().c(596);
                        } else if (!o1.u.S(a.b.Q)) {
                            o1.u.z();
                        }
                    }
                    break;
                default:
                    int i29 = i20 & 255;
                    if (i29 == 1) {
                        if (i21 < iArr.length) {
                            l0.b0.l0(iArr[i21][1], 0);
                        }
                    } else if (i29 == 0) {
                        int i30 = this.f8673b;
                        if (i30 < iArr.length) {
                            i4 = 255;
                            if (i30 != 255) {
                                l0.b0.l0(iArr[i30][1], 1);
                            }
                        } else {
                            i4 = 255;
                        }
                        this.f8673b = i4;
                    }
                    break;
            }
        }
        if (b2 == 48) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 71) {
            st.z0(112, bArr[i2 + 2] & 255);
            return;
        }
        if (b2 == 82) {
            int i31 = i2 + 2;
            st.z0(120, (bArr[i31] >> 4) & 15);
            st.z0(121, (bArr[i31] >> 0) & 15);
            st.z0(122, (bArr[i2 + 3] >> 0) & 255);
            st.z0(123, (bArr[i2 + 4] >> 0) & 255);
            int i32 = i2 + 5;
            st.z0(124, (bArr[i32] >> 6) & 3);
            st.z0(125, (bArr[i32] >> 4) & 3);
            st.z0(126, (bArr[i32] >> 2) & 3);
            st.z0(127, (bArr[i32] >> 0) & 3);
            int i33 = i2 + 6;
            st.z0(128, (bArr[i33] >> 6) & 3);
            st.z0(129, (bArr[i33] >> 4) & 3);
            st.z0(130, (bArr[i33] >> 2) & 3);
            int i34 = i2 + 7;
            st.z0(131, (bArr[i34] >> 7) & 1);
            st.z0(132, (bArr[i34] >> 4) & 1);
            st.z0(133, (bArr[i34] >> 0) & 15);
            int i35 = i2 + 8;
            st.z0(134, (bArr[i35] >> 6) & 3);
            st.z0(135, (bArr[i35] >> 4) & 3);
            st.z0(136, (bArr[i35] >> 2) & 3);
            int i36 = (bArr[i31] >> 0) & 15;
            if (i36 != 0) {
                if (i36 == 1) {
                    st.z0(137, bArr[i2 + 10] & 255);
                    return;
                }
                if (i36 != 3) {
                    if (i36 != 15) {
                        return;
                    }
                    int i37 = i2 + 10;
                    st.z0(146, (bArr[i37] >> 7) & 1);
                    st.z0(147, (bArr[i37] >> 6) & 1);
                    st.y0(148, new String(bArr, i2 + 11, bArr[i37] & 31));
                    return;
                }
                st.z0(139, bArr[i2 + 10] & 255);
                st.z0(140, bArr[i2 + 11] & 255);
                st.z0(141, bArr[i2 + 12] & 255);
                st.z0(142, bArr[i2 + 13] & 255);
                st.z0(143, bArr[i2 + 14] & 255);
                st.z0(144, bArr[i2 + 15] & 255);
                st.z0(145, bArr[i2 + 16] & 255);
                return;
            }
            int i38 = (bArr[i31] >> 4) & 15;
            if (i38 == 1) {
                st.z0(149, bArr[i2 + 10] & 255);
                st.z0(150, ((bArr[i2 + 11] << 8) & 65280) | (bArr[i2 + 12] & 255));
                st.z0(151, (bArr[i2 + 13] >> 7) & 1);
                return;
            }
            if (i38 == 2) {
                st.z0(152, bArr[i2 + 10] & 255);
                st.z0(153, bArr[i2 + 12] & 255);
                st.z0(154, bArr[i2 + 14] & 255);
                st.z0(155, bArr[i2 + 15] & 255);
                return;
            }
            if (i38 == 4) {
                st.z0(156, bArr[i2 + 12] & 255);
                st.z0(157, bArr[i2 + 14] & 255);
                st.z0(158, bArr[i2 + 15] & 255);
                return;
            } else {
                if (i38 != 5) {
                    return;
                }
                st.z0(159, bArr[i2 + 11] & 255);
                st.z0(160, bArr[i2 + 13] & 255);
                st.z0(161, bArr[i2 + 14] & 255);
                st.z0(162, bArr[i2 + 15] & 255);
                return;
            }
        }
        if (b2 == 97) {
            byte b4 = bArr[i2 + 2];
            if (u0.b.f17352r0 == 0) {
                if (this.f8676e != b4) {
                    this.f8676e = b4;
                    if (b4 == 1 || (i5 = this.f8677f) == 1) {
                        st.z0(166, 1);
                        if (!o1.u.S(a.b.Q)) {
                            this.f8678g = true;
                            SystemProperties.set("persist.lesc.video.ignore", "true");
                            a.i.a0(200L);
                            o1.u.z();
                        }
                    } else if (b4 == 0 && i5 == 0) {
                        st.z0(166, 0);
                        if (o1.u.S(a.b.Q) && this.f8678g) {
                            a.i.a0(350L);
                            SystemProperties.set("persist.lesc.video.ignore", "false");
                        }
                        this.f8678g = false;
                    }
                }
            } else if (st.l0() && this.f8676e != b4) {
                this.f8676e = b4;
                if (b4 == 1) {
                    st.a(1);
                } else if (b4 == 0 && this.f8677f == 1) {
                    c.f.e().c(597);
                } else if (b4 == 0 && this.f8677f == 0) {
                    st.a(0);
                }
            }
            if (u0.b.f17352r0 == 1) {
                int i39 = bArr[i2 + 4] & 255;
                int i40 = bArr[i2 + 5] & 255;
                int i41 = bArr[i2 + 6] & 255;
                int i42 = bArr[i2 + 7] & 255;
                if (i39 >= 10 && i40 >= 10 && i41 >= 10 && i42 >= 10) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i39 || l0.c0.f13058h != i40 || l0.c0.f13059i != i41 || l0.c0.f13060j != i42) && u0.b.f17342o == 0 && this.f8676e == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i39;
                l0.c0.f13058h = i40;
                l0.c0.f13059i = i41;
                l0.c0.f13060j = i42;
            }
            u0.d.D2(bArr[i2 + 4] & 255);
            u0.d.E2(bArr[i2 + 5] & 255);
            u0.d.F2(bArr[i2 + 6] & 255);
            u0.d.G2(bArr[i2 + 7] & 255);
            u0.d.R2(bArr[i2 + 8] & 255);
            u0.d.S2(bArr[i2 + 9] & 255);
            u0.d.T2(bArr[i2 + 10] & 255);
            u0.d.U2(bArr[i2 + 11] & 255);
            st.l(bArr[i2 + 13], bArr[i2 + 12], true, 780);
            int i43 = i2 + 3;
            l0.c0.N1(bArr[i43] == 1 ? 1 : 0, bArr[i43] == 2 ? 1 : 0, bArr[i43] == 3 ? 1 : 0);
            return;
        }
        if (b2 == 98) {
            if (this.f8682k == 11) {
                byte b5 = bArr[i2 + 2];
                this.f8681j = b5;
                if (b5 == 1) {
                    if (o1.u.S(a.b.Q)) {
                        return;
                    }
                    o1.u.f(a.b.R);
                    return;
                } else {
                    if (o1.u.S(a.b.Q)) {
                        l0.b0.l0(6, 0);
                        l0.b0.l0(6, 1);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        switch (b2) {
            case 36:
                int i44 = i2 + 2;
                st.z0(37, (bArr[i44] >> 3) & 1);
                st.z0(10, (bArr[i44] >> 2) & 1);
                st.z0(14, (bArr[i44] >> 0) & 3);
                int i45 = i2 + 3;
                int i46 = bArr[i45] & 255;
                int i47 = i2 + 4;
                int i48 = bArr[i47] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i46 = bArr[i47] & 255;
                    i48 = bArr[i45] & 255;
                }
                int i49 = i46 & 255;
                if (i49 == 0) {
                    st.z0(27, -2);
                } else if (i49 == 255) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, i49);
                }
                int i50 = i48 & 255;
                if (i50 == 0) {
                    st.z0(28, -2);
                } else if (i50 == 255) {
                    st.z0(28, -3);
                } else {
                    st.z0(28, i50);
                }
                int i51 = i2 + 5;
                st.z0(49, (bArr[i51] >> 7) & 1);
                st.z0(18, (bArr[i51] >> 6) & 1);
                st.z0(19, (bArr[i51] >> 5) & 1);
                st.z0(20, (bArr[i51] >> 4) & 1);
                int i52 = i2 + 6;
                st.z0(77, (bArr[i52] >> 4) & 15);
                st.z0(21, (bArr[i52] >> 0) & 15);
                int i53 = i2 + 7;
                st.z0(12, (bArr[i53] >> 7) & 1);
                st.z0(11, (bArr[i53] >> 5) & 1);
                int i54 = i2 + 8;
                st.z0(29, (bArr[i54] >> 4) & 3);
                st.z0(30, (bArr[i54] >> 0) & 3);
                int i55 = i2 + 9;
                st.z0(31, (bArr[i55] >> 4) & 3);
                st.z0(32, (bArr[i55] >> 0) & 3);
                int i56 = i2 + 10;
                st.z0(50, (bArr[i56] >> 7) & 1);
                st.z0(22, (bArr[i56] >> 6) & 1);
                st.z0(23, (bArr[i56] >> 5) & 1);
                st.z0(24, (bArr[i56] >> 4) & 1);
                int i57 = i2 + 11;
                st.z0(87, (bArr[i57] >> 4) & 15);
                st.z0(25, (bArr[i57] >> 0) & 15);
                break;
            case 37:
                int i58 = i2 + 2;
                st.z0(10, (bArr[i58] >> 7) & 1);
                st.z0(11, (bArr[i58] >> 6) & 1);
                st.z0(12, (bArr[i58] >> 4) & 3);
                st.z0(13, (bArr[i58] >> 2) & 3);
                st.z0(65, (bArr[i58] >> 1) & 1);
                st.z0(16, (bArr[i58] >> 0) & 1);
                int i59 = i2 + 3;
                st.z0(15, (bArr[i59] >> 7) & 1);
                st.z0(14, (bArr[i59] >> 6) & 1);
                st.z0(72, (bArr[i59] >> 5) & 1);
                int i60 = i2 + 4;
                st.z0(18, (bArr[i60] >> 7) & 1);
                st.z0(19, (bArr[i60] >> 6) & 1);
                st.z0(20, (bArr[i60] >> 5) & 1);
                st.z0(21, (bArr[i60] >> 0) & 15);
                int i61 = i2 + 5;
                int i62 = bArr[i61] & 255;
                int i63 = i2 + 6;
                int i64 = bArr[i63] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    i62 = bArr[i63] & 255;
                    i64 = bArr[i61] & 255;
                }
                int i65 = i62 & 255;
                if (i65 == 0) {
                    st.z0(27, -2);
                } else if (i65 == 128) {
                    st.z0(27, -3);
                } else {
                    st.z0(27, i65);
                }
                int i66 = i64 & 255;
                if (i66 == 0) {
                    st.z0(28, -2);
                } else if (i66 == 128) {
                    st.z0(28, -3);
                } else {
                    st.z0(28, i66);
                }
                int i67 = i2 + 8;
                st.z0(49, (bArr[i67] >> 7) & 1);
                st.z0(33, (bArr[i67] >> 6) & 1);
                if ((bArr[i2 + 9] & 255) == 120) {
                    int i68 = i2 + 10;
                    st.z0(22, (bArr[i68] >> 7) & 1);
                    st.z0(23, (bArr[i68] >> 6) & 1);
                    st.z0(24, (bArr[i68] >> 5) & 1);
                    st.z0(25, (bArr[i68] >> 0) & 15);
                }
                break;
            case 38:
                int i69 = i2 + 2;
                st.z0(29, (bArr[i69] >> 4) & 7);
                st.z0(30, (bArr[i69] >> 0) & 7);
                int i70 = i2 + 3;
                st.z0(31, (bArr[i70] >> 4) & 7);
                st.z0(32, (bArr[i70] >> 0) & 7);
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f8685n.j();
        u0.c.f17381m.d(this.f8683l);
        st.q0(this.f8694w);
        l0.b0.o0(this.f8696y);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 168) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        switch (i2) {
            case 0:
                d3(iArr[0]);
                break;
            case 1:
                z.k.s(227, 2, -110, iArr[0], 0);
                break;
            case 2:
                z.k.s(227, 2, PackageManager.INSTALL_PARSE_FAILED_MANIFEST_EMPTY, iArr[0], 0);
                break;
            case 3:
                z.k.s(227, 1, -119, iArr[0]);
                break;
            case 4:
                switch (iArr[0]) {
                    case 1:
                        c3(iArr[1]);
                        break;
                    case 2:
                        e3(iArr[1]);
                        break;
                    case 3:
                        f3(iArr[1]);
                        break;
                    case 4:
                        b3(iArr[1]);
                        break;
                    case 5:
                        p3(iArr[1]);
                        break;
                    case 6:
                        o3(iArr[1]);
                        break;
                }
                break;
            case 5:
                z.k.s(227, 10, -80, iArr[0], iArr[1], iArr[2], iArr[3], 0, iArr[4], iArr[5], iArr[6], iArr[7], iArr[8]);
                break;
            case 6:
                this.f8693v = iArr[0];
                break;
            case 7:
                z.k.s(227, 3, -63, iArr[0], iArr[1], iArr[2]);
                break;
            case 8:
                z.k.s(227, 2, -62, iArr[0], iArr[1]);
                break;
            case 9:
                z.k.s(227, 2, -78, iArr[0], iArr[1]);
                break;
            case 10:
                st.z0(163, 0);
                st.z0(165, iArr[0]);
                break;
            case 11:
                z.k.s(227, 3, -79, iArr[0], iArr[1], iArr[2]);
                break;
        }
    }

    public final void a3(int i2) {
        z.k.s(227, 3, -79, i2, 1, 0);
        a.i.a0(200L);
        z.k.s(227, 3, -79, i2, 0, 0);
    }

    public final void b3(int i2) {
        D = i2;
        st.z0(117, i2);
        int iB = this.f8685n.b(5, 0);
        int i3 = D;
        if (iB != i3) {
            this.f8685n.g(5, i3);
        }
    }

    public final void c3(int i2) {
    }

    public final void d3(int i2) {
        C = i2;
        st.z0(112, i2);
        z.k.s(227, 1, -121, i2);
        int iB = this.f8685n.b(4, 0);
        int i3 = C;
        if (iB != i3) {
            this.f8685n.g(4, i3);
        }
    }

    public final void e3(int i2) {
        A = i2;
        st.z0(114, i2);
        int iB = this.f8685n.b(2, 0);
        int i3 = A;
        if (iB != i3) {
            this.f8685n.g(2, i3);
            SystemProperties.set("persist.sys.splitscreenon", String.format(Locale.US, "%d", Integer.valueOf(A)));
        }
    }

    public final void f3(int i2) {
        B = i2;
        st.z0(115, i2);
        st.z0(1038, B);
        int iB = this.f8685n.b(3, 1);
        int i3 = B;
        if (iB != i3) {
            this.f8685n.g(3, i3);
        }
    }

    public final void o3(int i2) {
        st.z0(167, i2);
        E = i2;
        int iB = this.f8685n.b(6, 0);
        int i3 = E;
        if (iB != i3) {
            this.f8685n.g(6, i3);
        }
    }

    public final void p3(int i2) {
        st.z0(164, i2);
        f8672z = i2;
        int iB = this.f8685n.b(15, 0);
        int i3 = f8672z;
        if (iB != i3) {
            this.f8685n.g(15, i3);
        }
    }
}

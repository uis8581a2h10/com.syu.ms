package k0;

import android.content.Intent;
import android.drm.DrmManagerClient;
import android.net.ProxyProperties;
import android.os.SystemProperties;
import android.text.Spanned;
import android.text.format.Time;
import app.App;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public class gi extends nt {
    public static int C = 0;
    public static int D = 1;
    public static int E = 1000;
    public static int F = 0;
    public static int G = 1000;
    public static int H = 0;
    public static int I = 1000;
    public static int J;
    public static int K;
    public static int L;
    public static int M;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5696b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5699e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5697c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f5698d = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 3}, new int[]{4, 4}, new int[]{5, 12}, new int[]{6, 2}, new int[]{9, 18}, new int[]{10, 26}, new int[]{16, 13}, new int[]{17, 21}, new int[]{18, 5}, new int[]{19, 1}, new int[]{20, 6}, new int[]{21, 18}, new int[]{22, 0}, new int[]{23, 31}, new int[]{24, 30}};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5700f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f5701g = {new int[]{1, 1}, new int[]{2, -1}, new int[]{3, -1}, new int[]{4, 0}, new int[]{5, 5}, new int[]{6, 6}, new int[]{7, 2}, new int[]{8, 54}, new int[]{9, 34}, new int[]{10, 35}, new int[]{11, 32}, new int[]{12, 33}, new int[]{13, -1}, new int[]{14, -1}, new int[]{15, 29}};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f5702h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5703i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5704j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5705k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f5706l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Runnable f5707m = new b();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5708n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f5709o = new c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f5710p = new d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public o1.g0 f5711q = new o1.g0(getClass().getSimpleName(), 32);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f5712r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f5713s = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f5714t = 3;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f5715u = 4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f5716v = 5;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f5717w = 6;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f5718x = 7;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f5719y = 8;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f5720z = 9;
    public final int A = 10;
    public final int B = 11;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (u0.b.f17342o == 1) {
                st.z0(1009, 2);
            } else {
                st.z0(1009, 0);
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = u0.b.D;
            if (i2 == 11 || i2 == 13) {
                return;
            }
            z.k.s(227, 161, 2, 4, 3);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(gi.this.f5710p);
            gi.this.f5708n = 5;
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            gi giVar = gi.this;
            int i2 = giVar.f5708n - 1;
            giVar.f5708n = i2;
            if (i2 <= 0) {
                l0.b0.p0(giVar.f5710p);
                gi.this.f5708n = 5;
                return;
            }
            z.k.s(227, 129, 1, u0.b.f17301a0);
            if (u0.b.f17301a0 == 1) {
                int i3 = u0.b.D;
                if (i3 != 11 && i3 != 13) {
                    z.k.s(227, 161, 2, 4, 3);
                }
                gi giVar2 = gi.this;
                giVar2.e3(giVar2.f5711q.b(1, 0));
                gi giVar3 = gi.this;
                giVar3.c3(giVar3.f5711q.b(2, 1));
                gi giVar4 = gi.this;
                giVar4.d3(giVar4.f5711q.b(3, 1000));
                gi giVar5 = gi.this;
                giVar5.g3(giVar5.f5711q.b(4, 0));
                gi giVar6 = gi.this;
                giVar6.f3(giVar6.f5711q.b(5, 1000));
                gi giVar7 = gi.this;
                giVar7.b3(giVar7.f5711q.b(6, 0));
                gi giVar8 = gi.this;
                giVar8.a3(giVar8.f5711q.b(7, 1000));
                if (gi.C != 1) {
                    st.z0(171, 0);
                    return;
                }
                Time time = new Time(Time.getCurrentTimezone());
                time.setToNow();
                if (gi.this.h3(gi.K, (((byte) time.monthDay) & 255) | ((((byte) (time.year + DrmManagerClient.ERROR_UNKNOWN)) << 16) & Spanned.SPAN_PRIORITY) | ((((byte) (time.month + 1)) << 8) & 65280), gi.D)) {
                    st.z0(171, 1);
                } else {
                    st.z0(171, 0);
                }
            }
        }
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        this.f5711q.a();
        o1.y yVar = u0.c.f17381m;
        yVar.a(this.f5709o, 1);
        u0.c.f17369a.a(this.f5707m, 1);
        yVar.a(this.f5707m, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 1;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        otVar.f8833j = 0;
        otVar.f8838o = 0;
        otVar.f8832i = 0;
        if (pt.f9191a != 15139255) {
            return;
        }
        u0.c.f17374f.a(this.f5706l, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int[][] iArr2;
        String str;
        byte b2 = bArr[i2];
        if (b2 == 38) {
            st.z0(142, bArr[i2 + 2] & 255);
            st.z0(143, bArr[i2 + 3] & 255);
            st.z0(144, bArr[i2 + 4] & 255);
            st.z0(145, bArr[i2 + 5] & 255);
        }
        if (b2 == 116) {
            int i4 = i2 + 2;
            st.z0(100, (bArr[i4] >> 7) & 1);
            st.z0(101, (bArr[i4] >> 5) & 3);
            st.z0(102, (bArr[i4] >> 3) & 3);
            st.z0(103, (bArr[i4] >> 1) & 3);
            int i5 = i2 + 3;
            st.z0(104, (bArr[i5] >> 7) & 1);
            st.z0(105, (bArr[i5] >> 5) & 3);
            int i6 = i2 + 4;
            st.z0(106, (bArr[i6] >> 7) & 1);
            st.z0(107, (bArr[i6] >> 5) & 3);
            st.z0(108, (bArr[i6] >> 3) & 3);
            int i7 = i2 + 5;
            st.z0(109, (bArr[i7] >> 7) & 1);
            st.z0(110, (bArr[i7] >> 5) & 3);
            int i8 = i2 + 6;
            st.z0(111, (bArr[i8] >> 5) & 7);
            st.z0(112, (bArr[i8] >> 3) & 3);
            st.z0(113, (bArr[i8] >> 2) & 1);
            st.z0(114, (bArr[i8] >> 0) & 3);
            int i9 = i2 + 7;
            st.z0(115, (bArr[i9] >> 7) & 1);
            st.z0(116, (bArr[i9] >> 5) & 3);
            st.z0(117, (bArr[i9] >> 3) & 3);
            int i10 = i2 + 8;
            st.z0(118, (bArr[i10] >> 7) & 1);
            st.z0(119, (bArr[i10] >> 6) & 1);
            st.z0(120, (bArr[i10] >> 5) & 1);
            int i11 = i2 + 9;
            st.z0(121, (bArr[i11] >> 7) & 1);
            st.z0(122, (bArr[i11] >> 6) & 1);
            st.z0(123, (bArr[i11] >> 3) & 7);
            st.z0(124, (bArr[i11] >> 2) & 1);
            st.z0(125, (bArr[i11] >> 0) & 3);
            int i12 = i2 + 10;
            st.z0(126, (bArr[i12] >> 7) & 1);
            st.z0(127, (bArr[i12] >> 5) & 3);
            st.z0(128, (bArr[i12] >> 3) & 3);
            st.z0(129, (bArr[i12] >> 1) & 3);
            int i13 = i2 + 11;
            st.z0(130, (bArr[i13] >> 7) & 1);
            st.z0(131, (bArr[i13] >> 6) & 1);
            st.z0(132, (bArr[i13] >> 5) & 1);
            int i14 = i2 + 12;
            st.z0(133, (bArr[i14] >> 6) & 3);
            st.z0(134, (bArr[i14] >> 4) & 3);
            st.z0(135, (bArr[i2 + 13] >> 5) & 7);
            st.z0(136, (bArr[i2 + 14] >> 6) & 3);
            st.z0(137, (bArr[i2 + 15] >> 6) & 3);
            return;
        }
        if (b2 == 125) {
            int i15 = bArr[i2 + 2] & 255;
            if (i15 == 1) {
                if (SystemProperties.getInt("persist.fyt.leftrightlighttype", 0) == 0) {
                    int i16 = i2 + 3;
                    l0.c0.b((bArr[i16] >> 3) & 1, (bArr[i16] >> 4) & 1, 0);
                    return;
                } else {
                    int i17 = i2 + 3;
                    l0.c0.a((bArr[i17] >> 3) & 1, (bArr[i17] >> 4) & 1, 0);
                    return;
                }
            }
            if (i15 == 8) {
                st.i(bArr[i2 + 3] & 255, bArr[i2 + 4] & 255, true, 540);
                this.f5705k = true;
                return;
            }
            if (i15 == 3) {
                int i18 = ((bArr[i2 + 3] & 255) | ((bArr[i2 + 4] << 8) & 65280)) / 100;
                st.z0(1031, i18);
                o1.x.C(pt.f9201f, 1049, new int[]{1, i18}, null, null);
                return;
            }
            if (i15 != 4) {
                return;
            }
            st.z0(162, (bArr[i2 + 3] & 255) | ((bArr[i2 + 5] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 4] << 8) & 65280));
            if (C == 1) {
                int i19 = pt.f9203g[162];
                int i20 = J;
                if (i19 <= E + i20 || i20 == 0) {
                    st.z0(170, 0);
                } else {
                    st.z0(170, 1);
                }
            } else {
                st.z0(170, 0);
            }
            if (F == 1) {
                int i21 = pt.f9203g[162];
                int i22 = L;
                if (i21 <= G + i22 || i22 == 0) {
                    st.z0(172, 0);
                } else {
                    st.z0(172, 1);
                }
            } else {
                st.z0(172, 0);
            }
            if (H != 1) {
                st.z0(173, 0);
                return;
            }
            int i23 = pt.f9203g[162];
            int i24 = M;
            if (i23 <= I + i24 || i24 == 0) {
                st.z0(173, 0);
                return;
            } else {
                st.z0(173, 1);
                return;
            }
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 40) {
            int i25 = bArr[i2 + 2] & 255;
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(2, (i25 >> 6) & 1);
                st.z0(1, (i25 >> 7) & 1);
            } else {
                st.z0(2, (i25 >> 7) & 1);
                st.z0(1, (i25 >> 6) & 1);
            }
            st.z0(4, (i25 >> 5) & 1);
            st.z0(3, (i25 >> 4) & 1);
            st.z0(5, (i25 >> 3) & 1);
            st.z0(0, (i25 >> 2) & 1);
            return;
        }
        if (b2 == 41) {
            if (this.f5705k) {
                return;
            }
            st.i(bArr[i2 + 3] & 255, bArr[i2 + 2] & 255, true, 540);
            return;
        }
        if (b2 == 64) {
            st.z0(8, bArr[i2 + 2] & 255);
            st.z0(9, bArr[i2 + 3] & 255);
            st.z0(10, bArr[i2 + 4] & 255);
            int i26 = i2 + 5;
            st.z0(11, (bArr[i26] >> 7) & 1);
            st.z0(12, (bArr[i26] >> 0) & 127);
            int i27 = i2 + 6;
            st.z0(13, (bArr[i27] >> 7) & 1);
            st.z0(14, (bArr[i27] >> 3) & 15);
            return;
        }
        if (b2 == 65) {
            int i28 = i2 + 2;
            st.z0(15, (bArr[i28] >> 5) & 7);
            st.z0(16, (bArr[i28] >> 3) & 3);
            st.z0(17, (bArr[i28] >> 2) & 1);
            st.z0(18, (bArr[i28] >> 0) & 3);
            st.z0(19, (bArr[i2 + 3] >> 7) & 1);
            int i29 = i2 + 4;
            st.z0(20, (bArr[i29] >> 7) & 1);
            st.z0(21, (bArr[i29] >> 5) & 3);
            int i30 = i2 + 5;
            st.z0(22, (bArr[i30] >> 6) & 3);
            st.z0(23, (bArr[i30] >> 4) & 3);
            st.z0(24, (bArr[i30] >> 2) & 3);
            st.z0(25, (bArr[i30] >> 1) & 1);
            int i31 = i2 + 6;
            st.z0(26, (bArr[i31] >> 5) & 7);
            st.z0(27, (bArr[i31] >> 2) & 7);
            int i32 = i2 + 7;
            st.z0(28, (bArr[i32] >> 7) & 1);
            st.z0(30, (bArr[i32] >> 4) & 3);
            st.z0(31, (bArr[i32] >> 3) & 1);
            st.z0(32, (bArr[i32] >> 0) & 7);
            int i33 = i2 + 8;
            st.z0(33, (bArr[i33] >> 7) & 1);
            st.z0(34, (bArr[i33] >> 6) & 1);
            st.z0(35, (bArr[i33] >> 4) & 3);
            st.z0(36, (bArr[i33] >> 2) & 3);
            int i34 = i2 + 9;
            st.z0(37, (bArr[i34] >> 7) & 1);
            st.z0(38, (bArr[i34] >> 4) & 7);
            st.z0(39, (bArr[i34] >> 3) & 1);
            st.z0(40, (bArr[i34] >> 2) & 1);
            st.z0(41, (bArr[i34] >> 1) & 1);
            st.z0(42, (bArr[i34] >> 0) & 1);
            st.z0(43, (bArr[i2 + 10] >> 6) & 3);
            st.z0(29, bArr[i2 + 11] & 255);
            return;
        }
        if (b2 == 112) {
            st.z0(92, bArr[i2 + 2] & 255);
            st.z0(93, bArr[i2 + 3] & 255);
            st.z0(94, bArr[i2 + 4] & 255);
            st.z0(95, bArr[i2 + 5] & 255);
            st.z0(96, bArr[i2 + 6] & 255);
            st.z0(97, bArr[i2 + 7] & 255);
            int i35 = i2 + 8;
            st.z0(98, (bArr[i35] >> 7) & 1);
            st.z0(99, (bArr[i35] >> 6) & 1);
            return;
        }
        if (b2 == 113) {
            int i36 = i2 + 2;
            st.z0(138, (bArr[i36] >> 7) & 1);
            st.z0(139, (bArr[i36] >> 6) & 1);
            st.z0(140, (bArr[i36] >> 0) & 63);
            st.z0(141, bArr[i2 + 3] & 255);
            return;
        }
        switch (b2) {
            case 33:
                byte b3 = bArr[i2 + 2];
                byte b4 = bArr[i2 + 3];
                this.f5697c = b3 & 255;
                int i37 = 0;
                while (true) {
                    iArr = this.f5698d;
                    if (i37 < iArr.length) {
                        int i38 = this.f5697c;
                        if (i38 != iArr[i37][0]) {
                            i37++;
                        } else if (i38 != 0) {
                            this.f5696b = i37;
                        }
                    }
                }
                int i39 = this.f5697c;
                if (i39 != 16) {
                    if (i39 == 23) {
                        for (int i40 = 0; i40 < (b4 & 255); i40++) {
                            l0.b0.l0(31, 0);
                        }
                        l0.b0.l0(31, 1);
                    } else if (i39 != 24) {
                        int i41 = b4 & 255;
                        if (i41 == 1) {
                            if (i37 < iArr.length) {
                                l0.b0.l0(iArr[i37][1], 0);
                            }
                        } else if (i41 == 0) {
                            int i42 = this.f5696b;
                            if (i42 < iArr.length && i42 != 255) {
                                l0.b0.l0(iArr[i42][1], 1);
                            }
                            this.f5696b = 255;
                        }
                    } else {
                        for (int i43 = 0; i43 < (b4 & 255); i43++) {
                            l0.b0.l0(30, 0);
                        }
                        l0.b0.l0(30, 1);
                    }
                } else if ((b4 & 255) == 1) {
                    int i44 = h0.c.E;
                    if (i44 != 3) {
                        if (i44 == 4) {
                            l0.b0.l0(18, 0);
                            l0.b0.l0(18, 1);
                        } else if (i44 != 5) {
                            l0.b0.l0(13, 0);
                            l0.b0.l0(13, 1);
                        }
                    }
                    l0.b0.l0(26, 0);
                    l0.b0.l0(26, 1);
                }
                break;
            case 34:
                byte b5 = bArr[i2 + 2];
                byte b6 = bArr[i2 + 3];
                this.f5700f = b5 & 255;
                int i45 = 0;
                while (true) {
                    iArr2 = this.f5701g;
                    if (i45 < iArr2.length) {
                        int i46 = this.f5700f;
                        if (i46 != iArr2[i45][0]) {
                            i45++;
                        } else if (i46 != 0) {
                            this.f5699e = i45;
                        }
                    }
                }
                int i47 = this.f5700f;
                if (i47 == 2) {
                    for (int i48 = 0; i48 < (b6 & 255); i48++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                } else if (i47 == 3) {
                    for (int i49 = 0; i49 < (b6 & 255); i49++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                } else if (i47 == 13) {
                    for (int i50 = 0; i50 < (b6 & 255); i50++) {
                        l0.b0.l0(30, 0);
                    }
                    l0.b0.l0(30, 1);
                } else if (i47 == 14) {
                    for (int i51 = 0; i51 < (b6 & 255); i51++) {
                        l0.b0.l0(31, 0);
                    }
                    l0.b0.l0(31, 1);
                } else if ((b6 & 255) == 0) {
                    int i52 = this.f5699e;
                    if (i52 < iArr2.length && i52 != 255) {
                        l0.b0.l0(iArr2[i52][1], 1);
                    }
                    this.f5699e = 255;
                } else if (i45 < iArr2.length) {
                    l0.b0.l0(iArr2[i45][1], 0);
                }
                break;
            case 35:
                u0.d.R2(l0.c0.T0(bArr[i2 + 2] & 255));
                u0.d.S2(l0.c0.T0(bArr[i2 + 3] & 255));
                u0.d.T2(l0.c0.T0(bArr[i2 + 4] & 255));
                u0.d.U2(l0.c0.T0(bArr[i2 + 5] & 255));
                break;
            case 36:
                int i53 = i2 + 2;
                int i54 = bArr[i53] & 255;
                int i55 = i2 + 3;
                int i56 = bArr[i55] & 255;
                int i57 = i2 + 4;
                int i58 = bArr[i57] & 255;
                int i59 = i2 + 5;
                int i60 = bArr[i59] & 255;
                if (i54 == 0 && i56 == 0 && i58 == 0 && i60 == 0) {
                    u0.d.C2(0);
                } else if ((l0.c0.f13057g != i54 || l0.c0.f13058h != i56 || l0.c0.f13059i != i58 || l0.c0.f13060j != i60) && u0.b.f17342o == 0) {
                    u0.d.C2(1);
                    l0.c0.f13061k = 4;
                    l0.b0.b(l0.c0.f13062l);
                }
                l0.c0.f13057g = i54;
                l0.c0.f13058h = i56;
                l0.c0.f13059i = i58;
                l0.c0.f13060j = i60;
                u0.d.D2(l0.c0.T0(bArr[i53] & 255));
                u0.d.E2(l0.c0.T0(bArr[i55] & 255));
                u0.d.F2(l0.c0.T0(bArr[i57] & 255));
                u0.d.G2(l0.c0.T0(bArr[i59] & 255));
                break;
            default:
                switch (b2) {
                    case 80:
                        st.z0(44, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
                        st.z0(45, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                        st.z0(46, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
                        st.z0(47, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 9] & 255));
                        st.z0(48, ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 11] & 255));
                        st.z0(49, ((bArr[i2 + 12] << 8) & 65280) | (bArr[i2 + 13] & 255));
                        st.z0(50, (bArr[i2 + 17] & 255) | ((bArr[i2 + 16] << 8) & 65280));
                        break;
                    case 81:
                        st.z0(51, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
                        st.z0(52, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                        st.z0(53, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
                        st.z0(54, ((bArr[i2 + 8] << 8) & 65280) | (bArr[i2 + 9] & 255));
                        st.z0(55, ((bArr[i2 + 10] << 8) & 65280) | (bArr[i2 + 11] & 255));
                        st.z0(56, ((bArr[i2 + 12] << 8) & 65280) | (bArr[i2 + 13] & 255));
                        st.z0(57, ((bArr[i2 + 14] << 8) & 65280) | (bArr[i2 + 15] & 255));
                        st.z0(58, ((bArr[i2 + 16] << 8) & 65280) | (bArr[i2 + 17] & 255));
                        st.z0(59, ((bArr[i2 + 18] << 8) & 65280) | (bArr[i2 + 19] & 255));
                        st.z0(60, ((bArr[i2 + 20] << 8) & 65280) | (bArr[i2 + 21] & 255));
                        st.z0(61, ((bArr[i2 + 22] << 8) & 65280) | (bArr[i2 + 23] & 255));
                        st.z0(62, ((bArr[i2 + 24] << 8) & 65280) | (bArr[i2 + 25] & 255));
                        st.z0(63, ((bArr[i2 + 26] << 8) & 65280) | (bArr[i2 + 27] & 255));
                        st.z0(64, ((bArr[i2 + 28] << 8) & 65280) | (bArr[i2 + 29] & 255));
                        st.z0(65, (bArr[i2 + 31] & 255) | ((bArr[i2 + 30] << 8) & 65280));
                        break;
                    case 82:
                        int i61 = i2 + 2;
                        st.z0(66, (bArr[i61] >> 7) & 1);
                        st.z0(67, (bArr[i61] >> 6) & 1);
                        st.z0(68, (bArr[i61] >> 5) & 1);
                        st.z0(69, (bArr[i61] >> 4) & 1);
                        st.z0(70, (bArr[i61] >> 3) & 1);
                        st.z0(71, bArr[i2 + 3] & 255);
                        st.z0(72, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                        st.z0(73, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
                        st.z0(74, bArr[i2 + 8] & 255);
                        st.z0(75, ((bArr[i2 + 9] << 8) & 65280) | (bArr[i2 + 10] & 255));
                        st.z0(76, ((bArr[i2 + 11] << 8) & 65280) | (bArr[i2 + 12] & 255));
                        st.z0(77, (bArr[i2 + 14] & 255) | ((bArr[i2 + 13] << 8) & 65280));
                        break;
                    default:
                        switch (b2) {
                            case 96:
                                int i62 = i2 + 2;
                                st.z0(78, (bArr[i62] >> 7) & 1);
                                if (this.f5704j != ((bArr[i62] >> 7) & 1)) {
                                    int i63 = (bArr[i62] >> 7) & 1;
                                    this.f5704j = i63;
                                    if (i63 == 1) {
                                        u3();
                                    }
                                }
                                break;
                            case 97:
                                st.z0(79, bArr[i2 + 2] & 255);
                                int i64 = i2 + 3;
                                st.z0(80, (bArr[i64] >> 7) & 1);
                                st.z0(81, (bArr[i64] >> 6) & 1);
                                st.z0(82, (bArr[i64] >> 5) & 1);
                                st.z0(83, (bArr[i64] >> 4) & 1);
                                st.z0(84, (bArr[i64] >> 3) & 1);
                                st.z0(85, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
                                st.z0(86, ((bArr[i2 + 6] << 8) & 65280) | (bArr[i2 + 7] & 255));
                                st.z0(87, ((bArr[i2 + 8] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 9] << 8) & 65280) | (bArr[i2 + 10] & 255));
                                st.z0(88, (bArr[i2 + 13] & 255) | ((bArr[i2 + 11] << 16) & Spanned.SPAN_PRIORITY) | ((bArr[i2 + 12] << 8) & 65280));
                                break;
                            case 98:
                                int i65 = bArr[i2 + 2] & 255;
                                int i66 = bArr[i2 + 1] & 255;
                                int i67 = (bArr[i2 + 3] >> 4) & 15;
                                if (i67 == 0) {
                                    try {
                                        str = new String(bArr, i2 + 4, i66 - 2, "GB2312");
                                    } catch (UnsupportedEncodingException e2) {
                                        e2.printStackTrace();
                                        str = ProxyProperties.LOCAL_EXCL_LIST;
                                    }
                                } else if (i67 == 1) {
                                    try {
                                        str = new String(bArr, i2 + 4, i66 - 2, "UTF-16BE");
                                    } catch (UnsupportedEncodingException e3) {
                                        e3.printStackTrace();
                                        str = ProxyProperties.LOCAL_EXCL_LIST;
                                    }
                                } else if (i67 != 2) {
                                    str = ProxyProperties.LOCAL_EXCL_LIST;
                                } else {
                                    try {
                                        str = new String(bArr, i2 + 4, i66 - 2, "UTF-16LE");
                                    } catch (UnsupportedEncodingException e4) {
                                        e4.printStackTrace();
                                        str = ProxyProperties.LOCAL_EXCL_LIST;
                                    }
                                }
                                if (i65 == 1) {
                                    st.A0(90, new int[]{i65}, str);
                                    break;
                                } else if (i65 == 2) {
                                    st.A0(91, new int[]{i65}, str);
                                    break;
                                } else if (i65 == 3) {
                                    st.A0(89, new int[]{i65}, str);
                                    break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        this.f5711q.j();
        o1.y yVar = u0.c.f17381m;
        yVar.d(this.f5709o);
        l0.b0.p0(this.f5710p);
        u0.c.f17369a.d(this.f5707m);
        yVar.d(this.f5707m);
        u0.c.f17374f.d(this.f5706l);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 178) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 != 8) {
            if (i2 == 1003) {
                if (iArr == null || iArr.length <= 0) {
                    return;
                }
                z.k.s(227, -121, 2, 1, 1);
                return;
            }
            switch (i2) {
                case 0:
                    z.k.s(227, 132, 2, iArr[0], iArr[1]);
                    break;
                case 1:
                    z.k.s(227, 131, 2, iArr[0], iArr[1]);
                    break;
                case 2:
                    z.k.s(227, 144, 1, iArr[0]);
                    break;
                case 3:
                    z.k.s(227, 130, 3, iArr[0], iArr[1], iArr[2]);
                    break;
                case 4:
                    z.k.s(227, 160, 2, iArr[0], iArr[1]);
                    break;
                case 5:
                    z.k.s(227, 164, 3, iArr[0], iArr[1], iArr[2]);
                    break;
                case 6:
                    z.k.s(227, 161, 2, iArr[0], iArr[1]);
                    break;
            }
        }
        int i3 = iArr[0];
        if (i3 != 255) {
            switch (i3) {
                case 1:
                    e3(iArr[1]);
                    break;
                case 2:
                    c3(iArr[1]);
                    break;
                case 3:
                    d3(iArr[1]);
                    break;
                case 4:
                    g3(iArr[1]);
                    break;
                case 5:
                    f3(iArr[1]);
                    break;
                case 6:
                    b3(iArr[1]);
                    break;
                case 7:
                    a3(iArr[1]);
                    break;
            }
        }
        int i4 = iArr[1];
        if (i4 != 1) {
            if (i4 == 2) {
                f3(10000);
                L = pt.f9203g[162];
                int iB = this.f5711q.b(10, 0);
                int i5 = L;
                if (iB != i5) {
                    this.f5711q.g(10, i5);
                }
                st.z0(176, L);
                return;
            }
            if (i4 != 3) {
                return;
            }
            a3(10000);
            M = pt.f9203g[162];
            int iB2 = this.f5711q.b(11, 0);
            int i6 = M;
            if (iB2 != i6) {
                this.f5711q.g(11, i6);
            }
            st.z0(177, M);
            return;
        }
        c3(6);
        d3(10000);
        J = pt.f9203g[162];
        int iB3 = this.f5711q.b(8, 0);
        int i7 = J;
        if (iB3 != i7) {
            this.f5711q.g(8, i7);
        }
        st.z0(174, J);
        Time time = new Time(Time.getCurrentTimezone());
        time.setToNow();
        K = (((byte) time.monthDay) & 255) | ((((byte) (time.year + DrmManagerClient.ERROR_UNKNOWN)) << 16) & Spanned.SPAN_PRIORITY) | ((((byte) (time.month + 1)) << 8) & 65280);
        int iB4 = this.f5711q.b(9, 0);
        int i8 = K;
        if (iB4 != i8) {
            this.f5711q.g(9, i8);
        }
        st.z0(175, K);
    }

    public final void a3(int i2) {
        I = i2;
        st.z0(166, i2);
        int iB = this.f5711q.b(7, 1000);
        int i3 = I;
        if (iB != i3) {
            this.f5711q.g(7, i3);
        }
    }

    public final void b3(int i2) {
        H = i2;
        st.z0(169, i2);
        int iB = this.f5711q.b(6, 0);
        int i3 = H;
        if (iB != i3) {
            this.f5711q.g(6, i3);
        }
    }

    public final void c3(int i2) {
        D = i2;
        st.z0(164, i2);
        int iB = this.f5711q.b(2, 1);
        int i3 = D;
        if (iB != i3) {
            this.f5711q.g(2, i3);
        }
    }

    public final void d3(int i2) {
        E = i2;
        st.z0(163, i2);
        int iB = this.f5711q.b(3, 1000);
        int i3 = E;
        if (iB != i3) {
            this.f5711q.g(3, i3);
        }
    }

    public final void e3(int i2) {
        C = i2;
        st.z0(167, i2);
        int iB = this.f5711q.b(1, 0);
        int i3 = C;
        if (iB != i3) {
            this.f5711q.g(1, i3);
        }
    }

    public final void f3(int i2) {
        G = i2;
        st.z0(165, i2);
        int iB = this.f5711q.b(5, 1000);
        int i3 = G;
        if (iB != i3) {
            this.f5711q.g(5, i3);
        }
    }

    public final void g3(int i2) {
        F = i2;
        st.z0(168, i2);
        int iB = this.f5711q.b(4, 0);
        int i3 = F;
        if (iB != i3) {
            this.f5711q.g(4, i3);
        }
    }

    public final boolean h3(int i2, int i3, int i4) {
        int i5 = (i2 >> 16) & 255;
        int i6 = (i2 >> 8) & 255;
        int i7 = i2 & 255;
        int i8 = (i3 >> 16) & 255;
        int i9 = (i3 >> 8) & 255;
        int i10 = i3 & 255;
        if (i8 > i5) {
            int i11 = i9 + ((i8 - i5) * 12);
            int i12 = i6 + i4;
            if (i11 > i12) {
                return true;
            }
            return i11 == i12 && i10 > i7;
        }
        if (i8 != i5) {
            return false;
        }
        int i13 = i6 + i4;
        if (i9 > i13) {
            return true;
        }
        return i9 == i13 && i10 > i7;
    }

    public final void u3() {
        try {
            if (st.j0().equals("com.syu.carinfo.rzc.mazda.Rzc_Mazda_CarCD")) {
                return;
            }
            Intent intent = new Intent();
            intent.setClassName("com.syu.canbus", "com.syu.carinfo.rzc.mazda.Rzc_Mazda_CarCD");
            intent.addCategory(Intent.CATEGORY_DEFAULT);
            intent.setFlags(268435456);
            App.c().startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}

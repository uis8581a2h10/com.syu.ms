package k0;

import android.drm.DrmManagerClient;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.text.format.Time;

/* JADX INFO: loaded from: classes2.dex */
public class j7 extends nt {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static int[] f6769q = new int[5];

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static byte f6770r;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6774e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f6777h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6771b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f6772c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6773d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6775f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[][] f6776g = {new int[]{1, 7}, new int[]{2, 8}, new int[]{3, 12}, new int[]{4, 13}, new int[]{5, 18}, new int[]{6, 26}, new int[]{7, -1}, new int[]{8, 4}, new int[]{9, 3}, new int[]{10, 2}, new int[]{24, -1}};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6778i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[][] f6779j = {new int[]{1, 0}, new int[]{2, 3}, new int[]{3, 4}, new int[]{4, 29}, new int[]{5, 38}, new int[]{6, 6}, new int[]{7, 21}, new int[]{8, 53}, new int[]{9, 12}, new int[]{10, 40}, new int[]{11, 41}, new int[]{12, 42}, new int[]{13, 43}, new int[]{14, 44}, new int[]{15, 45}, new int[]{16, 16}, new int[]{17, 11}, new int[]{18, 58}, new int[]{19, 56}, new int[]{20, 2}, new int[]{21, 39}, new int[]{22, 29}, new int[]{23, 34}, new int[]{24, 35}, new int[]{25, 32}, new int[]{26, 33}, new int[]{27, 34}, new int[]{28, 33}, new int[]{29, 35}, new int[]{30, 32}, new int[]{31, 53}, new int[]{32, 1}, new int[]{33, -1}, new int[]{34, -1}, new int[]{35, -1}, new int[]{36, 54}, new int[]{37, 65}, new int[]{38, 54}, new int[]{39, 1}, new int[]{40, 18}, new int[]{41, -1}, new int[]{42, 29}, new int[]{43, 5}, new int[]{44, 2}, new int[]{45, 54}, new int[]{46, 10}, new int[]{47, 5}, new int[]{48, 18}, new int[]{49, 71}, new int[]{50, -1}, new int[]{51, 24}, new int[]{52, 18}, new int[]{53, 26}, new int[]{54, -1}, new int[]{55, 55}, new int[]{56, 1}, new int[]{57, 25}, new int[]{60, 66}, new int[]{61, -1}, new int[]{62, -1}, new int[]{63, 13}, new int[]{64, 25}, new int[]{65, -1}, new int[]{66, 38}, new int[]{67, 64}, new int[]{69, 7}, new int[]{70, 8}, new int[]{71, 74}, new int[]{72, 75}, new int[]{73, -1}, new int[]{74, -1}, new int[]{75, 21}, new int[]{76, 18}, new int[]{77, 27}, new int[]{78, 28}, new int[]{79, 56}, new int[]{80, 56}, new int[]{81, 63}, new int[]{82, -1}, new int[]{83, 12}, new int[]{84, -1}, new int[]{85, -1}, new int[]{86, 22}, new int[]{87, 4}, new int[]{88, 3}, new int[]{89, 4}, new int[]{90, 3}, new int[]{91, 4}, new int[]{92, 3}, new int[]{93, -1}, new int[]{94, -1}, new int[]{95, -1}, new int[]{96, -1}, new int[]{97, 62}, new int[]{98, 15}, new int[]{99, 10}};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6780k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Runnable f6781l = new a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f6782m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Runnable f6783n = new b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Runnable f6784o = new c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Runnable f6785p = new d();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = j7.this.f6780k;
            int i3 = u0.b.D;
            if (i2 != i3) {
                if (i3 == 5) {
                    z.k.s(227, 2, i.a.Theme_actionModeWebSearchDrawable, 1, 2);
                } else if (i2 == 5) {
                    z.k.s(227, 2, i.a.Theme_actionModeWebSearchDrawable, 1, 1);
                }
                j7.this.f6780k = u0.b.D;
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            l0.b0.b(j7.this.f6784o);
            j7 j7Var = j7.this;
            j7Var.f6782m = 5;
            j7Var.f6772c = 0;
            j7Var.f6773d = 0;
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j7 j7Var = j7.this;
            int i2 = j7Var.f6782m - 1;
            j7Var.f6782m = i2;
            if (i2 <= 0) {
                l0.b0.p0(j7Var.f6784o);
                j7.this.f6782m = 5;
                return;
            }
            if (u0.b.f17301a0 == 1) {
                if (u0.b.D == 5) {
                    z.k.s(227, 2, i.a.Theme_actionModeWebSearchDrawable, 1, 2);
                } else {
                    z.k.s(227, 2, i.a.Theme_actionModeWebSearchDrawable, 1, 1);
                }
                int i3 = pt.f9195c;
                if (i3 == 0) {
                    z.k.s(227, 2, 36, 8, 8);
                    return;
                }
                if (i3 == 1) {
                    z.k.s(227, 2, 36, 6, 8);
                } else if (i3 == 2) {
                    z.k.s(227, 2, 36, 7, 8);
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    z.k.s(227, 2, 36, 9, 8);
                }
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Time time = new Time(Time.getCurrentTimezone());
            time.setToNow();
            z.k.s(227, 10, -53, 0, (byte) time.hour, (byte) time.minute, 0, 0, 0, (byte) (time.year + DrmManagerClient.ERROR_UNKNOWN), (byte) (time.month + 1), (byte) time.monthDay, 0);
        }
    }

    public static int a3(int i2) {
        if (i2 == 255) {
            return 10;
        }
        return (i2 * 10) / 255;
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
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
        st.A(this.f6785p);
        u0.c.f17381m.a(this.f6783n, 1);
        u0.c.f17369a.a(this.f6781l, 1);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int[][] iArr2;
        byte b2 = bArr[i2 + 1];
        if (b2 == -52) {
            int i5 = i2 + 2;
            st.z0(101, bArr[i5] & 1);
            st.z0(102, (bArr[i5] >> 1) & 1);
            int i6 = i2 + 3;
            st.z0(103, bArr[i6] & 1);
            st.z0(104, (bArr[i6] >> 1) & 1);
            int[] iArr3 = {bArr[i2 + 4] & 255, bArr[i2 + 5] & 255, bArr[i2 + 6] & 255, bArr[i2 + 7] & 255, f6770r};
            st.D0(105, iArr3, f6769q);
            f6769q = iArr3;
            byte b3 = (byte) (f6770r + 1);
            f6770r = b3;
            if (b3 > 16) {
                f6770r = (byte) 0;
                return;
            }
            return;
        }
        if (b2 == -45) {
            int i7 = i2 + 3;
            if (this.f6771b != bArr[i7]) {
                byte b4 = bArr[i7];
                this.f6771b = b4;
                if (b4 == 1) {
                    o1.u.j();
                    return;
                } else {
                    if (b4 == 0 && u0.b.D == 5) {
                        l0.b0.l0(5, 0);
                        l0.b0.l0(5, 1);
                        u0.b.f17306c.c(0);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 21) {
            st.z0(98, ((bArr[i2 + 2] << 8) & 65280) | (bArr[i2 + 3] & 255));
            st.z0(99, ((bArr[i2 + 4] << 8) & 65280) | (bArr[i2 + 5] & 255));
            st.z0(100, (bArr[i2 + 11] & 255) | ((bArr[i2 + 10] << 8) & 65280));
            return;
        }
        if (b2 == 33) {
            byte b5 = bArr[i2 + 2];
            byte b6 = bArr[i2 + 3];
            this.f6778i = b5 & 255;
            int i8 = 0;
            while (true) {
                iArr = this.f6779j;
                if (i8 >= iArr.length) {
                    break;
                }
                int i9 = this.f6778i;
                if (i9 == iArr[i8][0]) {
                    if (i9 == 0) {
                        break;
                    }
                    this.f6777h = i8;
                    break;
                }
                i8++;
            }
            if (b6 == 1) {
                if (i8 < iArr.length) {
                    l0.b0.l0(iArr[i8][1], 0);
                    return;
                }
                return;
            } else {
                if (b6 == 0) {
                    int i10 = this.f6777h;
                    if (i10 < iArr.length) {
                        l0.b0.l0(iArr[i10][1], 1);
                    }
                    this.f6777h = 255;
                    return;
                }
                return;
            }
        }
        if (b2 == 34) {
            byte b7 = bArr[i2 + 2];
            byte b8 = bArr[i2 + 3];
            if (b7 == 0) {
                this.f6772c = 0;
                this.f6773d = 0;
                return;
            }
            if (b7 != 1) {
                if (b7 == 2 && b8 != (i4 = this.f6773d)) {
                    if (b8 > i4) {
                        for (int i11 = 0; i11 < b8 - this.f6773d; i11++) {
                            l0.b0.l0(31, 0);
                        }
                        l0.b0.l0(31, 1);
                    } else if (b8 < i4) {
                        for (int i12 = 0; i12 < this.f6773d - b8; i12++) {
                            l0.b0.l0(30, 0);
                        }
                        l0.b0.l0(30, 1);
                    }
                    this.f6773d = b8;
                    return;
                }
                return;
            }
            int i13 = this.f6772c;
            if (b8 != i13) {
                if (b8 > i13) {
                    for (int i14 = 0; i14 < b8 - this.f6772c; i14++) {
                        l0.b0.l0(7, 0);
                    }
                    l0.b0.l0(7, 1);
                } else if (b8 < i13) {
                    for (int i15 = 0; i15 < this.f6772c - b8; i15++) {
                        l0.b0.l0(8, 0);
                    }
                    l0.b0.l0(8, 1);
                }
                this.f6772c = b8;
                return;
            }
            return;
        }
        if (b2 == 114) {
            if (pt.a()) {
                st.p(bArr[i2 + 6] & 255, bArr[i2 + 7] & 255, 140);
                if ((bArr[i2 + 2] & 255 & 32) == 32) {
                    u0.d.C2(1);
                } else {
                    u0.d.C2(0);
                }
                this.f6775f = bArr[i2 + 4] & 255;
                int i16 = 0;
                while (true) {
                    iArr2 = this.f6776g;
                    if (i16 >= iArr2.length) {
                        break;
                    }
                    int i17 = this.f6775f;
                    if (i17 == iArr2[i16][0]) {
                        if (i17 == 0) {
                            break;
                        }
                        this.f6774e = i16;
                        break;
                    }
                    i16++;
                }
                if (this.f6775f == 0) {
                    int i18 = this.f6774e;
                    if (i18 < iArr2.length) {
                        l0.b0.l0(iArr2[i18][1], 1);
                    }
                    this.f6774e = 255;
                } else if (i16 < iArr2.length) {
                    l0.b0.l0(iArr2[i16][1], 0);
                }
                u0.d.R2(a3(bArr[i2 + 8] & 255));
                u0.d.S2(a3(bArr[i2 + 9] & 255));
                u0.d.T2(a3(bArr[i2 + 10] & 255));
                u0.d.U2(a3(bArr[i2 + 11] & 255));
                u0.d.D2(a3(bArr[i2 + 12] & 255));
                u0.d.E2(a3(bArr[i2 + 13] & 255));
                u0.d.F2(a3(bArr[i2 + 14] & 255));
                u0.d.G2(a3(bArr[i2 + 15] & 255));
                return;
            }
            return;
        }
        if (b2 != 115) {
            return;
        }
        int i19 = i2 + 8;
        st.z0(109, bArr[i19] & 255);
        int i20 = i2 + 3;
        st.z0(29, (bArr[i20] >> 0) & 3);
        st.z0(30, (bArr[i20] >> 2) & 3);
        int i21 = i2 + 2;
        st.z0(10, (bArr[i21] >> 6) & 1);
        st.z0(12, (bArr[i21] >> 4) & 3);
        st.z0(13, (bArr[i21] >> 3) & 1);
        st.z0(14, (bArr[i21] >> 2) & 1);
        st.z0(53, (bArr[i21] >> 1) & 1);
        st.z0(26, (bArr[i21] >> 0) & 1);
        st.z0(38, (bArr[i20] >> 7) & 1);
        st.z0(11, (bArr[i20] >> 6) & 1);
        st.z0(16, (bArr[i20] >> 5) & 1);
        st.z0(65, (bArr[i20] >> 4) & 1);
        int i22 = i2 + 4;
        int i23 = bArr[i22] & 255;
        int i24 = i2 + 5;
        int i25 = bArr[i24] & 255;
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            i23 = bArr[i24] & 255;
            i25 = bArr[i22] & 255;
        }
        if (i23 == -1) {
            st.z0(27, -3);
        } else if (i23 == 0) {
            st.z0(27, -1);
        } else if (i23 != 1) {
            st.z0(27, i23);
        } else {
            st.z0(27, -2);
        }
        if (i25 == -1) {
            st.z0(28, -3);
        } else if (i25 == 0) {
            st.z0(28, -1);
        } else if (i25 != 1) {
            st.z0(28, i25);
        } else {
            st.z0(28, -2);
        }
        int i26 = i2 + 6;
        st.z0(20, (bArr[i26] >> 6) & 1);
        st.z0(19, (bArr[i26] >> 5) & 1);
        st.z0(18, (bArr[i26] >> 4) & 1);
        st.z0(21, (bArr[i26] >> 0) & 15);
        int i27 = i2 + 7;
        st.z0(24, (bArr[i27] >> 6) & 1);
        st.z0(23, (bArr[i27] >> 5) & 1);
        st.z0(22, (bArr[i27] >> 4) & 1);
        st.z0(25, (bArr[i27] >> 0) & 15);
        byte b9 = bArr[i2 + 9];
        if ((b9 & 1) != 0) {
            if (SystemProperties.getBoolean("persist.syu.reversefrontdoor", false)) {
                st.z0(1, (b9 >> 7) & 1);
                st.z0(2, (b9 >> 6) & 1);
            } else {
                st.z0(1, (b9 >> 6) & 1);
                st.z0(2, (b9 >> 7) & 1);
            }
            st.z0(3, (b9 >> 5) & 1);
            st.z0(4, (b9 >> 4) & 1);
            st.z0(5, (b9 >> 3) & 1);
            st.z0(0, (b9 >> 2) & 1);
        }
        int i28 = bArr[i19] & 255;
        int i29 = (i28 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR;
        if (i28 == 0) {
            u0.d.A3(0);
        } else {
            u0.d.A3(i29);
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(this.f6785p);
        u0.c.f17381m.d(this.f6783n);
        l0.b0.p0(this.f6784o);
        u0.c.f17369a.d(this.f6781l);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 110) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        switch (i2) {
            case 0:
                if (iArr != null && iArr.length > 0) {
                    z.k.s(227, 3, 124, 1, 0, 0);
                    break;
                }
                break;
            case 1:
                if (iArr != null && iArr.length > 0) {
                    z.k.s(227, 3, 124, 2, 0, 0);
                    break;
                }
                break;
            case 2:
            case 3:
                if (iArr != null && iArr.length > 0) {
                    z.k.s(227, 3, -51, iArr[0], 0, 0);
                    break;
                }
                break;
            case 4:
                if (iArr != null && iArr.length > 0) {
                    z.k.s(227, 3, -51, iArr[0], iArr[1], iArr[2]);
                    break;
                }
                break;
            case 5:
                if (iArr != null && iArr.length > 0) {
                    z.k.s(227, 3, -51, iArr[0], iArr[1], 0);
                    break;
                }
                break;
            case 6:
                if (iArr != null && iArr.length > 0) {
                    z.k.s(227, 3, 124, iArr[0], 0, 0);
                    break;
                }
                break;
        }
    }
}

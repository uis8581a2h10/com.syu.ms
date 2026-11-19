package k0;

import android.os.SystemProperties;
import android.provider.CalendarContract;

/* JADX INFO: loaded from: classes2.dex */
public class ec extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4740e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[][] f4741f = {new int[]{131, 12}, new int[]{136, 3}, new int[]{137, 4}, new int[]{138, 2}, new int[]{160, 27}, new int[]{161, 28}, new int[]{129, 7}, new int[]{130, 8}, new int[]{133, 18}, new int[]{134, 26}, new int[]{197, 76}, new int[]{198, 1}, new int[]{199, 18}, new int[]{1, 0}, new int[]{2, 3}, new int[]{3, 4}, new int[]{22, 13}, new int[]{36, 2}, new int[]{40, 18}, new int[]{54, 5}, new int[]{55, 16}, new int[]{56, 39}, new int[]{57, 1}, new int[]{74, 38}, new int[]{75, 21}, new int[]{43, 5}, new int[]{53, 1}, new int[]{132, 13}, new int[]{139, 12}, new int[]{47, 55}, new int[]{71, 74}, new int[]{72, 75}, new int[]{73, 15}};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4742g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4743h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Runnable f4744i = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ec ecVar = ec.this;
            ecVar.f4742g = 0;
            ecVar.f4743h = 0;
        }
    }

    public static int a3(int i2) {
        if (i2 == 0) {
            return 15;
        }
        if (i2 == 1) {
            return 0;
        }
        if (i2 != 2) {
            return i2 != 3 ? 15 : 9;
        }
        return 6;
    }

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        ot otVar = this.f8513a;
        otVar.f8824a = null;
        otVar.f8828e = 0;
        otVar.f8829f = 1;
        otVar.f8830g = 1;
        otVar.f8838o = 0;
        if (pt.a()) {
            st.A(l0.g0.f13093e);
            w0.e.f17810a.a(l0.g0.f13093e, 1);
            w0.e.f17814e.a(l0.g0.f13093e, 1);
            u0.c.f17381m.a(this.f4744i, 1);
        }
        z.k.s(227, 2, 36, 37, 9);
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int[][] iArr2;
        int i9;
        byte b2 = bArr[i2 + 1];
        if (b2 == -16) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        if (b2 == 17) {
            if (pt.a()) {
                byte b3 = bArr[i2 + 5];
                this.f4739d = (bArr[i2 + 4] & 255) | 128;
                int i10 = 0;
                while (true) {
                    iArr = this.f4741f;
                    if (i10 >= iArr.length) {
                        break;
                    }
                    int i11 = this.f4739d;
                    if (i11 == iArr[i10][0]) {
                        if (i11 == 0) {
                            break;
                        }
                        this.f4737b = i10;
                        break;
                    }
                    i10++;
                }
                if ((b3 & 255) != 0) {
                    if (i10 < iArr.length) {
                        l0.b0.l0(iArr[i10][1], 0);
                        return;
                    }
                    return;
                } else {
                    int i12 = this.f4737b;
                    if (i12 < iArr.length && i12 != 255) {
                        l0.b0.l0(iArr[i12][1], 1);
                    }
                    this.f4737b = 255;
                    return;
                }
            }
            return;
        }
        if (b2 != 49) {
            if (b2 == 65) {
                if (pt.a()) {
                    u0.d.R2(a3(bArr[i2 + 2] & 255));
                    u0.d.S2(a3(bArr[i2 + 3] & 255));
                    u0.d.T2(a3(bArr[i2 + 4] & 255));
                    u0.d.U2(a3(bArr[i2 + 5] & 255));
                    u0.d.D2(a3(bArr[i2 + 6] & 255));
                    u0.d.E2(a3(bArr[i2 + 7] & 255));
                    u0.d.F2(a3(bArr[i2 + 8] & 255));
                    u0.d.G2(a3(bArr[i2 + 9] & 255));
                    return;
                }
                return;
            }
            if (b2 == 33) {
                if (pt.a()) {
                    this.f4740e = bArr[i2 + 2] & 255;
                    byte b4 = bArr[i2 + 3];
                    int i13 = 0;
                    while (true) {
                        iArr2 = this.f4741f;
                        if (i13 >= iArr2.length) {
                            break;
                        }
                        int i14 = this.f4740e;
                        if (i14 == iArr2[i13][0]) {
                            if (i14 == 0) {
                                break;
                            }
                            this.f4738c = i13;
                            break;
                        }
                        i13++;
                    }
                    if ((b4 & 255) != 0) {
                        if (i13 < iArr2.length) {
                            l0.b0.l0(iArr2[i13][1], 0);
                            return;
                        }
                        return;
                    } else {
                        int i15 = this.f4738c;
                        if (i15 < iArr2.length && i15 != 255) {
                            l0.b0.l0(iArr2[i15][1], 1);
                        }
                        this.f4738c = 255;
                        return;
                    }
                }
                return;
            }
            if (b2 == 34 && pt.a()) {
                byte b5 = bArr[i2 + 2];
                byte b6 = bArr[i2 + 3];
                if (b5 == 1) {
                    int i16 = this.f4742g;
                    if (b6 != i16) {
                        if (b6 > i16) {
                            for (int i17 = 0; i17 < b6 - this.f4742g; i17++) {
                                l0.b0.l0(7, 0);
                            }
                            l0.b0.l0(7, 1);
                        } else if (b6 < i16) {
                            for (int i18 = 0; i18 < this.f4742g - b6; i18++) {
                                l0.b0.l0(8, 0);
                            }
                            l0.b0.l0(8, 1);
                        }
                        this.f4742g = b6;
                        return;
                    }
                    return;
                }
                if ((b5 == 2 || b5 == 3) && b6 != (i9 = this.f4743h)) {
                    if (b6 > i9) {
                        for (int i19 = 0; i19 < b6 - this.f4743h; i19++) {
                            l0.b0.l0(31, 0);
                        }
                        l0.b0.l0(31, 1);
                    } else if (b6 < i9) {
                        for (int i20 = 0; i20 < this.f4743h - b6; i20++) {
                            l0.b0.l0(30, 0);
                        }
                        l0.b0.l0(30, 1);
                    }
                    this.f4743h = b6;
                    return;
                }
                return;
            }
            return;
        }
        byte b7 = bArr[i2 + 2];
        byte b8 = bArr[i2 + 3];
        byte b9 = bArr[i2 + 4];
        byte b10 = bArr[i2 + 6];
        byte b11 = bArr[i2 + 7];
        st.z0(10, (b7 >> 6) & 1);
        st.z0(13, (b7 >> 3) & 1);
        st.z0(62, (b7 >> 2) & 1);
        st.z0(11, (b7 >> 0) & 3);
        int[] iArr3 = new int[1];
        iArr3[0] = ((b8 >> 4) & 1) == 1 ? 0 : 1;
        st.z0(12, iArr3);
        st.z0(65, (b9 >> 4) & 1);
        if (b10 == 1) {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 1;
        } else if (b10 == 2) {
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i4 = 1;
        } else if (b10 != 3) {
            if (b10 == 5) {
                i4 = 0;
                i5 = 0;
                i8 = 0;
                i6 = 1;
            } else if (b10 != 6) {
                switch (b10) {
                    case 11:
                        i4 = 0;
                        i6 = 0;
                        i7 = 0;
                        i8 = 0;
                        i5 = 1;
                        break;
                    case 12:
                        i4 = 0;
                        i7 = 0;
                        i8 = 0;
                        i5 = 1;
                        i6 = 1;
                        break;
                    case 13:
                        i4 = 0;
                        i6 = 0;
                        i8 = 0;
                        i5 = 1;
                        i7 = 1;
                        break;
                    case 14:
                        i4 = 0;
                        i8 = 0;
                        i5 = 1;
                        i6 = 1;
                        break;
                    default:
                        i4 = 0;
                        i5 = 0;
                        i6 = 0;
                        i7 = 0;
                        i8 = 0;
                        break;
                }
            } else {
                i4 = 0;
                i5 = 0;
                i6 = 0;
                i8 = 0;
                i7 = 1;
            }
            i7 = i6;
        } else {
            i4 = 0;
            i5 = 0;
            i7 = 0;
            i8 = 0;
            i6 = 1;
        }
        st.z0(15, i4);
        st.z0(18, i5);
        st.z0(20, i6);
        st.z0(19, i7);
        st.z0(49, i8);
        st.z0(21, b11);
        if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
            int i21 = bArr[i2 + 9] & 255;
            if (i21 == 254) {
                st.z0(27, -2);
            } else if (i21 != 255) {
                st.z0(27, i21 * 5);
            } else {
                st.z0(27, -3);
            }
            int i22 = bArr[i2 + 8] & 255;
            if (i22 == 254) {
                st.z0(28, -2);
            } else if (i22 != 255) {
                st.z0(28, i22 * 5);
            } else {
                st.z0(28, -3);
            }
        } else {
            int i23 = bArr[i2 + 8] & 255;
            if (i23 == 254) {
                st.z0(27, -2);
            } else if (i23 != 255) {
                st.z0(27, i23 * 5);
            } else {
                st.z0(27, -3);
            }
            int i24 = bArr[i2 + 9] & 255;
            if (i24 == 254) {
                st.z0(28, -2);
            } else if (i24 != 255) {
                st.z0(28, i24 * 5);
            } else {
                st.z0(28, -3);
            }
        }
        if (pt.a()) {
            int i25 = bArr[i2 + 13] & 255;
            if (i25 == 0) {
                u0.d.A3(0);
            } else {
                u0.d.A3((i25 * 5) + CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR);
            }
        }
    }

    @Override // k0.nt
    public void W2() {
        st.r0(l0.g0.f13093e);
        w0.e.f17810a.d(l0.g0.f13093e);
        w0.e.f17814e.d(l0.g0.f13093e);
        u0.c.f17381m.d(this.f4744i);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 98) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
    }
}

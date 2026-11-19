package k0;

import android.os.SystemProperties;
import app.App;

/* JADX INFO: loaded from: classes2.dex */
public class ni extends nt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8363c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[][] f8364d = {new int[]{1, 3}, new int[]{2, 4}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8365e = -1;

    @Override // k0.nt, y.c
    public y.f M1(int i2, int[] iArr, float[] fArr, String[] strArr) {
        return null;
    }

    @Override // k0.nt
    public void S2() {
        u0.c.f17381m.a(l0.c0.f13064n, 1);
        ot otVar = this.f8513a;
        otVar.f8824a = new String[]{"com.syu.canbus"};
        otVar.f8828e = 0;
        otVar.f8829f = 1;
        otVar.f8830g = 0;
        if (App.c().getResources().getConfiguration().orientation != 1) {
            this.f8513a.f8832i = 1;
        } else {
            this.f8513a.f8832i = 0;
        }
        ot otVar2 = this.f8513a;
        otVar2.f8825b = 0;
        otVar2.f8826c = 0;
        otVar2.f8827d = 0;
        otVar2.f8838o = 0;
        otVar2.f8831h = 0;
        otVar2.f8839p = 1;
    }

    @Override // k0.nt
    public void U2(byte[] bArr, int i2, int i3) {
        int[][] iArr;
        int i4;
        int i5;
        int i6;
        byte b2 = bArr[i2];
        if (b2 == 16) {
            st.z0(145, bArr[i2 + 2] & 3);
        }
        if (b2 == 17) {
            byte b3 = bArr[i2 + 2];
            byte b4 = bArr[i2 + 3];
            this.f8363c = b3 & 255;
            int i7 = 0;
            while (true) {
                iArr = this.f8364d;
                if (i7 >= iArr.length) {
                    break;
                }
                int i8 = this.f8363c;
                if (i8 == iArr[i7][0]) {
                    if (i8 == 0) {
                        break;
                    }
                    this.f8362b = i7;
                    break;
                }
                i7++;
            }
            if ((b4 & 255) != 0) {
                if (i7 < iArr.length) {
                    l0.b0.l0(iArr[i7][1], 0);
                    return;
                }
                return;
            } else {
                int i9 = this.f8362b;
                if (i9 < iArr.length && i9 != 255) {
                    l0.b0.l0(iArr[i9][1], 1);
                }
                this.f8362b = 255;
                return;
            }
        }
        if (b2 == 127) {
            st.M(new String(bArr, i2 + 2, i3 - 2));
            return;
        }
        switch (b2) {
            case 2:
                int i10 = bArr[i2 + 2] & 255;
                int i11 = bArr[i2 + 3] & 255;
                int i12 = bArr[i2 + 4] & 255;
                int i13 = bArr[i2 + 5] & 255;
                if (SystemProperties.getBoolean("persist.fyt.reversetemp", false)) {
                    if (i11 == 0) {
                        st.z0(27, -1);
                    } else if (i11 == 1) {
                        st.z0(27, -2);
                    } else if (i11 != 29) {
                        st.z0(27, i11);
                    } else {
                        st.z0(27, -3);
                    }
                    if (i10 == 0) {
                        st.z0(28, -1);
                    } else if (i10 == 1) {
                        st.z0(28, -2);
                    } else if (i10 != 29) {
                        st.z0(28, i10);
                    } else {
                        st.z0(28, -3);
                    }
                } else {
                    if (i10 == 0) {
                        st.z0(27, -1);
                    } else if (i10 == 1) {
                        st.z0(27, -2);
                    } else if (i10 != 29) {
                        st.z0(27, i10);
                    } else {
                        st.z0(27, -3);
                    }
                    if (i11 == 0) {
                        st.z0(28, -1);
                    } else if (i11 == 1) {
                        st.z0(28, -2);
                    } else if (i11 != 29) {
                        st.z0(28, i11);
                    } else {
                        st.z0(28, -3);
                    }
                }
                st.z0(21, (i12 >> 3) & 7);
                int i14 = i12 & 7;
                if (i14 != 1) {
                    if (i14 == 2) {
                        i4 = 0;
                        i6 = 1;
                    } else if (i14 == 3) {
                        i4 = 0;
                        i6 = 0;
                        i5 = 1;
                    } else if (i14 == 4) {
                        i6 = 0;
                        i4 = 1;
                        i5 = 1;
                    } else if (i14 != 5) {
                        i4 = 0;
                        i6 = 0;
                    } else {
                        i6 = 0;
                        i5 = 0;
                        i4 = 1;
                    }
                    i5 = i6;
                } else {
                    i4 = 0;
                    i5 = 0;
                    i6 = 1;
                }
                st.z0(18, i4);
                st.z0(19, i6);
                st.z0(20, i5);
                st.z0(77, (i12 >> 0) & 7);
                st.z0(16, (i13 >> 6) & 1);
                st.z0(65, (i13 >> 5) & 1);
                st.z0(14, (i13 >> 4) & 1);
                if (((i13 >> 3) & 1) == 1) {
                    st.z0(12, 1);
                } else if (((i13 >> 2) & 1) == 1) {
                    st.z0(12, 0);
                }
                st.z0(13, (i13 >> 1) & 1);
                st.z0(11, (i13 >> 0) & 1);
                break;
            case 3:
                int i15 = i2 + 2;
                st.z0(100, (bArr[i15] >> 7) & 1);
                st.z0(101, (bArr[i15] >> 6) & 1);
                st.z0(102, (bArr[i15] >> 5) & 1);
                st.z0(103, (bArr[i15] >> 4) & 1);
                st.z0(104, (bArr[i15] >> 3) & 1);
                break;
            case 4:
                st.z0(105, bArr[i2 + 2] & 255);
                int i16 = i2 + 3;
                st.z0(106, bArr[i16] & 255);
                switch (bArr[i16]) {
                    case 0:
                        st.z0(107, ((bArr[i2 + 5] & 255) | (65280 & (bArr[i2 + 4] << 8))) & 65535);
                        break;
                    case 1:
                        st.z0(108, ((bArr[i2 + 5] & 255) | (65280 & (bArr[i2 + 4] << 8))) & 65535);
                        break;
                    case 2:
                        st.z0(109, ((bArr[i2 + 5] & 255) | (65280 & (bArr[i2 + 4] << 8))) & 65535);
                        break;
                    case 3:
                        st.z0(110, ((bArr[i2 + 5] & 255) | (65280 & (bArr[i2 + 4] << 8))) & 65535);
                        break;
                    case 4:
                        st.z0(111, ((bArr[i2 + 5] & 255) | (65280 & (bArr[i2 + 4] << 8))) & 65535);
                        break;
                    case 5:
                        st.z0(112, ((bArr[i2 + 5] & 255) | (65280 & (bArr[i2 + 4] << 8))) & 65535);
                        break;
                    case 6:
                        st.z0(113, ((bArr[i2 + 5] & 255) | (65280 & (bArr[i2 + 4] << 8))) & 65535);
                        break;
                }
                break;
            case 5:
                st.y0(114, new String(bArr, i2 + 2, 16));
                break;
            case 6:
                int i17 = i2 + 2;
                st.z0(118, (bArr[i17] >> 7) & 1);
                st.z0(119, (bArr[i17] >> 6) & 1);
                st.z0(120, (bArr[i17] >> 5) & 1);
                st.z0(121, (bArr[i17] >> 4) & 1);
                st.z0(122, (bArr[i17] >> 3) & 1);
                st.z0(134, (bArr[i17] >> 0) & 7);
                int i18 = i2 + 3;
                st.z0(124, (bArr[i18] >> 6) & 3);
                st.z0(125, (bArr[i18] >> 4) & 3);
                st.z0(126, (bArr[i18] >> 2) & 3);
                st.z0(127, (bArr[i18] >> 0) & 3);
                int i19 = i2 + 4;
                st.z0(128, (bArr[i19] >> 6) & 3);
                st.z0(129, (bArr[i19] >> 4) & 3);
                break;
            case 7:
                st.z0(130, bArr[i2 + 2] & 255);
                st.z0(131, bArr[i2 + 3] & 255);
                st.z0(132, bArr[i2 + 4] & 255);
                st.z0(133, bArr[i2 + 5] & 255);
                st.z0(123, bArr[i2 + 6] & 255);
                break;
            case 8:
                st.y0(135, new String(bArr, i2 + 2, 16));
                break;
            case 9:
                int i20 = i2 + 2;
                int i21 = (bArr[i20] >> 5) & 7;
                if (i21 == 1) {
                    st.z0(138, bArr[i20] & 31);
                    break;
                } else if (i21 == 2) {
                    st.z0(139, bArr[i20] & 31);
                    break;
                } else if (i21 == 3) {
                    st.z0(140, bArr[i20] & 31);
                    break;
                } else if (i21 == 4) {
                    st.z0(141, bArr[i20] & 31);
                    break;
                } else if (i21 == 5) {
                    st.z0(142, bArr[i20] & 1);
                    break;
                }
                break;
            case 10:
                int i22 = i2 + 2;
                if (((bArr[i22] >> 7) & 1) == 1) {
                    st.z0(143, bArr[i22] & 127);
                }
                break;
        }
    }

    @Override // k0.nt
    public void W2() {
        u0.c.f17381m.d(l0.c0.f13064n);
        l0.b0.p0(l0.c0.f13065o);
    }

    @Override // k0.nt, y.c
    public void Y1(y.b bVar, int i2, int i3) {
        if (i2 < 0 || i2 >= 146) {
            return;
        }
        o1.x.v(bVar, i2, pt.f9203g[i2]);
    }

    @Override // k0.nt, y.c
    public void Z0(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 0 && iArr != null && iArr.length > 0) {
            if (pt.W != 1) {
                a3(iArr[0]);
                return;
            }
            if (iArr[0] == 9) {
                a3(11);
                return;
            }
            if (iArr[0] == 10) {
                a3(12);
                return;
            }
            if (iArr[0] == 11) {
                a3(9);
            } else if (iArr[0] == 12) {
                a3(10);
            } else {
                a3(iArr[0]);
            }
        }
    }

    public final void a3(int i2) {
        int i3 = (this.f8365e + 1) % 2;
        this.f8365e = i3;
        int[] iArr = new int[7];
        iArr[0] = 227;
        iArr[1] = 51;
        iArr[2] = 4;
        iArr[3] = (byte) i2;
        iArr[4] = i3 == 0 ? 34 : 204;
        iArr[5] = 0;
        iArr[6] = 0;
        z.k.s(iArr);
    }
}

package module.sound;

import android.bluetooth.BluetoothClass;
import android.content.Context;
import android.media.AudioManager;
import android.media.AudioService;
import android.media.MediaPlayer;
import android.media.TextTrackRegion;
import android.media.videoeditor.MediaProperties;
import android.net.ConnectivityManager;
import android.net.ProxyProperties;
import android.net.UrlQuerySanitizer;
import android.net.dhcp.DhcpPacket;
import android.os.Handler;
import android.os.SystemProperties;
import android.provider.CalendarContract;
import android.provider.Downloads;
import android.text.Spanned;
import android.util.Log;
import android.util.TimedRemoteCaller;
import android.view.Window;
import android.widget.SpellChecker;
import app.App;
import base.Configure;
import chip.Chip;
import com.syu.jni.ToolsJni;
import com.syu.ms.R;
import java.util.Arrays;
import k0.pt;
import n0.d4;
import n0.k4;
import o1.d0;
import o1.h0;
import o1.n;
import o1.o0;
import o1.s0;
import plugins.BusKtv;
import util.log.LogType;

/* JADX INFO: loaded from: classes2.dex */
public class C7739CH8 extends AudioDevice {
    public static double[] La = {0.0d, 10.0d, 10.0d, 10.0d, 10.0d, 10.0d, 10.0d, 9.5d, 9.0d, 8.5d, 8.0d, 7.5d, 7.0d, 6.5d, 6.0d, 5.5d, 5.0d, 4.5d, 4.0d, 3.5d, 3.0d, 2.5d, 2.0d, 1.5d, 1.0d, 0.5d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d};
    public static double[] Ma = {0.0d, 7.0d, 7.0d, 7.0d, 7.0d, 7.0d, 7.0d, 6.8d, 6.5d, 6.2d, 5.9d, 5.6d, 5.2d, 4.8d, 4.4d, 4.0d, 3.6d, 3.2d, 2.8d, 2.4d, 2.0d, 1.6d, 1.2d, 0.8d, 0.5d, 0.3d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d};
    public static int Na = 28;
    public static double[] Oa = null;
    public final int A1;
    public final int A2;
    public final int A3;
    public final int A4;
    public final int A5;
    public final int A6;
    public final int A7;
    public int A8;
    public final int A9;
    public final int Aa;
    public final int B1;
    public final int B2;
    public final int B3;
    public final int B4;
    public final int B5;
    public final int B6;
    public final double B7;
    public AudioManager B8;
    public final int B9;
    public final int Ba;
    public final int C1;
    public final int C2;
    public final int C3;
    public final int C4;
    public final int C5;
    public final int C6;
    public final double C7;
    public boolean C8;
    public final int C9;
    public final int Ca;
    public final int D1;
    public final int D2;
    public final int D3;
    public final int D4;
    public final int D5;
    public final int D6;
    public final double D7;
    public final int D8;
    public final int D9;
    public final int Da;
    public final int E1;
    public final int E2;
    public final int E3;
    public final int E4;
    public final int E5;
    public final int E6;
    public final int E7;
    public int[] E8;
    public final int E9;
    public final int Ea;
    public final int F1;
    public final int F2;
    public final int F3;
    public final int F4;
    public final int F5;
    public final int F6;
    public final int F7;
    public int[] F8;
    public final int F9;
    public final int Fa;
    public final int G1;
    public final int G2;
    public final int G3;
    public final int G4;
    public final int G5;
    public final int G6;
    public final double G7;
    public int[] G8;
    public final int G9;
    public final int Ga;
    public final int H1;
    public final int H2;
    public final int H3;
    public final int H4;
    public final int H5;
    public final int H6;
    public final double H7;
    public int[] H8;
    public int H9;
    public final int Ha;
    public final boolean I0;
    public final int I1;
    public final int I2;
    public final int I3;
    public final int I4;
    public final int I5;
    public final int I6;
    public final int[] I7;
    public final int[] I8;
    public int I9;
    public final int Ia;
    public final String J0;
    public final int J1;
    public final int J2;
    public final int J3;
    public final int J4;
    public final int J5;
    public final int J6;
    public final int[] J7;
    public int[] J8;
    public int[][] J9;
    public final int Ja;
    public final int K0;
    public final int K1;
    public final int K2;
    public final int K3;
    public final int K4;
    public final int K5;
    public final int K6;
    public final int[] K7;
    public int[] K8;
    public final int[][] K9;
    public final int Ka;
    public final int L0;
    public final int L1;
    public final int L2;
    public final int L3;
    public final int L4;
    public final int L5;
    public final int L6;
    public final int[] L7;
    public int[] L8;
    public int[] L9;
    public final int M0;
    public final int M1;
    public final int M2;
    public final int M3;
    public final int M4;
    public final int M5;
    public final int M6;
    public int[] M7;
    public int[] M8;
    public boolean M9;
    public final int N0;
    public final int N1;
    public final int N2;
    public final int N3;
    public final int N4;
    public final int N5;
    public final int N6;
    public int[] N7;
    public final int N8;
    public boolean N9;
    public final int O0;
    public final int O1;
    public final int O2;
    public final int O3;
    public final int O4;
    public final int O5;
    public final int O6;
    public final int[] O7;
    public final int O8;
    public Runnable O9;
    public final int P0;
    public final int P1;
    public final int P2;
    public final int P3;
    public final int P4;
    public final int P5;
    public final int P6;
    public final int[] P7;
    public int P8;
    public Handler P9;
    public final int Q0;
    public final int Q1;
    public final int Q2;
    public final int Q3;
    public final int Q4;
    public final int Q5;
    public final int Q6;
    public int[] Q7;
    public final int Q8;
    public Runnable Q9;
    public final int R0;
    public final int R1;
    public final int R2;
    public final int R3;
    public final int R4;
    public final int R5;
    public final int R6;
    public final int R7;
    public final int R8;
    public int R9;
    public final int S0;
    public final int S1;
    public final int S2;
    public final int S3;
    public final int S4;
    public final int S5;
    public final int S6;
    public final int S7;
    public int[] S8;
    public int S9;
    public final int T0;
    public final int T1;
    public final int T2;
    public final int T3;
    public final int T4;
    public final int T5;
    public final int T6;
    public int[] T7;
    public int[] T8;
    public boolean T9;
    public final int U0;
    public final int U1;
    public final int U2;
    public final int U3;
    public final int U4;
    public final int U5;
    public final int U6;
    public final int U7;
    public int[] U8;
    public int U9;
    public final int V0;
    public final int V1;
    public final int V2;
    public final int V3;
    public final int V4;
    public final int V5;
    public final int V6;
    public int[] V7;
    public int[] V8;
    public double[] V9;
    public final int W0;
    public final int W1;
    public final int W2;
    public final int W3;
    public final int W4;
    public final int W5;
    public final int W6;
    public int[] W7;
    public int[] W8;
    public final int W9;
    public final int X0;
    public final int X1;
    public final int X2;
    public final int X3;
    public final int X4;
    public final int X5;
    public final int X6;
    public final int X7;
    public int[] X8;
    public final int X9;
    public final int Y0;
    public final int Y1;
    public final int Y2;
    public final int Y3;
    public final int Y4;
    public final int Y5;
    public final int Y6;
    public int[] Y7;
    public int[] Y8;
    public boolean Y9;
    public final int Z0;
    public final int Z1;
    public final int Z2;
    public final int Z3;
    public final int Z4;
    public final int Z5;
    public final int Z6;
    public int[] Z7;
    public int[] Z8;
    public int Z9;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public final int f15943a1;
    public final int a2;
    public final int a3;
    public final int a4;
    public final int a5;
    public final int a6;
    public final int a7;
    public final int a8;
    public int[] a9;
    public final int aa;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final int f15944b1;
    public final int b2;
    public final int b3;
    public final int b4;
    public final int b5;
    public final int b6;
    public final int b7;
    public int[] b8;
    public int[] b9;
    public final int ba;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public final int f15945c1;
    public final int c2;
    public final int c3;
    public final int c4;
    public final int c5;
    public final int c6;
    public final int c7;
    public int[] c8;
    public boolean c9;
    public final int ca;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public final int f15946d1;
    public final int d2;
    public final int d3;
    public final int d4;
    public final int d5;
    public final int d6;
    public final int d7;
    public int[] d8;
    public final int d9;
    public final int da;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public final int f15947e1;
    public final int e2;
    public final int e3;
    public final int e4;
    public final int e5;
    public final int e6;
    public final int e7;
    public int[] e8;
    public final int e9;
    public final int ea;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public final int f15948f1;
    public final int f2;
    public final int f3;
    public final int f4;
    public final int f5;
    public final int f6;
    public final int f7;
    public int[] f8;
    public final int f9;
    public final int fa;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public final int f15949g1;
    public final int g2;
    public final int g3;
    public final int g4;
    public final int g5;
    public final int g6;
    public final int g7;
    public int[] g8;
    public final int g9;
    public final int ga;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public final int f15950h1;
    public final int h2;
    public final int h3;
    public final int h4;
    public final int h5;
    public final int h6;
    public final int h7;
    public int[] h8;
    public final int h9;
    public final int ha;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final int f15951i1;
    public final int i2;
    public final int i3;
    public final int i4;
    public final int i5;
    public final int i6;
    public final int i7;
    public final int[] i8;
    public final int[] i9;
    public final int ia;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public final int f15952j1;
    public final int j2;
    public final int j3;
    public final int j4;
    public final int j5;
    public final int j6;
    public final int j7;
    public double[] j8;
    public int[] j9;
    public final int ja;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public final int f15953k1;
    public final int k2;
    public final int k3;
    public final int k4;
    public final int k5;
    public final int k6;
    public final int k7;
    public int[] k8;
    public int[] k9;
    public final int ka;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public final int f15954l1;
    public final int l2;
    public final int l3;
    public final int l4;
    public final int l5;
    public final int l6;
    public final int l7;
    public int[] l8;
    public int[] l9;
    public final int la;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public final int f15955m1;
    public final int m2;
    public final int m3;
    public final int m4;
    public final int m5;
    public final int m6;
    public final int m7;
    public double m8;
    public int[] m9;
    public final int ma;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public final int f15956n1;
    public final int n2;
    public final int n3;
    public final int n4;
    public final int n5;
    public final int n6;
    public final int n7;
    public int[] n8;
    public int n9;
    public final int na;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public final int f15957o1;
    public final int o2;
    public final int o3;
    public final int o4;
    public final int o5;
    public final int o6;
    public final int o7;
    public final int[] o8;
    public int o9;
    public final int oa;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public final int f15958p1;
    public final int p2;
    public final int p3;
    public final int p4;
    public final int p5;
    public final int p6;
    public final int p7;
    public final int[] p8;
    public boolean p9;
    public final int pa;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public final int f15959q1;
    public final int q2;
    public final int q3;
    public final int q4;
    public final int q5;
    public final int q6;
    public final int q7;
    public final int[] q8;
    public final int q9;
    public final int qa;
    public final int r1;
    public final int r2;
    public final int r3;
    public final int r4;
    public final int r5;
    public final int r6;
    public final int r7;
    public final int[] r8;
    public final int r9;
    public final int ra;
    public final int s1;
    public final int s2;
    public final int s3;
    public final int s4;
    public final int s5;
    public final int s6;
    public final int s7;
    public final int[] s8;
    public final int s9;
    public final int sa;
    public final int t1;
    public final int t2;
    public final int t3;
    public final int t4;
    public final int t5;
    public final int t6;
    public final int t7;
    public final int[] t8;
    public final int t9;
    public final int ta;
    public final int u1;
    public final int u2;
    public final int u3;
    public final int u4;
    public final int u5;
    public final int u6;
    public final int u7;
    public final int[] u8;
    public final int u9;
    public final int ua;
    public final int v1;
    public final int v2;
    public final int v3;
    public final int v4;
    public final int v5;
    public final int v6;
    public final int v7;
    public final int[] v8;
    public final int v9;
    public final int va;
    public final int w1;
    public final int w2;
    public final int w3;
    public final int w4;
    public final int w5;
    public final int w6;
    public final int w7;
    public n w8;
    public final int w9;
    public final int wa;
    public final int x1;
    public final int x2;
    public final int x3;
    public final int x4;
    public final int x5;
    public final int x6;
    public final int x7;
    public int x8;
    public final int x9;
    public m xa;
    public final int y1;
    public final int y2;
    public final int y3;
    public final int y4;
    public final int y5;
    public final int y6;
    public final int y7;
    public int y8;
    public final int y9;
    public final int ya;
    public final int z1;
    public final int z2;
    public final int z3;
    public final int z4;
    public final int z5;
    public final int z6;
    public final int z7;
    public int z8;
    public final int z9;
    public final int za;

    public enum CHANNEL {
        IN1(0),
        IN2(1),
        IN3(2),
        IN4(3),
        IN5(4);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15966a;

        CHANNEL(int i2) {
            this.f15966a = i2;
        }
    }

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f15967a = new int[9];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f15968b;

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i2 = 0;
            while (true) {
                this.f15968b = i2;
                int i3 = this.f15968b;
                if (i3 >= 9) {
                    return;
                } else {
                    i2 = i3 + 1;
                }
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7739CH8.this.P9.postDelayed(this, TimedRemoteCaller.DEFAULT_CALL_TIMEOUT_MILLIS);
        }
    }

    public class c {
        public c() {
        }

        public int a(double d2) {
            return (int) C7739CH8.this.xa.a(d2, 0);
        }

        public int b(int i2) {
            int i3 = 1;
            if (i2 != 0) {
                i3 = i2 == 1 ? 2 : 4;
            }
            return i3 << 28;
        }

        public int c(int i2) {
            return (i2 == 0 ? 0 : 1) << 28;
        }

        public int[] d(int i2) {
            switch (i2) {
                case 0:
                    return new int[]{2095603200, 51880192, 2095603200, 51880192, -2141913088, 1447891712, 2144600064, 1533943552, 3932160, 1093136128, -2139095040, 917627392, 2143158272, 1670071552, 4980736, 683046144, -2136276992, 267260672, 2141716480, 1386799104, 5570560, 1207372032, -2143009792, 2147036160};
                case 1:
                    return new int[]{2070138112, 77345280, 2070138112, 77345280, -2139095040, 917627392, 2143158272, 1670071552, 5898240, 1512244992, -2134900736, 970830080, 2140995584, 1088161280, 7471104, 783534336, -2130706432, 754332160, 2138767360, 1713036544, 8388608, 377166080, -2143009792, 2147036160};
                case 2:
                    return new int[]{2020145920, 127337472, 2020145920, 127337472, -2133524480, 1644432640, 2140274688, 685000960, 9830400, 2096100352, -2126512128, 268663040, 2136539136, 1400174592, 12451840, 504016128, -2119565312, 294145536, 2132738048, 1666256640, 13959168, 147072768, -2143009792, 2147036160};
                case 3:
                    return new int[]{1959386624, 188096768, 1959386624, 188096768, -2126512128, 268663040, 2136539136, 1400174592, 14811136, 202648576, -2116091904, 27811840, R.drawable.ic_launcher, 829891328, 18612224, 1404410880, -2105737216, 263642624, 2124939264, 906406400, 20840448, 1205564416, -2143009792, 2147036160};
                case 4:
                    return new int[]{1900512000, 246971392, 1900512000, 246971392, -2119565312, 294145536, 2132738048, 1666256640, 19660800, 2077124096, -2105737216, 263642624, 2124939264, 906406400, 24772608, 1311930624, -2092040192, 1572332544, 2116812800, 664103936, 27721728, 786172160, -2143009792, 2147036160};
                case 5:
                    return new int[]{1843480576, 304002816, 1843480576, 304002816, -2112684032, 1723317760, 2128871424, 1497045760, 24576000, 1278797824, -2095448064, 984336384, 2118844416, 1676674304, 30932992, 231438592, -2078408704, 2092014336, 2108358656, 1051539456, 34537472, 1046025216, -2143009792, 2147036160};
                case 6:
                    return new int[]{1788249600, 359233792, 1788249600, 359233792, -2105737216, 263642624, 2124939264, 906406400, 29425664, 2104354048, -2085158912, 50551040, 2112618496, 1040488960, 37027840, 315258112, -2064842752, 1841844224, 2099642368, 34413312, 41287680, 1994708736, -2143009792, 2147036160};
                case 7:
                    return new int[]{1683020544, 464462848, 1683020544, 464462848, -2092040192, 1572332544, 2116812800, 664103936, 39190528, 44017408, -2064842752, 1841844224, 2099642368, 34413312, 49086464, 1847595776, -2037972992, 1255434496, 2081226752, 686481152, 54722560, 1701646592, -2143009792, 2147036160};
                default:
                    return null;
            }
        }
    }

    public class d {
        public d() {
        }
    }

    public class e {
        public e() {
        }

        public int a(double d2) {
            double dPow;
            if (d2 <= -145.0d) {
                dPow = 0.0d;
            } else {
                if (d2 > 12.0d) {
                    d2 = 12.0d;
                }
                dPow = Math.pow(10.0d, d2 / 20.0d);
            }
            return (int) C7739CH8.this.xa.a(dPow, 2);
        }
    }

    public class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f15974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f15975b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f15976c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public double f15977d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f15978e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double f15979f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public double f15980g;

        public f() {
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0184  */
        /* JADX WARN: Code duplicated, block: B:19:0x01c2  */
        public int[] a(int i2, int i3, int i4, double d2, double d3, int i5) {
            f fVar;
            double d4;
            double d5;
            double d6;
            double d7;
            double d8;
            double d9;
            double d10;
            b(i3, i4, d2, d3);
            double d11 = 0.0d;
            double d12 = 1.0d;
            if (i3 != 0) {
                if (i3 == 1) {
                    fVar = this;
                    d4 = 2.0d;
                    double d13 = fVar.f15978e;
                    d5 = d13 + 1.0d;
                    double d14 = fVar.f15976c;
                    d6 = ((1.0d - d14) / 2.0d) / d5;
                    d7 = (1.0d - d14) / d5;
                    d8 = (-(1.0d - d13)) / d5;
                    d9 = (d14 * 2.0d) / d5;
                    d10 = 1.0d - d14;
                } else if (i3 == 2) {
                    fVar = this;
                    double d15 = fVar.f15978e;
                    double d16 = fVar.f15979f;
                    double d17 = (d15 / d16) + 1.0d;
                    double d18 = fVar.f15976c;
                    double d19 = (d18 * (-2.0d)) / d17;
                    d9 = (d18 * 2.0d) / d17;
                    d11 = (1.0d - (d15 * d16)) / d17;
                    d7 = d19;
                    d12 = ((d15 * d16) + 1.0d) / d17;
                    d8 = (-(1.0d - (d15 / d16))) / d17;
                } else if (i3 == 3) {
                    fVar = this;
                    double dSqrt = Math.sqrt(fVar.f15979f / d2);
                    fVar.f15980g = dSqrt;
                    double d20 = fVar.f15979f;
                    double d21 = fVar.f15976c;
                    double d22 = fVar.f15975b;
                    double d23 = ((d20 + 1.0d) - ((d20 - 1.0d) * d21)) + (dSqrt * d22);
                    double d24 = ((((d20 + 1.0d) + ((d20 - 1.0d) * d21)) - (dSqrt * d22)) * d20) / d23;
                    double d25 = (((-2.0d) * d20) * ((d20 - 1.0d) + ((d20 + 1.0d) * d21))) / d23;
                    double d26 = (-(((d20 + 1.0d) - ((d20 - 1.0d) * d21)) - (dSqrt * d22))) / d23;
                    double d27 = (-(((d20 - 1.0d) - ((d20 + 1.0d) * d21)) * 2.0d)) / d23;
                    d12 = (d20 * (((d20 + 1.0d) + ((d20 - 1.0d) * d21)) + (dSqrt * d22))) / d23;
                    d8 = d26;
                    d7 = d25;
                    d9 = d27;
                    d11 = d24;
                } else if (i3 != 4) {
                    d8 = 0.0d;
                    d9 = 0.0d;
                    fVar = this;
                    d7 = 0.0d;
                } else {
                    double dSqrt2 = Math.sqrt(this.f15979f / d2);
                    this.f15980g = dSqrt2;
                    double d28 = this.f15979f;
                    double d29 = this.f15976c;
                    double d30 = this.f15975b;
                    double d31 = d28 + 1.0d + ((d28 - 1.0d) * d29) + (dSqrt2 * d30);
                    double d32 = ((((d28 + 1.0d) - ((d28 - 1.0d) * d29)) - (dSqrt2 * d30)) * d28) / d31;
                    double d33 = ((2.0d * d28) * ((d28 - 1.0d) - ((d28 + 1.0d) * d29))) / d31;
                    double d34 = (-(((d28 + 1.0d) + ((d28 - 1.0d) * d29)) - (dSqrt2 * d30))) / d31;
                    double d35 = (-(((d28 - 1.0d) + ((d28 + 1.0d) * d29)) * (-2.0d))) / d31;
                    double d36 = (d28 * (((d28 + 1.0d) - ((d28 - 1.0d) * d29)) + (dSqrt2 * d30))) / d31;
                    d11 = d32;
                    fVar = this;
                    d8 = d34;
                    d7 = d33;
                    d9 = d35;
                    d12 = d36;
                }
                if (i2 == 0) {
                    return new int[]{(int) C7739CH8.this.xa.a(d11, i5), (int) C7739CH8.this.xa.a(d7, i5), (int) C7739CH8.this.xa.a(d8, i5), (int) C7739CH8.this.xa.a(d9, i5), (int) C7739CH8.this.xa.a(d12, i5)};
                }
                double d37 = d12;
                return new int[]{(int) C7739CH8.this.xa.b(d11, i5), (int) C7739CH8.this.xa.c(d11, i5), (int) C7739CH8.this.xa.b(d7, i5), (int) C7739CH8.this.xa.c(d7, i5), (int) C7739CH8.this.xa.b(d8, i5), (int) C7739CH8.this.xa.c(d8, i5), (int) C7739CH8.this.xa.b(d9, i5), (int) C7739CH8.this.xa.c(d9, i5), (int) C7739CH8.this.xa.b(d37, i5), (int) C7739CH8.this.xa.c(d37, i5)};
            }
            fVar = this;
            d4 = 2.0d;
            double d38 = fVar.f15978e;
            d5 = d38 + 1.0d;
            double d39 = fVar.f15976c;
            d6 = ((d39 + 1.0d) / 2.0d) / d5;
            d7 = (-(d39 + 1.0d)) / d5;
            d8 = (-(1.0d - d38)) / d5;
            d9 = (d39 * 2.0d) / d5;
            d10 = d39 + 1.0d;
            d12 = (d10 / d4) / d5;
            d11 = d6;
            if (i2 == 0) {
                return new int[]{(int) C7739CH8.this.xa.a(d11, i5), (int) C7739CH8.this.xa.a(d7, i5), (int) C7739CH8.this.xa.a(d8, i5), (int) C7739CH8.this.xa.a(d9, i5), (int) C7739CH8.this.xa.a(d12, i5)};
            }
            double d310 = d12;
            return new int[]{(int) C7739CH8.this.xa.b(d11, i5), (int) C7739CH8.this.xa.c(d11, i5), (int) C7739CH8.this.xa.b(d7, i5), (int) C7739CH8.this.xa.c(d7, i5), (int) C7739CH8.this.xa.b(d8, i5), (int) C7739CH8.this.xa.c(d8, i5), (int) C7739CH8.this.xa.b(d9, i5), (int) C7739CH8.this.xa.c(d9, i5), (int) C7739CH8.this.xa.b(d310, i5), (int) C7739CH8.this.xa.c(d310, i5)};
        }

        public void b(int i2, int i3, double d2, double d3) {
            double d4 = (((double) i3) * 6.283185307179586d) / 96000.0d;
            this.f15974a = d4;
            this.f15975b = Math.sin(d4);
            this.f15976c = Math.cos(this.f15974a);
            this.f15978e = this.f15975b / (d2 * 2.0d);
            if (i2 == 2 || i2 == 3 || i2 == 4) {
                this.f15979f = Math.pow(10.0d, d3 / 40.0d);
            } else {
                this.f15979f = Math.sqrt(Math.pow(10.0d, d3 / 20.0d));
            }
        }

        public void c(int i2, int i3, double d2, double d3) {
            double d4 = (((double) i3) * 6.283185307179586d) / 96000.0d;
            this.f15974a = d4;
            this.f15975b = Math.sin(d4);
            this.f15976c = Math.cos(this.f15974a);
            this.f15977d = Math.tan(this.f15974a / 2.0d);
            this.f15978e = this.f15975b / (d2 * 2.0d);
            if (i2 == 2 || i2 == 3 || i2 == 4 || (i2 >= 5 && i2 <= 20)) {
                this.f15979f = Math.pow(10.0d, d3 / 40.0d);
            } else {
                this.f15979f = Math.sqrt(Math.pow(10.0d, d3 / 20.0d));
            }
        }

        /* JADX WARN: Code duplicated, block: B:56:0x0242 A[PHI: r15
          0x0242: PHI (r15v1 double) = (r15v0 double), (r15v3 double), (r15v4 double), (r15v5 double) binds: [B:55:0x0240, B:51:0x022a, B:46:0x0207, B:42:0x01eb] A[DONT_GENERATE, DONT_INLINE]] */
        public int[] d(int i2, int i3, int i4, int i5, double d2, double d3, int i6) {
            double d4;
            double dPow;
            double d5;
            double d6;
            double dPow2;
            double dPow3;
            double d7;
            double d8;
            double d9;
            double d10;
            double dPow4;
            c(i3, i5, 0.70711d, 10.0d);
            if (i3 == 5) {
                d4 = 1.0d;
                if (i4 != 0) {
                    dPow = d4;
                    dPow3 = 0.0d;
                    d5 = 0.0d;
                    d6 = 0.0d;
                    dPow2 = 0.0d;
                } else {
                    double d11 = this.f15976c / (this.f15975b + 1.0d);
                    dPow = (1.0d - d11) / 2.0d;
                    d5 = dPow;
                    d6 = 0.0d;
                    dPow2 = d11;
                    dPow3 = 0.0d;
                }
            } else if (i3 == 6) {
                d4 = 1.0d;
                if (i4 != 0) {
                    dPow = d4;
                    dPow3 = 0.0d;
                    d5 = 0.0d;
                    d6 = 0.0d;
                    dPow2 = 0.0d;
                } else {
                    dPow2 = (1.0d - this.f15975b) / this.f15976c;
                    double d12 = (dPow2 + 1.0d) / 2.0d;
                    dPow = d12;
                    d5 = -d12;
                    dPow3 = 0.0d;
                    d6 = 0.0d;
                }
            } else if (i3 == 7) {
                d4 = 1.0d;
                if (i4 == 0) {
                    double d13 = this.f15978e;
                    d7 = d13 + 1.0d;
                    double d14 = this.f15976c;
                    d8 = ((1.0d - d14) / 2.0d) / d7;
                    d5 = (1.0d - d14) / d7;
                    dPow3 = (-(1.0d - d13)) / d7;
                    d9 = (d14 * 2.0d) / d7;
                    d10 = 1.0d - d14;
                    d6 = d8;
                    dPow = (d10 / 2.0d) / d7;
                    dPow2 = d9;
                }
                dPow = d4;
                dPow3 = 0.0d;
                d5 = 0.0d;
                d6 = 0.0d;
                dPow2 = 0.0d;
            } else if (i3 == 8) {
                d4 = 1.0d;
                if (i4 == 0) {
                    double d15 = this.f15978e;
                    d7 = d15 + 1.0d;
                    double d16 = this.f15976c;
                    d8 = ((d16 + 1.0d) / 2.0d) / d7;
                    d5 = (-(d16 + 1.0d)) / d7;
                    dPow3 = (-(1.0d - d15)) / d7;
                    d9 = (d16 * 2.0d) / d7;
                    d10 = d16 + 1.0d;
                    d6 = d8;
                    dPow = (d10 / 2.0d) / d7;
                    dPow2 = d9;
                }
                dPow = d4;
                dPow3 = 0.0d;
                d5 = 0.0d;
                d6 = 0.0d;
                dPow2 = 0.0d;
            } else if (i3 == 11) {
                if (i4 <= 1) {
                    double d17 = (((double) ((i4 * 2) + 1)) * 3.141592653589793d) / 8.0d;
                    double dCos = Math.cos(d17) * 2.0d;
                    double d18 = this.f15977d;
                    double dPow5 = (dCos * d18) + 1.0d + Math.pow(d18, 2.0d);
                    double dPow6 = Math.pow(this.f15977d, 2.0d) / dPow5;
                    double dCos2 = Math.cos(d17) * 2.0d;
                    double d19 = this.f15977d;
                    dPow3 = (((dCos2 * d19) - 1.0d) - Math.pow(d19, 2.0d)) / dPow5;
                    dPow4 = ((1.0d - Math.pow(this.f15977d, 2.0d)) * 2.0d) / dPow5;
                    dPow = dPow6;
                    d5 = dPow6 * 2.0d;
                    dPow2 = dPow4;
                    d6 = dPow;
                }
                dPow3 = 0.0d;
                dPow = 1.0d;
                d5 = 0.0d;
                d6 = 0.0d;
                dPow2 = 0.0d;
            } else if (i3 != 12) {
                if (i3 != 15) {
                    if (i3 != 16) {
                        if (i3 == 19) {
                            double d20 = (((double) ((i4 * 2) + 1)) * 3.141592653589793d) / 16.0d;
                            double dCos3 = Math.cos(d20) * 2.0d;
                            double d21 = this.f15977d;
                            double dPow7 = (dCos3 * d21) + 1.0d + Math.pow(d21, 2.0d);
                            double dPow8 = Math.pow(this.f15977d, 2.0d) / dPow7;
                            double dCos4 = Math.cos(d20) * 2.0d;
                            double d22 = this.f15977d;
                            dPow3 = (((dCos4 * d22) - 1.0d) - Math.pow(d22, 2.0d)) / dPow7;
                            dPow = dPow8;
                            dPow2 = ((1.0d - Math.pow(this.f15977d, 2.0d)) * 2.0d) / dPow7;
                            d6 = dPow;
                            d5 = dPow8 * 2.0d;
                        } else if (i3 == 20) {
                            double d23 = (((double) ((i4 * 2) + 1)) * 3.141592653589793d) / 16.0d;
                            double dCos5 = Math.cos(d23) * 2.0d;
                            double d24 = this.f15977d;
                            double dPow9 = (dCos5 * d24) + 1.0d + Math.pow(d24, 2.0d);
                            double d25 = 1.0d / dPow9;
                            double dCos6 = Math.cos(d23) * 2.0d;
                            double d26 = this.f15977d;
                            double dPow10 = (((dCos6 * d26) - 1.0d) - Math.pow(d26, 2.0d)) / dPow9;
                            dPow = d25;
                            dPow2 = ((1.0d - Math.pow(this.f15977d, 2.0d)) * 2.0d) / dPow9;
                            d5 = d25 * (-2.0d);
                            d6 = dPow;
                            dPow3 = dPow10;
                        }
                    } else if (i4 <= 2) {
                        double d27 = (((double) ((i4 * 2) + 1)) * 3.141592653589793d) / 12.0d;
                        double dCos7 = Math.cos(d27) * 2.0d;
                        double d28 = this.f15977d;
                        double dPow11 = (dCos7 * d28) + 1.0d + Math.pow(d28, 2.0d);
                        double d29 = 1.0d / dPow11;
                        d5 = d29 * (-2.0d);
                        double dCos8 = Math.cos(d27) * 2.0d;
                        double d30 = this.f15977d;
                        dPow3 = (((dCos8 * d30) - 1.0d) - Math.pow(d30, 2.0d)) / dPow11;
                        dPow4 = ((1.0d - Math.pow(this.f15977d, 2.0d)) * 2.0d) / dPow11;
                        dPow = d29;
                        dPow2 = dPow4;
                        d6 = dPow;
                    }
                } else if (i4 <= 2) {
                    double d31 = (((double) ((i4 * 2) + 1)) * 3.141592653589793d) / 12.0d;
                    double dCos9 = Math.cos(d31) * 2.0d;
                    double d32 = this.f15977d;
                    double dPow12 = (dCos9 * d32) + 1.0d + Math.pow(d32, 2.0d);
                    dPow = Math.pow(this.f15977d, 2.0d) / dPow12;
                    d5 = dPow * 2.0d;
                    double dCos10 = Math.cos(d31) * 2.0d;
                    double d33 = this.f15977d;
                    double dPow13 = (((dCos10 * d33) - 1.0d) - Math.pow(d33, 2.0d)) / dPow12;
                    dPow2 = ((1.0d - Math.pow(this.f15977d, 2.0d)) * 2.0d) / dPow12;
                    dPow3 = dPow13;
                    d6 = dPow;
                }
                dPow = 1.0d;
                dPow3 = 0.0d;
                d5 = 0.0d;
                d6 = 0.0d;
                dPow2 = 0.0d;
            } else if (i4 > 1) {
                dPow3 = 0.0d;
                dPow = 1.0d;
                d5 = 0.0d;
                d6 = 0.0d;
                dPow2 = 0.0d;
            } else {
                double d34 = (((double) ((i4 * 2) + 1)) * 3.141592653589793d) / 8.0d;
                double dCos11 = Math.cos(d34) * 2.0d;
                double d35 = this.f15977d;
                double dPow14 = (dCos11 * d35) + 1.0d + Math.pow(d35, 2.0d);
                d6 = 1.0d / dPow14;
                double dCos12 = Math.cos(d34) * 2.0d;
                double d36 = this.f15977d;
                dPow3 = (((dCos12 * d36) - 1.0d) - Math.pow(d36, 2.0d)) / dPow14;
                dPow2 = ((1.0d - Math.pow(this.f15977d, 2.0d)) * 2.0d) / dPow14;
                d5 = d6 * (-2.0d);
                dPow = d6;
            }
            if (i2 == 0) {
                return new int[]{(int) C7739CH8.this.xa.a(d6, i6), (int) C7739CH8.this.xa.a(d5, i6), (int) C7739CH8.this.xa.a(dPow3, i6), (int) C7739CH8.this.xa.a(dPow2, i6), (int) C7739CH8.this.xa.a(dPow, i6)};
            }
            double d37 = dPow;
            return new int[]{(int) C7739CH8.this.xa.b(d6, i6), (int) C7739CH8.this.xa.c(d6, i6), (int) C7739CH8.this.xa.b(d5, i6), (int) C7739CH8.this.xa.c(d5, i6), (int) C7739CH8.this.xa.b(dPow3, i6), (int) C7739CH8.this.xa.c(dPow3, i6), (int) C7739CH8.this.xa.b(dPow2, i6), (int) C7739CH8.this.xa.c(dPow2, i6), (int) C7739CH8.this.xa.b(d37, i6), (int) C7739CH8.this.xa.c(d37, i6)};
        }
    }

    public class g {
        public g() {
        }

        public int a(double d2, int i2) {
            double dPow;
            if (d2 <= -145.0d) {
                dPow = 0.0d;
            } else {
                if (d2 > 12.0d) {
                    d2 = 12.0d;
                }
                dPow = Math.pow(10.0d, d2 / 20.0d);
            }
            if (i2 != 0) {
                dPow = -dPow;
            }
            return (int) C7739CH8.this.xa.a(dPow, 2);
        }
    }

    public class h {
        public h() {
        }

        public int a(int i2) {
            if (i2 == 0) {
                return -145;
            }
            return (int) (Math.log10(((double) i2) / Math.pow(2.0d, 23.0d)) * 20.0d);
        }
    }

    public class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final double f15984a = 0.0d;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final double f15985b = -145.0d;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public double f15986c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public double f15987d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public double f15988e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public double f15989f;

        public i() {
        }

        public int[] a(int i2, int i3, double d2, int i4) {
            double d3;
            double d4;
            double d5;
            double d6;
            double d7;
            double d8;
            double d9;
            h(i2, i3, d2);
            double d10 = 0.0d;
            if (i2 != 0) {
                if (i2 != 1) {
                    d4 = 0.0d;
                    d8 = 0.0d;
                    d7 = 1.0d;
                    d9 = 0.0d;
                } else {
                    double d11 = this.f15989f;
                    double d12 = d11 + 1.0d;
                    double d13 = this.f15988e;
                    d3 = ((1.0d - d13) / 2.0d) / d12;
                    double d14 = (1.0d - d13) / d12;
                    d5 = (-(1.0d - d11)) / d12;
                    d6 = (d13 * 2.0d) / d12;
                    d7 = ((1.0d - d13) / 2.0d) / d12;
                    d4 = d14;
                }
                return new int[]{(int) C7739CH8.this.xa.a(d10, i4), (int) C7739CH8.this.xa.a(d4, i4), (int) C7739CH8.this.xa.a(d9, i4), (int) C7739CH8.this.xa.a(d8, i4), (int) C7739CH8.this.xa.a(d7, i4)};
            }
            double d15 = this.f15989f;
            double d16 = d15 + 1.0d;
            double d17 = this.f15988e;
            d3 = ((d17 + 1.0d) / 2.0d) / d16;
            d4 = (-(d17 + 1.0d)) / d16;
            d5 = (-(1.0d - d15)) / d16;
            d6 = (d17 * 2.0d) / d16;
            d7 = ((d17 + 1.0d) / 2.0d) / d16;
            d8 = d6;
            d9 = d5;
            d10 = d3;
            return new int[]{(int) C7739CH8.this.xa.a(d10, i4), (int) C7739CH8.this.xa.a(d4, i4), (int) C7739CH8.this.xa.a(d9, i4), (int) C7739CH8.this.xa.a(d8, i4), (int) C7739CH8.this.xa.a(d7, i4)};
        }

        public int b(double d2) {
            return (int) C7739CH8.this.xa.a(d2 <= -145.0d ? 0.0d : Math.pow(10.0d, d2 / 20.0d), 2);
        }

        public int c(double d2) {
            return (int) C7739CH8.this.xa.a(d2 <= -145.0d ? 0.0d : Math.pow(10.0d, d2 / 20.0d), 2);
        }

        public int d(double d2) {
            return (int) C7739CH8.this.xa.a(d2 <= -145.0d ? 0.0d : Math.pow(10.0d, d2 / 20.0d), 2);
        }

        public int e(double d2) {
            return (int) C7739CH8.this.xa.a(d2, 1);
        }

        public int f(double d2) {
            return (int) C7739CH8.this.xa.a(1.0d - d2, 1);
        }

        public int g(double d2) {
            return (int) C7739CH8.this.xa.a(d2 <= -145.0d ? 0.0d : Math.pow(10.0d, d2 / 20.0d), 2);
        }

        public void h(int i2, int i3, double d2) {
            double d3 = (((double) i3) * 6.283185307179586d) / 96000.0d;
            this.f15986c = d3;
            this.f15987d = Math.sin(d3);
            this.f15988e = Math.cos(this.f15986c);
            this.f15989f = this.f15987d / (d2 * 2.0d);
        }
    }

    public class j {
        public j() {
        }

        public int[] a(int i2) {
            int i3;
            int i4;
            int[] iArr = new int[2];
            if (i2 == 0) {
                i4 = 1;
                i3 = 0;
            } else {
                i3 = 1;
                i4 = 0;
            }
            iArr[0] = (int) C7739CH8.this.xa.a(i4, 2);
            iArr[1] = (int) C7739CH8.this.xa.a(i3, 2);
            return iArr;
        }

        public int[] b(int i2) {
            int i3;
            int i4;
            int i5;
            int[] iArr = new int[3];
            if (i2 == 0) {
                i4 = 1;
                i5 = 0;
                i3 = 0;
            } else if (i2 == 1) {
                i5 = 1;
                i4 = 0;
                i3 = 0;
            } else {
                i3 = 1;
                i4 = 0;
                i5 = 0;
            }
            iArr[0] = (int) C7739CH8.this.xa.a(i4, 2);
            iArr[1] = (int) C7739CH8.this.xa.a(i5, 2);
            iArr[2] = (int) C7739CH8.this.xa.a(i3, 2);
            return iArr;
        }
    }

    public class k {
        public k() {
        }

        public int a(double d2, int i2) {
            double dPow;
            if (d2 <= -145.0d) {
                dPow = 0.0d;
            } else {
                if (d2 > 12.0d) {
                    d2 = 12.0d;
                }
                dPow = Math.pow(10.0d, d2 / 20.0d);
            }
            if (i2 != 0) {
                dPow = -dPow;
            }
            return (int) C7739CH8.this.xa.a(dPow, 2);
        }
    }

    public class l {
        public l() {
        }

        public int a(double d2, int i2) {
            double dPow;
            if (d2 <= -145.0d) {
                dPow = 0.0d;
            } else {
                if (d2 > 12.0d) {
                    d2 = 12.0d;
                }
                dPow = Math.pow(10.0d, d2 / 20.0d);
            }
            if (i2 != 0) {
                dPow = -dPow;
            }
            return (int) C7739CH8.this.xa.a(dPow, 2);
        }
    }

    public class m {
        public m() {
        }

        public long a(double d2, int i2) {
            return (long) d(e((Math.pow(2.0d, 31 - i2) * d2) + (d2 < 0.0d ? -0.5d : 0.5d), Math.pow(2.0d, 31.0d) - 1.0d), -Math.pow(2.0d, 31.0d));
        }

        public long b(double d2, int i2) {
            return (long) d(e(Math.floor(d2 * Math.pow(2.0d, 31 - i2)), Math.pow(2.0d, 31.0d) - 1.0d), -Math.pow(2.0d, 31.0d));
        }

        public long c(double d2, int i2) {
            return a((Math.pow(2.0d, 31 - i2) * d2) - b(d2, i2), 0);
        }

        public double d(double d2, double d3) {
            return Math.max(d2, d3);
        }

        public double e(double d2, double d3) {
            return Math.min(d2, d3);
        }
    }

    public C7739CH8(n nVar) {
        super(36, 3);
        this.I0 = false;
        this.J0 = "C7739CH8";
        this.K0 = 0;
        this.L0 = 1;
        this.M0 = 2;
        this.N0 = 3;
        this.O0 = 4;
        this.P0 = 5;
        this.Q0 = 6;
        this.R0 = 7;
        this.S0 = 8;
        this.T0 = 9;
        this.U0 = 10;
        this.V0 = 11;
        this.W0 = 12;
        this.X0 = 13;
        this.Y0 = 14;
        this.Z0 = 15;
        this.f15943a1 = 16;
        this.f15944b1 = 17;
        this.f15945c1 = 18;
        this.f15946d1 = 19;
        this.f15947e1 = 20;
        this.f15948f1 = 21;
        this.f15949g1 = 22;
        this.f15950h1 = 23;
        this.f15951i1 = 24;
        this.f15952j1 = 25;
        this.f15953k1 = 26;
        this.f15954l1 = 27;
        this.f15955m1 = 28;
        this.f15956n1 = 29;
        this.f15957o1 = 34;
        this.f15958p1 = 39;
        this.f15959q1 = 40;
        this.r1 = 41;
        this.s1 = 0;
        this.t1 = 42;
        this.u1 = 0;
        this.v1 = 41;
        this.w1 = 42;
        this.x1 = 43;
        this.y1 = 53;
        this.z1 = 54;
        this.A1 = 64;
        this.B1 = 65;
        this.C1 = 66;
        this.D1 = 67;
        this.E1 = 68;
        this.F1 = 69;
        this.G1 = 70;
        this.H1 = 71;
        this.I1 = 72;
        this.J1 = 73;
        this.K1 = 74;
        this.L1 = 0;
        this.M1 = 1;
        this.N1 = 2;
        this.O1 = 3;
        this.P1 = 4;
        this.Q1 = 5;
        this.R1 = 6;
        this.S1 = 75;
        this.T1 = 76;
        this.U1 = 77;
        this.V1 = 78;
        this.W1 = 79;
        this.X1 = 80;
        this.Y1 = 7;
        this.Z1 = 8;
        this.a2 = 9;
        this.b2 = 10;
        this.c2 = 11;
        this.d2 = 12;
        this.e2 = 13;
        this.f2 = 81;
        this.g2 = 82;
        this.h2 = 83;
        this.i2 = 84;
        this.j2 = 85;
        this.k2 = 86;
        this.l2 = 96;
        this.m2 = 106;
        this.n2 = 116;
        this.o2 = 126;
        this.p2 = 136;
        this.q2 = 146;
        this.r2 = 156;
        this.s2 = 166;
        this.t2 = 176;
        this.u2 = 186;
        this.v2 = 196;
        this.w2 = 206;
        this.x2 = 216;
        this.y2 = 226;
        this.z2 = 236;
        this.A2 = i.a.Theme_preferencePanelStyle;
        this.B2 = 256;
        this.C2 = 261;
        this.D2 = 266;
        this.E2 = 271;
        this.F2 = BluetoothClass.Device.COMPUTER_PALM_SIZE_PC_PDA;
        this.G2 = 281;
        this.H2 = 286;
        this.I2 = 291;
        this.J2 = 296;
        this.K2 = TextTrackRegion.SCROLL_VALUE_SCROLL_UP;
        this.L2 = 306;
        this.M2 = 311;
        this.N2 = 316;
        this.O2 = 321;
        this.P2 = 326;
        this.Q2 = 331;
        this.R2 = 336;
        this.S2 = 341;
        this.T2 = 346;
        this.U2 = 351;
        this.V2 = 352;
        this.W2 = 353;
        this.X2 = 354;
        this.Y2 = 355;
        this.Z2 = 356;
        this.a3 = 14;
        this.b3 = MediaProperties.HEIGHT_360;
        this.c3 = 162;
        this.d3 = 356;
        this.e3 = 358;
        this.f3 = 359;
        this.g3 = 456;
        this.h3 = 476;
        this.i3 = 306;
        this.j3 = 0;
        this.k3 = 26;
        this.l3 = 53;
        this.m3 = 54;
        this.n3 = 68;
        this.o3 = 69;
        this.p3 = 70;
        this.q3 = 72;
        this.r3 = 86;
        this.s3 = 87;
        this.t3 = 88;
        this.u3 = 102;
        this.v3 = 103;
        this.w3 = 104;
        this.x3 = 106;
        this.y3 = 130;
        this.z3 = 154;
        this.A3 = 180;
        this.B3 = 181;
        this.C3 = 182;
        this.D3 = 203;
        this.E3 = 204;
        this.F3 = 205;
        this.G3 = 206;
        this.H3 = 305;
        this.I3 = 306;
        this.J3 = 0;
        this.K3 = 176;
        this.L3 = 16;
        this.M3 = 306;
        this.N3 = 307;
        this.O3 = 308;
        this.P3 = 309;
        this.Q3 = 310;
        this.R3 = 315;
        this.S3 = 316;
        this.T3 = 317;
        this.U3 = 322;
        this.V3 = 327;
        this.W3 = 332;
        this.X3 = 337;
        this.Y3 = 342;
        this.Z3 = 347;
        this.a4 = 352;
        this.b4 = 357;
        this.c4 = 358;
        this.d4 = 359;
        this.e4 = 0;
        this.f4 = 1;
        this.g4 = MediaProperties.HEIGHT_360;
        this.h4 = 361;
        this.i4 = 366;
        this.j4 = 371;
        this.k4 = 376;
        this.l4 = 381;
        this.m4 = 386;
        this.n4 = 391;
        this.o4 = 396;
        this.p4 = 401;
        this.q4 = 402;
        this.r4 = 403;
        this.s4 = 2;
        this.t4 = 3;
        this.u4 = UrlQuerySanitizer.IllegalCharacterValueSanitizer.URL_LEGAL;
        this.v4 = UrlQuerySanitizer.IllegalCharacterValueSanitizer.URL_AND_SPACE_LEGAL;
        this.w4 = 4;
        this.x4 = i.a.Theme_dialogTitleDecorLayout;
        this.y4 = 16;
        this.z4 = Downloads.Impl.STATUS_NOT_ACCEPTABLE;
        this.A4 = 408;
        this.B4 = 410;
        this.C4 = Downloads.Impl.STATUS_LENGTH_REQUIRED;
        this.D4 = Downloads.Impl.STATUS_PRECONDITION_FAILED;
        this.E4 = 413;
        this.F4 = 414;
        this.G4 = 415;
        this.H4 = 425;
        this.I4 = 426;
        this.J4 = 427;
        this.K4 = 432;
        this.L4 = 433;
        this.M4 = 434;
        this.N4 = 435;
        this.O4 = 436;
        this.P4 = 437;
        this.Q4 = 442;
        this.R4 = 447;
        this.S4 = 452;
        this.T4 = 457;
        this.U4 = 462;
        this.V4 = 467;
        this.W4 = 472;
        this.X4 = 477;
        this.Y4 = 478;
        this.Z4 = 479;
        this.a5 = 4;
        this.b5 = 5;
        this.c5 = 480;
        this.d5 = 481;
        this.e5 = 486;
        this.f5 = Downloads.Impl.STATUS_UNKNOWN_ERROR;
        this.g5 = Downloads.Impl.STATUS_HTTP_EXCEPTION;
        this.h5 = 501;
        this.i5 = 506;
        this.j5 = 511;
        this.k5 = 516;
        this.l5 = 521;
        this.m5 = 522;
        this.n5 = 523;
        this.o5 = 6;
        this.p5 = 7;
        this.q5 = BluetoothClass.Device.PHONE_SMART;
        this.r5 = 525;
        this.s5 = 530;
        this.t5 = 535;
        this.u5 = 540;
        this.v5 = 545;
        this.w5 = 550;
        this.x5 = 555;
        this.y5 = 560;
        this.z5 = 565;
        this.A5 = 566;
        this.B5 = 567;
        this.C5 = 8;
        this.D5 = 9;
        this.E5 = 568;
        this.F5 = 569;
        this.G5 = 570;
        this.H5 = 571;
        this.I5 = 572;
        this.J5 = 577;
        this.K5 = 582;
        this.L5 = 587;
        this.M5 = 592;
        this.N5 = 597;
        this.O5 = 602;
        this.P5 = 607;
        this.Q5 = 612;
        this.R5 = 613;
        this.S5 = 614;
        this.T5 = 10;
        this.U5 = 11;
        this.V5 = 615;
        this.W5 = 616;
        this.X5 = 621;
        this.Y5 = 626;
        this.Z5 = 631;
        this.a6 = 636;
        this.b6 = 641;
        this.c6 = 646;
        this.d6 = 651;
        this.e6 = 656;
        this.f6 = 657;
        this.g6 = 658;
        this.h6 = 12;
        this.i6 = 13;
        this.j6 = 659;
        this.k6 = 660;
        this.l6 = 665;
        this.m6 = 670;
        this.n6 = 675;
        this.o6 = 680;
        this.p6 = 685;
        this.q6 = 690;
        this.r6 = 695;
        this.s6 = 700;
        this.t6 = MediaPlayer.MEDIA_INFO_BUFFERING_START;
        this.u6 = MediaPlayer.MEDIA_INFO_BUFFERING_END;
        this.v6 = 14;
        this.w6 = 15;
        this.x6 = 703;
        this.y6 = 704;
        this.z6 = 705;
        this.A6 = 706;
        this.B6 = 711;
        this.C6 = 716;
        this.D6 = 721;
        this.E6 = 726;
        this.F6 = 731;
        this.G6 = 736;
        this.H6 = 741;
        this.I6 = 746;
        this.J6 = 747;
        this.K6 = 748;
        this.L6 = 16;
        this.M6 = 17;
        this.N6 = 749;
        this.O6 = 750;
        this.P6 = 755;
        this.Q6 = 760;
        this.R6 = 765;
        this.S6 = 770;
        this.T6 = 775;
        this.U6 = 780;
        this.V6 = 785;
        this.W6 = 790;
        this.X6 = 791;
        this.Y6 = 792;
        this.Z6 = 18;
        this.a7 = 19;
        this.b7 = 793;
        this.c7 = 96000;
        this.d7 = 0;
        this.e7 = 1;
        this.f7 = 0;
        this.g7 = 1;
        this.h7 = 2;
        this.i7 = 3;
        this.j7 = 4;
        this.k7 = 5;
        this.l7 = 6;
        this.m7 = 7;
        this.n7 = 8;
        this.o7 = 9;
        this.p7 = 10;
        this.q7 = 11;
        this.r7 = 12;
        this.s7 = 13;
        this.t7 = 14;
        this.u7 = 15;
        this.v7 = 16;
        this.w7 = 17;
        this.x7 = 18;
        this.y7 = 19;
        this.z7 = 20;
        this.A7 = 21;
        this.B7 = -144.0d;
        this.C7 = 12.0d;
        this.D7 = -145.0d;
        this.E7 = 0;
        this.F7 = 1;
        this.G7 = -40.0d;
        this.H7 = 0.0d;
        this.I7 = new int[]{0, 3, 1, 1, 2, 3, 3, 92, 4, 0, 5, 0, 8, 0, 9, 1, 10, 5, 11, 1, 12, 139, 13, 2, 14, 1, 16, 128, 17, 1, 18, 47, 19, 0, 20, 128, 21, 1, 22, 5, 23, 3, 24, 0, 25, 1, 26, 47, 27, 0, 28, 128, 29, 1, 30, 47, 31, 0, 32, 128, 33, 1, 34, 23, 35, 0, 37, 1, 38, 5, 39, 4, 41, 1, 42, 11, 43, 0, 45, 0, 49, 0, 64, 0, 65, 0, 66, 6, 67, 2, 68, 0, 69, 0, 70, 6, 71, 6, 72, 0, 73, 6, 80, 0, 81, 0, 82, 0, 83, 0, 84, 3, 85, 3, 86, 0, 87, 4, 88, 0, 89, 0, 90, 0, 91, 0, 96, 0, 97, 0, 98, 176, 99, 2, 100, 0, 101, 0, 102, 176, 103, 6, 104, 0, 105, 6, 106, 0, 107, 0, 135, 0, 136, 4, 137, 6, 152, 2, 153, 2, 160, 2, 161, 2, 162, 6, 163, 7, 164, 2, 165, 2, 166, 2, 167, 2, 176, 6, 177, 6, 192, 6, 193, 6, 194, 6, 195, 6, 196, 6, 197, 6, 198, 6, 199, 6, 200, 6, 201, 6, 202, 6, 203, 6, 262, 35, 264, 135, 265, 134, BluetoothClass.Device.COMPUTER_WEARABLE, 36, 281, 37, 282, 38, 283, 39, MediaProperties.HEIGHT_288, 137, 289, 88, 290, 80, 291, 134, 292, 134, 293, 135, 294, 135, 295, 134, 320, 0, 321, 0, 322, 0, 323, 0, 324, 0, 325, 0, 326, 0, 327, 0, 328, 24, 329, 25, 330, 0, 331, 0, 332, 0, 333, 0, 334, 0, 335, 0, 336, 0, 337, 0, 338, 0, 339, 0, 340, 0, 341, 0, 342, 0, 343, 0, 344, 134, 345, 135, 346, 136, 347, 137, 348, 0, 349, 0, SpellChecker.WORD_ITERATOR_INTERVAL, 0, 351, 0, 352, 136, 353, 0, 354, 0, 355, 0, 356, 0, 357, 0, 358, 0, 359, 0, MediaProperties.HEIGHT_360, 0, 361, 0, 362, 0, 363, 0, 364, 0, 365, 0, 366, 0, 367, 0, 384, 0, 385, 9, 386, 34, 387, 33, 388, 0, 389, 0, 390, 132, 391, 133, 392, 0, 393, 0, 394, 0, 395, 0, 512, 17, 513, 252, 514, 0, 515, 0, 516, 14, 517, 0, 518, 0, BluetoothClass.Device.PHONE_MODEM_OR_GATEWAY, 0, 529, 0, 530, 0, 531, 0, BluetoothClass.Device.PHONE_ISDN, 0, 533, 0, 534, 0, 535, 0, 536, 0, 537, 0, 538, 0, 539, 0, 540, 0, 541, 0, 542, 0, 543, 0, 544, 0, 545, 0, 546, 0, 547, 0, 548, 0, 549, 0, 550, 0, 551, 0, 552, 0, 553, 0, 554, 0, 555, 0, 556, 0, 557, 0, 558, 0, 559, 0};
        this.J7 = new int[]{0, 7, 1, 0, 2, 0, 3, 0, 4, 0, 17, 0, 18, 0, 19, 0, 32, 4, 33, 0, 34, 0, 49, 0, 50, 0, 51, 0, 64, 0, 65, 0, 66, 0};
        this.K7 = new int[]{0, 240, 1, 85, 3, 0, 4, 0, 5, 0, 6, 0, 7, 0, 257, 15, 258, 85, 259, 0, 260, 0, 261, 0, 262, 48, 512, 1, 513, 0, 514, 4, 515, 14, 516, 1, BluetoothClass.Device.PHONE_MODEM_OR_GATEWAY, 12, 529, 3};
        this.L7 = new int[]{0, 54, 1, 35, 2, 1, 3, 10, 4, 129, 5, 48, 6, 48, 7, 48, 8, 48, 9, 4, 10, 2, 11, 0, 12, 24, 13, 24, 14, 24, 15, 24, 16, 24, 17, 24, 19, 21, 20, 2, 21, 0};
        this.M7 = null;
        this.N7 = null;
        this.O7 = new int[]{0, 0, 4, 127, 0, 0, 4, 127, 0, 0, 8, 255, 0, 0, 8, 255, 0, 0, 13, 127, 0, 0, 13, 127, 0, 0, 17, 255, 0, 0, 17, 255, 0, 0, 22, 127, 0, 0, 22, 127, 0, 0, 26, 255, 0, 0, 26, 255, 0, 0, 31, 127, 0, 0, 31, 127, 0, 0, 35, 255, 0, 0, 35, 255, 0, 0, 40, 127, 0, 0, 40, 127, 0, 0, 44, 255, 0, 0, 44, 255};
        this.P7 = new int[]{0, 0, 1, i.a.Theme_actionModeWebSearchDrawable, 0, 0, 1, i.a.Theme_actionModeWebSearchDrawable, 0, 0, 1, i.a.Theme_actionModeWebSearchDrawable, 0, 0, 1, i.a.Theme_actionModeWebSearchDrawable, 0, 0, 1, i.a.Theme_actionModeWebSearchDrawable, 0, 0, 1, i.a.Theme_actionModeWebSearchDrawable, 0, 0, 1, i.a.Theme_actionModeWebSearchDrawable, 0, 0, 3, 231, 0, 0, 3, 231, 0, 0, 3, 231, 0, 0, 3, 231, 0, 0, 3, 231, 0, 0, 3, 231, 0, 0, 3, 231};
        this.Q7 = new int[]{20, 24, 29, 36, 45, 53, 65, 80, 100, 120, 140, 170, 210, 260, 320, 390, 470, 570, 700, 850, 1000, 1300, 1600, 1900, 2300, 2800, 3400, 4100, 5000, 6100, 7500, 9000, 11000, 14000, 17000, Window.PROGRESS_SECONDARY_START};
        this.R7 = 120;
        this.S7 = 70;
        this.T7 = new int[]{-1450, -600, -520, -460, -410, -370, -330, -300, -280, -270, -260, -250, -240, -230, -220, -210, AudioService.STREAM_REMOTE_MUSIC, -190, -180, -170, -160, -150, -140, -130, -120, -110, -100, -90, -80, -70, -60, -50, -40, -30, -20, -10, 0};
        this.U7 = 40;
        this.V7 = new int[]{-1450, -520, -440, -380, -330, -290, -250, -220, AudioService.STREAM_REMOTE_MUSIC, -190, -180, -170, -160, -150, -140, -130, -120, -110, -100, -90, -80, -70, -60, -50, -40, -30, -20, -10, 0, 10, 20, 30, 40, 50, 60, 70, 80};
        this.W7 = new int[]{-1450, -480, -420, -370, -330, -300, -270, -250, -230, -220, -210, AudioService.STREAM_REMOTE_MUSIC, -190, -180, -170, -160, -150, -140, -130, -120, -110, -100, -90, -80, -70, -60, -50, -40, -30, -20, -10, 0, 10, 20, 30, 40, 50};
        this.X7 = 20;
        this.Y7 = new int[]{-1450, -430, -370, -320, -280, -250, -220, AudioService.STREAM_REMOTE_MUSIC, -180, -170, -160, -150, -140, -130, -120, -110, -100, -90, -80, -70, -60, -50, -40, -30, -20, -10, 0, 10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        this.Z7 = new int[]{86, 96, 106, 116, 126, 136, 146, 156, 166, 176, 186, 196, 206, 216, 226, 236, i.a.Theme_preferencePanelStyle, 256, 261, 266, 271, BluetoothClass.Device.COMPUTER_PALM_SIZE_PC_PDA, 281, 286, 291, 296, TextTrackRegion.SCROLL_VALUE_SCROLL_UP, 306, 311, 316, 321, 326, 331, 336, 341, 346};
        this.a8 = 0;
        this.b8 = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, -3, -6, -9, -12, -15, -18, -21, -145};
        this.c8 = new int[]{-145, -27, -23, -20, -18, -16, -14, -13, -12, -11, -10, -9, -8, -7, -6, -5, -4, -3, -2, -1, 0};
        this.d8 = new int[]{746, 790, 477, 612, 357, 401, 565, 656};
        this.e8 = new int[]{749, 793, 480, 615, MediaProperties.HEIGHT_360, UrlQuerySanitizer.IllegalCharacterValueSanitizer.URL_LEGAL, 568, 659};
        this.f8 = new int[]{17, 5, 11, 1, 3, 19, 9, 13};
        this.g8 = new int[]{10368, 3456, 6912, MediaProperties.SAMPLES_PER_FRAME_MP3, 2304, 11520, 5760, 8064};
        this.h8 = new int[]{-10, -9, -8, -7, -6, -5, -4, -3, -2, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        this.i8 = new int[]{20, 68, 86, 108, 134, 172, 214, 260};
        this.j8 = new double[]{0.0d, 2.0d, 4.0d, 5.5d, 6.5d, 7.5d, 8.0d, 8.5d, 9.0d, 9.5d, 10.0d};
        this.k8 = new int[]{100, 150, 200, 250, 300, MediaProperties.HEIGHT_360, 420, 500, CalendarContract.CalendarColumns.CAL_ACCESS_EDITOR, MediaProperties.HEIGHT_720, 850, 1000, 1200, 1400, 1600, BluetoothClass.Device.WEARABLE_PAGER, 2100, 2500, ConnectivityManager.CONNECTIVITY_CHANGE_DELAY_DEFAULT, 3500, 4000};
        this.l8 = new int[]{-145, -80, -48, -32, -25, -21, -18, -16, -14, -12, -10, -9, -8, -7, -6, -5, -4, -3, -2, -1, 0};
        this.m8 = 1.0d;
        this.n8 = new int[]{20, 10, 47, 24, 10, 47, 29, 10, 47, 36, 10, 47, 44, 10, 47, 54, 10, 47, 66, 10, 47, 81, 10, 47, 100, 10, 47, 125, 10, 47, 152, 10, 47, 183, 10, 47, 220, 10, 47, i.a.Theme_findOnPagePreviousDrawable, 10, 47, SpellChecker.WORD_ITERATOR_INTERVAL, 10, 47, 440, 10, 47, 545, 10, 47, 680, 10, 47, 850, 10, 47, 1050, 10, 47, 1360, 10, 47, 1770, 10, 47, 2200, 10, 47, 2750, 10, 47, 3420, 10, 47, 4270, 10, 47, 5370, 10, 47, 6550, 10, 47, 8130, 10, 47, 9750, 10, 47, 11350, 10, 47, 13000, 10, 47, 14630, 10, 47, 16290, 10, 47, 18100, 10, 47, Window.PROGRESS_SECONDARY_START, 10, 47};
        int[] iArr = {20, 10, 47, 24, 10, 47, 29, 10, 47, 36, 10, 47, 44, 10, 47, 54, 10, 47, 66, 10, 47, 81, 10, 47, 100, 10, 47, 125, 10, 47, 152, 10, 47, 183, 10, 47, 220, 10, 47, i.a.Theme_findOnPagePreviousDrawable, 10, 47, SpellChecker.WORD_ITERATOR_INTERVAL, 10, 47, 440, 10, 47, 545, 10, 47, 680, 10, 47, 850, 10, 47, 1050, 10, 47, 1360, 10, 47, 1770, 10, 47, 2200, 10, 47, 2750, 10, 47, 3420, 10, 47, 4270, 10, 47, 5370, 10, 47, 6550, 10, 47, 8130, 10, 47, 9750, 10, 47, 11350, 10, 47, 13000, 10, 47, 14630, 10, 47, 16290, 10, 47, 18100, 10, 47, Window.PROGRESS_SECONDARY_START, 10, 47};
        this.o8 = iArr;
        int[] iArr2 = {20, 16, 47, 24, 16, 47, 29, 16, 47, 36, 16, 47, 44, 16, 47, 54, 16, 47, 66, 15, 47, 81, 15, 47, 100, 14, 47, 125, 13, 47, 152, 12, 47, 183, 12, 47, 220, 11, 47, i.a.Theme_findOnPagePreviousDrawable, 9, 47, SpellChecker.WORD_ITERATOR_INTERVAL, 8, 47, 440, 6, 47, 545, 6, 47, 680, 6, 47, 850, 6, 47, 1050, 6, 47, 1360, 7, 47, 1770, 8, 47, 2200, 9, 47, 2750, 11, 47, 3420, 12, 47, 4270, 13, 47, 5370, 14, 47, 6550, 15, 47, 8130, 15, 47, 9750, 16, 47, 11350, 16, 47, 13000, 16, 47, 14630, 16, 47, 16290, 16, 47, 18100, 16, 47, Window.PROGRESS_SECONDARY_START, 16, 47};
        this.p8 = iArr2;
        int[] iArr3 = {20, 5, 47, 24, 5, 47, 29, 5, 47, 36, 5, 47, 44, 5, 47, 54, 5, 47, 66, 5, 47, 81, 5, 47, 100, 6, 47, 125, 7, 47, 152, 8, 47, 183, 9, 47, 220, 10, 47, i.a.Theme_findOnPagePreviousDrawable, 11, 47, SpellChecker.WORD_ITERATOR_INTERVAL, 12, 47, 440, 14, 47, 545, 13, 47, 680, 13, 47, 850, 12, 47, 1050, 12, 47, 1360, 12, 47, 1770, 12, 47, 2200, 13, 47, 2750, 13, 47, 3420, 14, 47, 4270, 12, 47, 5370, 10, 47, 6550, 10, 47, 8130, 10, 47, 9750, 10, 47, 11350, 10, 47, 13000, 10, 47, 14630, 10, 47, 16290, 10, 47, 18100, 10, 47, Window.PROGRESS_SECONDARY_START, 10, 47};
        this.q8 = iArr3;
        int[] iArr4 = {20, 15, 47, 24, 15, 47, 29, 15, 47, 36, 15, 47, 44, 15, 47, 54, 15, 47, 66, 16, 47, 81, 16, 47, 100, 15, 47, 125, 14, 47, 152, 14, 47, 183, 13, 47, 220, 12, 47, i.a.Theme_findOnPagePreviousDrawable, 11, 47, SpellChecker.WORD_ITERATOR_INTERVAL, 10, 47, 440, 8, 47, 545, 9, 47, 680, 11, 47, 850, 12, 47, 1050, 11, 47, 1360, 10, 47, 1770, 9, 47, 2200, 8, 47, 2750, 7, 47, 3420, 6, 47, 4270, 6, 47, 5370, 6, 47, 6550, 6, 47, 8130, 6, 47, 9750, 5, 47, 11350, 4, 47, 13000, 4, 47, 14630, 4, 47, 16290, 4, 47, 18100, 4, 47, Window.PROGRESS_SECONDARY_START, 4, 47};
        this.r8 = iArr4;
        int[] iArr5 = {20, 11, 47, 24, 11, 47, 29, 11, 47, 36, 12, 47, 44, 12, 47, 54, 12, 47, 66, 13, 47, 81, 13, 47, 100, 14, 47, 125, 15, 47, 152, 15, 47, 183, 15, 47, 220, 15, 47, i.a.Theme_findOnPagePreviousDrawable, 16, 47, SpellChecker.WORD_ITERATOR_INTERVAL, 16, 47, 440, 16, 47, 545, 16, 47, 680, 15, 47, 850, 15, 47, 1050, 15, 47, 1360, 15, 47, 1770, 14, 47, 2200, 13, 47, 2750, 13, 47, 3420, 13, 47, 4270, 12, 47, 5370, 12, 47, 6550, 13, 47, 8130, 12, 47, 9750, 11, 47, 11350, 10, 47, 13000, 10, 47, 14630, 10, 47, 16290, 10, 47, 18100, 11, 47, Window.PROGRESS_SECONDARY_START, 11, 47};
        this.s8 = iArr5;
        int[] iArr6 = {20, 15, 47, 24, 15, 47, 29, 15, 47, 36, 15, 47, 44, 15, 47, 54, 15, 47, 66, 15, 47, 81, 15, 47, 100, 15, 47, 125, 15, 47, 152, 14, 47, 183, 14, 47, 220, 14, 47, i.a.Theme_findOnPagePreviousDrawable, 14, 47, SpellChecker.WORD_ITERATOR_INTERVAL, 14, 47, 440, 14, 47, 545, 15, 47, 680, 15, 47, 850, 14, 47, 1050, 14, 47, 1360, 13, 47, 1770, 12, 47, 2200, 12, 47, 2750, 12, 47, 3420, 11, 47, 4270, 11, 47, 5370, 10, 47, 6550, 10, 47, 8130, 10, 47, 9750, 9, 47, 11350, 8, 47, 13000, 8, 47, 14630, 8, 47, 16290, 8, 47, 18100, 8, 47, Window.PROGRESS_SECONDARY_START, 8, 47};
        this.t8 = iArr6;
        int[] iArr7 = {20, 14, 47, 24, 14, 47, 29, 14, 47, 36, 14, 47, 44, 13, 47, 54, 12, 47, 66, 12, 47, 81, 12, 47, 100, 10, 47, 125, 8, 47, 152, 6, 47, 183, 6, 47, 220, 5, 47, i.a.Theme_findOnPagePreviousDrawable, 6, 47, SpellChecker.WORD_ITERATOR_INTERVAL, 7, 47, 440, 9, 47, 545, 10, 47, 680, 10, 47, 850, 10, 47, 1050, 10, 47, 1360, 10, 47, 1770, 10, 47, 2200, 11, 47, 2750, 12, 47, 3420, 12, 47, 4270, 12, 47, 5370, 12, 47, 6550, 13, 47, 8130, 14, 47, 9750, 14, 47, 11350, 15, 47, 13000, 15, 47, 14630, 15, 47, 16290, 15, 47, 18100, 15, 47, Window.PROGRESS_SECONDARY_START, 15, 47};
        this.u8 = iArr7;
        int[] iArr8 = {20, 10, 47, 24, 10, 47, 29, 10, 47, 36, 10, 47, 44, 10, 47, 54, 10, 47, 66, 11, 47, 81, 12, 47, 100, 13, 47, 125, 14, 47, 152, 14, 47, 183, 14, 47, 220, 14, 47, i.a.Theme_findOnPagePreviousDrawable, 14, 47, SpellChecker.WORD_ITERATOR_INTERVAL, 15, 47, 440, 15, 47, 545, 15, 47, 680, 16, 47, 850, 16, 47, 1050, 16, 47, 1360, 16, 47, 1770, 15, 47, 2200, 15, 47, 2750, 15, 47, 3420, 15, 47, 4270, 15, 47, 5370, 15, 47, 6550, 15, 47, 8130, 14, 47, 9750, 14, 47, 11350, 14, 47, 13000, 14, 47, 14630, 14, 47, 16290, 14, 47, 18100, 14, 47, Window.PROGRESS_SECONDARY_START, 14, 47};
        this.v8 = iArr8;
        this.w8 = null;
        this.x8 = 47;
        this.y8 = 200;
        this.z8 = 250;
        this.A8 = 20;
        this.B8 = null;
        this.C8 = false;
        this.D8 = 20;
        this.E8 = new int[]{20, 20, 20, 20, 20, 20, 20, 20};
        this.F8 = new int[]{-30, 2, 9};
        this.G8 = new int[4];
        this.H8 = new int[]{0, 25, 12, 12, 0, 0, 25, 12};
        this.I8 = new int[]{0, 25, 12, 12, 0, 0, 25, 12};
        this.J8 = new int[]{0, 0};
        this.K8 = new int[]{0, 0};
        this.L8 = new int[]{20, 20, 20, 10, 12};
        this.M8 = new int[]{50, 50};
        this.N8 = 0;
        this.O8 = 1;
        this.P8 = 0;
        this.Q8 = 9;
        this.R8 = 9;
        this.S8 = new int[]{-145, -49, -24, -14, -9, -8, -7, -6, -5, -4, -3};
        this.T8 = new int[]{-145, -61, -36, -26, -21, -20, -19, -18, -17, -16, -15};
        this.U8 = new int[]{5, 8, 11, 15, 20, 25, 30, 35, 40, 45, 50};
        this.V8 = new int[]{0, 0, 5, 10, 15, 25, 35};
        this.W8 = new int[]{10, 10, 10, 10, 10, 10, 10};
        this.X8 = new int[]{0, 0, 0, 0, 0, 0, 0};
        this.Y8 = new int[]{0, 0, 0, 0, 0, 0, 0};
        this.Z8 = new int[]{706, 726, 437, 457, 572, 592, 317, 337, 361, 381, 750, 770, 525, 545, 616, 636};
        this.a9 = new int[]{21, 6, 8, 12, 16, 20};
        this.b9 = new int[]{21, 5, 7, 11, 15, 19};
        this.c9 = true;
        this.d9 = 0;
        this.e9 = 1;
        this.f9 = 0;
        this.g9 = 1;
        this.h9 = 2;
        this.i9 = new int[]{50, 50, 60, 60, 60, 1, 1, 1, 50, 50, 50, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0};
        this.j9 = new int[]{50, 50};
        this.k9 = new int[]{60, 60, 60, 1, 1, 1};
        this.l9 = new int[]{50, 50, 50, 1, 1, 1};
        this.m9 = new int[]{1, 1, 1, 1, 0, 0, 0};
        this.n9 = 0;
        this.o9 = 0;
        this.p9 = false;
        this.q9 = 0;
        this.r9 = 1;
        this.s9 = 0;
        this.t9 = 1;
        this.u9 = 2;
        this.v9 = 3;
        this.w9 = 4;
        this.x9 = 100;
        this.y9 = 101;
        this.z9 = 102;
        this.A9 = 103;
        this.B9 = 104;
        this.C9 = 105;
        this.D9 = 106;
        this.E9 = 107;
        this.F9 = 108;
        this.G9 = 109;
        this.H9 = 1;
        this.I9 = 0;
        this.J9 = new int[][]{new int[]{150, 5, 5000, 5, 20, 0, Window.PROGRESS_SECONDARY_START, 0, 20, 0, Window.PROGRESS_SECONDARY_START, 0, 20, 0, Window.PROGRESS_SECONDARY_START, 0, 20, 0, Window.PROGRESS_SECONDARY_START, 0, 20, 0, 250, 5}, new int[]{150, 5, 5000, 5, 20, 0, ConnectivityManager.CONNECTIVITY_CHANGE_DELAY_DEFAULT, 0, 20, 0, ConnectivityManager.CONNECTIVITY_CHANGE_DELAY_DEFAULT, 0, 20, 0, Window.PROGRESS_SECONDARY_START, 0, 20, 0, Window.PROGRESS_SECONDARY_START, 0, 20, 0, 250, 5, ConnectivityManager.CONNECTIVITY_CHANGE_DELAY_DEFAULT, 0, Window.PROGRESS_SECONDARY_START, 0, ConnectivityManager.CONNECTIVITY_CHANGE_DELAY_DEFAULT, 0, Window.PROGRESS_SECONDARY_START, 0}};
        this.K9 = new int[][]{new int[]{150, 5, 5000, 5, 20, 0, Window.PROGRESS_SECONDARY_START, 0, 20, 0, Window.PROGRESS_SECONDARY_START, 0, 20, 0, Window.PROGRESS_SECONDARY_START, 0, 20, 0, Window.PROGRESS_SECONDARY_START, 0, 20, 0, 250, 5}, new int[]{150, 5, 5000, 5, 20, 0, ConnectivityManager.CONNECTIVITY_CHANGE_DELAY_DEFAULT, 0, 20, 0, ConnectivityManager.CONNECTIVITY_CHANGE_DELAY_DEFAULT, 0, 20, 0, Window.PROGRESS_SECONDARY_START, 0, 20, 0, Window.PROGRESS_SECONDARY_START, 0, 20, 0, 250, 5, ConnectivityManager.CONNECTIVITY_CHANGE_DELAY_DEFAULT, 0, Window.PROGRESS_SECONDARY_START, 0, ConnectivityManager.CONNECTIVITY_CHANGE_DELAY_DEFAULT, 0, Window.PROGRESS_SECONDARY_START, 0}};
        this.L9 = new int[]{0, 0, 0, 0, 0, 0, 0, 0};
        this.M9 = false;
        this.N9 = false;
        this.O9 = new a();
        this.P9 = new Handler();
        this.Q9 = new b();
        this.R9 = 0;
        this.S9 = 21;
        this.T9 = true;
        this.U9 = 1;
        this.V9 = new double[]{-145.0d, -60.0d, -50.0d, -46.0d, -43.0d, -40.0d, -37.0d, -34.0d, -31.0d, -28.0d, -25.0d};
        this.W9 = 6;
        this.X9 = 4129;
        this.Y9 = true;
        this.Z9 = 0;
        this.aa = 100;
        this.ba = 50;
        this.ca = 0;
        this.da = 1;
        this.ea = 2;
        this.fa = 3;
        this.ga = 4;
        this.ha = 5;
        this.ia = 6;
        this.ja = 7;
        this.ka = 8;
        this.la = 9;
        this.ma = 10;
        this.na = 11;
        this.oa = 12;
        this.pa = 13;
        this.qa = 14;
        this.ra = 15;
        this.sa = 16;
        this.ta = 17;
        this.ua = 18;
        this.va = 19;
        this.wa = 20;
        this.xa = new m();
        this.ya = 0;
        this.za = 1;
        this.Aa = 2;
        this.Ba = 0;
        this.Ca = 1;
        this.Da = 2;
        this.Ea = 3;
        this.Fa = 4;
        this.Ga = 5;
        this.Ha = 6;
        this.Ia = 7;
        this.Ja = 0;
        this.Ka = 1;
        synchronized (this.f15059c0) {
            Z0(0, this.n8);
            Z0(1, iArr);
            Z0(2, iArr2);
            Z0(3, iArr3);
            Z0(4, iArr4);
            Z0(5, iArr5);
            Z0(6, iArr6);
            Z0(7, iArr7);
            Z0(8, iArr8);
            x(this.T7);
            this.B8 = (AudioManager) App.c().getSystemService(Context.AUDIO_SERVICE);
            this.w8 = nVar;
        }
    }

    @Override // module.sound.AudioDevice
    public void A1(int i2, boolean z2) {
        if (i2 < 0 || i2 >= AudioDevice.G0.length) {
            return;
        }
        d2(m1(i2) / 10.0f);
        e2(N2(i2) / 10.0f);
        super.A1(i2, z2);
        if (z2 || i2 != this.f15066g) {
            if (i2 != this.f15066g) {
                this.f15066g = i2;
            }
            if (this.f15064f) {
                z2();
            }
        }
    }

    public void A2(boolean z2) {
        if (this.f15062e) {
            if (z2) {
                B2(true);
                this.N9 = true;
            } else {
                this.N9 = false;
                B2(false);
            }
        }
    }

    @Override // module.sound.AudioDevice
    public boolean B() {
        if (u0.b.q4 == 0 || u0.b.f17315f == 0 || u0.b.f17301a0 == 0 || this.Y9) {
            return false;
        }
        Log.e("alex", "dsp crc error! initOk:" + this.Y9);
        return !this.Y9;
    }

    @Override // module.sound.AudioDevice
    public void B0(int i2, int i3, int i4) {
        int i5;
        if (i2 == 65536) {
            i5 = 427;
        } else {
            i5 = i2 == 131072 ? 310 : -1;
        }
        D1(i5, this.i8[i3], i4);
        if (i3 == 0 || i4 == 0) {
            c2(1, i5 != 310 ? 432 : 315, 0);
        } else {
            if (i3 <= 0 || i4 <= 0) {
                return;
            }
            c2(1, i5 != 310 ? 432 : 315, 1);
        }
    }

    public void B2(boolean z2) {
        if (this.f15062e && !this.N9) {
            synchronized (this) {
                e eVar = new e();
                if (z2) {
                    g2(0, 128, 351, new int[]{eVar.a(-145.0d)});
                    a.i.a0(45L);
                } else {
                    a.i.a0(3L);
                    g2(0, 128, 351, new int[]{eVar.a(0.0d)});
                }
            }
        }
    }

    @Override // module.sound.AudioDevice
    public void C0(int i2, int i3) {
        boolean z2;
        int i4;
        int i5;
        int iMax = Math.max(0, Math.min(i3, this.i8.length));
        int i6 = -1;
        if (i2 == 65536) {
            i6 = 427;
            int[] iArr = this.J8;
            z2 = iArr[0] != iMax;
            i5 = iArr[0];
            iArr[0] = iMax;
            i4 = iArr[1];
        } else if (i2 == 131072) {
            int[] iArr2 = this.K8;
            z2 = iArr2[0] != iMax;
            int i7 = iArr2[0];
            iArr2[0] = iMax;
            i5 = i7;
            i4 = iArr2[1];
            i6 = 310;
        } else {
            z2 = false;
            iMax = -1;
            i4 = -1;
            i5 = -1;
        }
        if (i6 >= 0) {
            D1(i6, this.i8[iMax], i4);
            if ((i5 > 0 && iMax == 0) || i4 == 0) {
                c2(1, i6 != 310 ? 432 : 315, 0);
            } else if (i5 == 0 && iMax > 0) {
                c2(1, i6 != 310 ? 432 : 315, 1);
            }
            if (z2) {
                super.C0(i2, iMax);
                if (this.Z9 != 0) {
                    if ((i2 != 65536 || this.J8[0] == 0) && (i2 != 131072 || this.K8[0] == 0)) {
                        return;
                    }
                    k1(0);
                }
            }
        }
    }

    public final void C2(int i2) {
        g gVar = new g();
        synchronized (this) {
            try {
                if (i2 == 0) {
                    if (this.R9 <= 0) {
                        g2(0, 128, 0, new int[]{gVar.a(-145.0d, 0)});
                        g2(0, 128, 2, new int[]{gVar.a(-145.0d, 0)});
                    } else if (pt.W != 0) {
                        g2(0, 128, 0, new int[]{gVar.a(-145.0d, 0)});
                        g2(0, 128, 2, new int[]{gVar.a(0.0d, 0)});
                    } else {
                        g2(0, 128, 0, new int[]{gVar.a(0.0d, 0)});
                        g2(0, 128, 2, new int[]{gVar.a(-145.0d, 0)});
                    }
                } else if (i2 == 1) {
                    g2(0, 128, 0, new int[]{gVar.a(0.0d, 0)});
                    g2(0, 128, 2, new int[]{gVar.a(0.0d, 0)});
                } else {
                    g2(0, 128, 0, new int[]{gVar.a(-145.0d, 0)});
                    g2(0, 128, 2, new int[]{gVar.a(-145.0d, 0)});
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // module.sound.AudioDevice
    public void D(int i2, int[] iArr, float[] fArr, String[] strArr) {
        if (i2 == 75) {
            if (s0.h(iArr, 0)) {
                s2(iArr[0]);
            }
            return;
        }
        if (i2 == 77) {
            if (s0.h(iArr, 1)) {
                I2(iArr[0], iArr[1]);
                return;
            }
            return;
        }
        if (i2 == 90) {
            if (s0.h(iArr, 0)) {
                F2(iArr[0]);
                return;
            }
            return;
        }
        if (i2 == 93) {
            if (s0.h(iArr, 0)) {
                m2(iArr[0]);
                return;
            }
            return;
        }
        switch (i2) {
            case 61:
                s0.h(iArr, 0);
                break;
            case 62:
                s0.h(iArr, 2);
                break;
            case 63:
                if (s0.h(iArr, 1)) {
                    J2(iArr[0], iArr[1]);
                }
                break;
            default:
                switch (i2) {
                    case 68:
                        if (s0.h(iArr, 1)) {
                            E1(iArr[0], iArr[1]);
                        }
                        break;
                    case 69:
                        if (s0.h(iArr, 1)) {
                            W1(iArr[0], iArr[1]);
                        }
                        break;
                    case 70:
                        if (s0.h(iArr, 1)) {
                            L2(iArr[0], iArr[1]);
                        }
                        break;
                    case 71:
                        if (s0.h(iArr, 0)) {
                            M2(iArr[0]);
                        }
                        break;
                    default:
                        switch (i2) {
                            case 83:
                                if (s0.h(iArr, 0)) {
                                    q2(iArr[0]);
                                }
                                break;
                            case 84:
                                if (s0.h(iArr, 1)) {
                                    t2(iArr[0], iArr[1]);
                                }
                                break;
                            case 85:
                                if (s0.h(iArr, 0)) {
                                    E2(iArr[0]);
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    @Override // module.sound.AudioDevice
    public void D0(int i2, int i3) {
        boolean z2;
        int i4;
        int i5;
        int iMax = Math.max(0, Math.min(i3, 12));
        int i6 = -1;
        if (i2 == 65536) {
            i6 = 427;
            int[] iArr = this.J8;
            z2 = iArr[1] != iMax;
            i5 = iArr[0];
            int i7 = iArr[1];
            iArr[1] = iMax;
            i4 = i7;
        } else if (i2 == 131072) {
            int[] iArr2 = this.K8;
            z2 = iArr2[1] != iMax;
            i4 = iArr2[1];
            iArr2[1] = iMax;
            i5 = iArr2[0];
            i6 = 310;
        } else {
            z2 = false;
            iMax = -1;
            i4 = -1;
            i5 = -1;
        }
        if (i6 >= 0) {
            D1(i6, this.i8[i5], iMax);
            if (z2) {
                if ((i4 > 0 && iMax == 0) || i5 == 0) {
                    c2(1, i6 != 310 ? 432 : 315, 0);
                } else if (i4 == 0 && iMax > 0) {
                    c2(1, i6 != 310 ? 432 : 315, 1);
                }
                super.D0(i2, iMax);
                if (this.Z9 != 0) {
                    if ((i2 != 65536 || this.J8[1] == 0) && (i2 != 131072 || this.K8[1] == 0)) {
                        return;
                    }
                    k1(0);
                }
            }
        }
    }

    public void D1(int i2, int i3, double d2) {
        f fVar = new f();
        synchronized (this) {
            g2(1, 132, i2, fVar.a(0, 4, i3, 1.0d, d2, 1));
        }
    }

    public final void D2() {
        synchronized (this) {
            if (this.T9) {
                i2(0, 291, 130);
            } else {
                i2(0, 291, 134);
            }
        }
    }

    @Override // module.sound.AudioDevice
    public int E(int i2) {
        int iJ = J(i2);
        int i3 = this.f15063e0.get();
        if (i3 <= 60 || iJ <= i2) {
            return 0;
        }
        if (i3 >= 120) {
            int[] iArr = AudioDevice.G0;
            return iArr[iJ] - iArr[i2];
        }
        int[] iArr2 = AudioDevice.G0;
        return (int) ((((double) (iArr2[iJ] - iArr2[i2])) * s0.w(((((double) (i3 - 60)) * 14.0d) / 60.0d) + 1.0d, 15.0d)) + 0.5d);
    }

    public void E1(int i2, int i3) {
        int i4 = i3;
        if (i2 >= 0 || i2 < this.L8.length) {
            j jVar = new j();
            int[] iArr = new int[16];
            int[] iArr2 = new int[8];
            c cVar = new c();
            synchronized (this) {
                try {
                    switch (i2) {
                        case 0:
                            if (i4 > 100) {
                                i4 = 50;
                            }
                            int[] iArr3 = this.j9;
                            if (iArr3[0] != i4) {
                                iArr3[0] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_SRS, this.j9);
                            }
                            double dU2 = u2(i4);
                            g2(1, 128, 53, new int[]{cVar.a(dU2)});
                            a.f.p().t(LogType.AUDIO, String.format(" MixCenter2Rear-> index: %4d， value: %4d，gain: %2.3f", Integer.valueOf(i2), Integer.valueOf(i4), Double.valueOf(dU2)));
                            break;
                        case 1:
                            if (i4 > 100) {
                                i4 = 50;
                            }
                            int[] iArr4 = this.j9;
                            if (iArr4[1] != i4) {
                                iArr4[1] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_SRS, this.j9);
                            }
                            double dU3 = u2(i4);
                            g2(1, 128, 54, new int[]{cVar.a(dU3)});
                            a.f.p().t(LogType.AUDIO, String.format(" MixFront2Rear-> index: %4d， value: %4d，gain: %2.3f", Integer.valueOf(i2), Integer.valueOf(i4), Double.valueOf(dU3)));
                            break;
                        case 2:
                            if (i4 > 100) {
                                i4 = 50;
                            }
                            int[] iArr5 = this.k9;
                            if (iArr5[0] != i4) {
                                iArr5[0] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_FOC, this.k9);
                            }
                            double dU4 = u2(i4);
                            g2(1, 128, 69, new int[]{cVar.a(dU4)});
                            a.f.p().t(LogType.AUDIO, String.format(" FocusCenterLevel-> index: %4d， value: %4d，gain: %2.3f", Integer.valueOf(i2), Integer.valueOf(i4), Double.valueOf(dU4)));
                            break;
                        case 3:
                            if (i4 > 100) {
                                i4 = 50;
                            }
                            int[] iArr6 = this.k9;
                            if (iArr6[1] != i4) {
                                iArr6[1] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_FOC, this.k9);
                            }
                            double dU5 = u2(i4);
                            g2(1, 128, 87, new int[]{cVar.a(dU5)});
                            a.f.p().t(LogType.AUDIO, String.format(" FocusFrontlevel-> index: %4d， value: %4d，gain: %2.3f", Integer.valueOf(i2), Integer.valueOf(i4), Double.valueOf(dU5)));
                            break;
                        case 4:
                            if (i4 > 100) {
                                i4 = 50;
                            }
                            int[] iArr7 = this.k9;
                            if (iArr7[2] != i4) {
                                iArr7[2] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_FOC, this.k9);
                            }
                            double dU6 = u2(i4);
                            g2(1, 128, 103, new int[]{cVar.a(dU6)});
                            a.f.p().t(LogType.AUDIO, String.format(" FocusRearlevel-> index: %4d， value: %4d，gain: %2.3f", Integer.valueOf(i2), Integer.valueOf(i4), Double.valueOf(dU6)));
                            break;
                        case 8:
                            if (i4 > 100) {
                                i4 = 50;
                            }
                            int[] iArr8 = this.l9;
                            if (iArr8[0] != i4) {
                                iArr8[0] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_TRUBASS, this.l9);
                            }
                            double dU7 = u2(i4);
                            g2(1, 128, 180, new int[]{cVar.a(dU7)});
                            a.f.p().t(LogType.AUDIO, String.format(" TruBassRearControl-> index: %4d， value: %4d，gain: %2.3f", Integer.valueOf(i2), Integer.valueOf(i4), Double.valueOf(dU7)));
                            break;
                        case 9:
                            if (i4 > 100) {
                                i4 = 50;
                            }
                            int[] iArr9 = this.l9;
                            if (iArr9[1] != i4) {
                                iArr9[1] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_TRUBASS, this.l9);
                            }
                            double dU8 = u2(i4);
                            g2(1, 128, 181, new int[]{cVar.a(dU8)});
                            a.f.p().t(LogType.AUDIO, String.format(" TruBassFrontControl-> index: %4d， value: %4d，gain: %2.3f", Integer.valueOf(i2), Integer.valueOf(i4), Double.valueOf(dU8)));
                            break;
                        case 10:
                            if (i4 > 100) {
                                i4 = 50;
                            }
                            int[] iArr10 = this.l9;
                            if (iArr10[2] != i4) {
                                iArr10[2] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_TRUBASS, this.l9);
                            }
                            double dU9 = u2(i4);
                            g2(1, 128, 182, new int[]{cVar.a(dU9)});
                            a.f.p().t(LogType.AUDIO, String.format(" TruBassSubwooferControl-> index: %4d， value: %4d，gain: %2.3f", Integer.valueOf(i2), Integer.valueOf(i4), Double.valueOf(dU9)));
                            break;
                        case 14:
                            int[] iArr11 = this.m9;
                            if (iArr11[0] != i4) {
                                iArr11[0] = i4;
                                y0.h.s0(68, i2, i4);
                                AudioDevice.STORE store = AudioDevice.STORE.CSAUTO_OTHERS;
                                H0(store, this.m9);
                                this.f15092t.e(store.ordinal());
                            }
                            o2(this.f15086q);
                            B2(true);
                            if (i4 == 0) {
                                g2(1, 128, 206, new int[]{cVar.c(1)});
                                a.f.p().t(LogType.AUDIO, String.format(" CSAuto ON  模式---", new Object[0]));
                            } else {
                                g2(1, 128, 206, new int[]{cVar.c(0)});
                                a.f.p().t(LogType.AUDIO, String.format(" CSAuto OFF  模式---", new Object[0]));
                            }
                            if (i4 == 1) {
                                g2(1, 129, 704, jVar.a(0));
                            } else {
                                g2(1, 129, 704, jVar.a(1));
                            }
                            B2(false);
                            break;
                        case 15:
                            int[] iArr12 = this.m9;
                            if (iArr12[1] != i4) {
                                iArr12[1] = i4;
                                y0.h.s0(68, i2, i4);
                                AudioDevice.STORE store2 = AudioDevice.STORE.CSAUTO_OTHERS;
                                H0(store2, this.m9);
                                this.f15092t.e(store2.ordinal());
                            }
                            B2(true);
                            if (i4 == 2) {
                                g2(1, 128, 305, new int[]{cVar.b(2)});
                                a.f.p().t(LogType.AUDIO, String.format("CSAuto ModeSelCinema 模式--- ", new Object[0]));
                            } else if (i4 == 1) {
                                g2(1, 128, 305, new int[]{cVar.b(1)});
                                a.f.p().t(LogType.AUDIO, String.format("CSAuto ModeSelMusic 模式--- ", new Object[0]));
                            } else {
                                g2(1, 128, 305, new int[]{cVar.b(0)});
                                a.f.p().t(LogType.AUDIO, String.format("CSAuto ModeSelMono 模式--- ", new Object[0]));
                            }
                            B2(false);
                            break;
                        case 17:
                            int[] iArr13 = this.m9;
                            if (iArr13[3] != i4) {
                                iArr13[3] = i4;
                                y0.h.s0(68, i2, i4);
                                H0(AudioDevice.STORE.CSAUTO_OTHERS, this.m9);
                            }
                            B2(true);
                            if (i4 == 0) {
                                g2(1, 128, 72, new int[]{cVar.c(0)});
                                a.f.p().t(LogType.AUDIO, String.format(" Phantom OFF  模式---", new Object[0]));
                            } else {
                                g2(1, 128, 72, new int[]{cVar.c(1)});
                                a.f.p().t(LogType.AUDIO, String.format(" Phantom ON  模式---", new Object[0]));
                            }
                            B2(false);
                            break;
                        case 18:
                            if (i4 >= 0 && i4 <= 7) {
                                int[] iArr14 = this.m9;
                                if (iArr14[4] != i4) {
                                    iArr14[4] = i4;
                                    y0.h.s0(68, i2, i4);
                                    H0(AudioDevice.STORE.CSAUTO_OTHERS, this.m9);
                                }
                                int[] iArrD = cVar.d(i4);
                                if (iArrD != null) {
                                    System.arraycopy(iArrD, 0, iArr, 0, 16);
                                    System.arraycopy(iArrD, 16, iArr2, 0, 8);
                                    g2(1, 143, 106, iArr);
                                    g2(1, 135, 122, iArr2);
                                    a.f.p().t(LogType.AUDIO, String.format(" TruBassSubwooferSpeakSize-> index: %4d， value: %4d", Integer.valueOf(i2), Integer.valueOf(i3)));
                                }
                            }
                            break;
                        case 19:
                            if (i4 >= 0 && i4 <= 7) {
                                int[] iArr15 = this.m9;
                                if (iArr15[5] != i4) {
                                    iArr15[5] = i4;
                                    y0.h.s0(68, i2, i4);
                                    H0(AudioDevice.STORE.CSAUTO_OTHERS, this.m9);
                                }
                                int[] iArrD2 = cVar.d(i4);
                                if (iArrD2 != null) {
                                    System.arraycopy(iArrD2, 0, iArr, 0, 16);
                                    System.arraycopy(iArrD2, 16, iArr2, 0, 8);
                                    g2(1, 143, 130, iArr);
                                    g2(1, 135, 146, iArr2);
                                    a.f.p().t(LogType.AUDIO, String.format(" TruBassFrontSpeakSize-> index: %4d， value: %4d", Integer.valueOf(i2), Integer.valueOf(i3)));
                                }
                            }
                            break;
                        case 20:
                            if (i4 >= 0 && i4 <= 7) {
                                int[] iArr16 = this.m9;
                                if (iArr16[6] != i4) {
                                    iArr16[6] = i4;
                                    y0.h.s0(68, i2, i4);
                                    H0(AudioDevice.STORE.CSAUTO_OTHERS, this.m9);
                                }
                                int[] iArrD3 = cVar.d(i4);
                                if (iArrD3 != null) {
                                    System.arraycopy(iArrD3, 0, iArr, 0, 16);
                                    System.arraycopy(iArrD3, 16, iArr2, 0, 8);
                                    g2(1, 143, 154, iArr);
                                    g2(1, 135, 170, iArr2);
                                    a.f.p().t(LogType.AUDIO, String.format(" TruBassRearSpeakSize-> index: %4d， value: %4d", Integer.valueOf(i2), Integer.valueOf(i3)));
                                }
                            }
                            break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void E2(int i2) {
        this.T9 = i2 == 1;
        D2();
        G0(AudioDevice.STORE.OPTICAL_DIRECT, i2);
        y0.h.s0(85, i2);
    }

    @Override // module.sound.AudioDevice
    public void F() {
        CHANNEL channel = CHANNEL.IN1;
        L0(0, channel.f15966a);
        L0(1, CHANNEL.IN2.f15966a);
        L0(2, channel.f15966a);
        L0(3, channel.f15966a);
        CHANNEL channel2 = CHANNEL.IN3;
        L0(4, channel2.f15966a);
        L0(5, CHANNEL.IN5.f15966a);
        L0(6, channel2.f15966a);
        L0(7, channel.f15966a);
        L0(8, channel.f15966a);
        L0(9, channel.f15966a);
        L0(10, channel.f15966a);
        L0(11, channel2.f15966a);
        L0(12, channel2.f15966a);
        L0(13, channel2.f15966a);
        L0(14, channel.f15966a);
        L0(15, channel.f15966a);
        L0(16, channel.f15966a);
    }

    public void F1(int i2) {
        int i3;
        byte bT1 = (byte) (((byte) T1(3, 10)) & 252);
        if (i2 == CHANNEL.IN1.f15966a || i2 == CHANNEL.IN2.f15966a) {
            i3 = bT1 | 1;
        } else {
            if (i2 != CHANNEL.IN3.f15966a) {
                int i4 = CHANNEL.IN5.f15966a;
            }
            i3 = bT1 | 2;
        }
        i2(3, 10, (byte) i3);
    }

    public final void F2(int i2) {
        int iMax = Math.max(0, Math.min(i2, 2));
        this.U9 = iMax;
        AudioDevice.STORE store = AudioDevice.STORE.OPTICAL_TYPE;
        G0(store, iMax);
        this.f15092t.e(store.ordinal());
        y0.h.s0(90, iMax);
    }

    @Override // module.sound.AudioDevice
    public void G(int i2) {
        super.G(i2);
        if (i2 == 1) {
            this.f15092t.v(AudioDevice.STORE.CUSTOMS_EQ_MODE1.ordinal());
            this.f15092t.v(AudioDevice.STORE.CUSTOMS_EQ_MODE2.ordinal());
            this.f15092t.v(AudioDevice.STORE.MODE.ordinal());
            this.f15092t.v(AudioDevice.STORE.TYPE.ordinal());
            this.f15074k = -1;
            C();
            n0();
            h(1);
            return;
        }
        int i3 = 0;
        if (i2 == 2) {
            y0.h.p(8, 8);
            A2(true);
            while (i3 < this.L9.length) {
                I2(i3, 0);
                i3++;
            }
            A2(false);
            for (int i4 = 0; i4 < this.E8.length; i4++) {
                a1(i4, 20);
            }
            return;
        }
        if (i2 == 3) {
            this.f15092t.v(AudioDevice.STORE.STEREO_ENABLE.ordinal());
            this.f15092t.v(AudioDevice.STORE.SURRON.ordinal());
            this.f15092t.v(AudioDevice.STORE.SURRLEVEL.ordinal());
            this.f15092t.v(AudioDevice.STORE.SURRGAIN.ordinal());
            this.f15092t.v(AudioDevice.STORE.SURRMOED.ordinal());
            while (i3 < this.H8.length) {
                j1(i3 + 100, this.I8[i3]);
                i3++;
            }
            int[] iArr = this.M8;
            iArr[0] = 25;
            iArr[1] = 25;
            y0.h.s0(70, 25, 25);
            return;
        }
        if (i2 == 4) {
            this.f15092t.v(AudioDevice.STORE.P2BASSON.ordinal());
            this.f15092t.v(AudioDevice.STORE.P2BFFREQ.ordinal());
            this.f15092t.v(AudioDevice.STORE.P2BRFREQ.ordinal());
            this.f15092t.v(AudioDevice.STORE.P2BFGAIN.ordinal());
            this.f15092t.v(AudioDevice.STORE.P2BRGAIN.ordinal());
            C0(65536, 0);
            C0(131072, 0);
            D0(65536, 0);
            D0(131072, 0);
            y0.h.n0(a.i.k("ro.fyt.subwoof", y0.f.W0));
            return;
        }
        if (i2 == 6) {
            h0 h0Var = this.f15092t;
            AudioDevice.STORE store = AudioDevice.STORE.STEREO_PAEAM;
            h0Var.v(store.ordinal());
            int[] iArr2 = this.L8;
            iArr2[0] = 20;
            iArr2[1] = 20;
            iArr2[2] = 20;
            iArr2[3] = 10;
            iArr2[4] = 12;
            y0.h.s0(63, 0, 20);
            y0.h.s0(63, 1, 20);
            y0.h.s0(63, 2, 20);
            y0.h.s0(63, 3, 10);
            y0.h.s0(63, 4, 12);
            H0(store, this.L8);
            this.C8 = false;
            B2(true);
            if (!this.C8) {
                int[] iArr3 = this.l8;
                int[] iArr4 = this.L8;
                Z1(0, 0.0d, iArr3[iArr4[0]], iArr3[iArr4[1]], iArr3[iArr4[2]], iArr4[3] / 10.0f, this.k8[iArr4[4]]);
            }
            int i5 = !this.C8 ? 1 : 0;
            int[] iArr5 = this.l8;
            int[] iArr6 = this.L8;
            Z1(i5, 0.0d, iArr5[iArr6[i3]], iArr5[iArr6[1]], iArr5[iArr6[2]], iArr6[3] / 10.0f, this.k8[iArr6[4]]);
            B2(i3);
            boolean z2 = this.C8;
            G0(AudioDevice.STORE.SURRON, z2 ? 1 : 0);
            y0.h.s0(32, z2 ? 1 : 0);
            return;
        }
        if (i2 == 11) {
            q2(0);
            if (this.H9 == 1) {
                this.f15092t.v(AudioDevice.STORE.FREQ_CUT_2WAY.ordinal());
            } else {
                this.f15092t.v(AudioDevice.STORE.FREQ_CUT_5_1CH.ordinal());
            }
            int iV2 = v2(this.H9);
            int i6 = 1;
            while (true) {
                int[][] iArr7 = this.J9;
                int i7 = this.H9;
                if (i6 >= iArr7[i7].length) {
                    break;
                }
                t2(iV2 + i6, this.K9[i7][i6]);
                i6 = i6 + 1 + 1;
            }
            while (true) {
                int[][] iArr8 = this.J9;
                int i8 = this.H9;
                if (i3 >= iArr8[i8].length) {
                    return;
                }
                t2(iV2 + i3, this.K9[i8][i3]);
                i3 = i3 + 1 + 1;
            }
        } else if (i2 == 8) {
            this.f15092t.v(AudioDevice.STORE.CSAUTO_SRS.ordinal());
            this.f15092t.v(AudioDevice.STORE.CSAUTO_FOC.ordinal());
            this.f15092t.v(AudioDevice.STORE.CSAUTO_TRUBASS.ordinal());
            this.f15092t.v(AudioDevice.STORE.CSAUTO_OTHERS.ordinal());
            A2(true);
            int i9 = 0;
            while (true) {
                int[] iArr9 = this.i9;
                if (i9 >= iArr9.length) {
                    A2(false);
                    return;
                } else {
                    E1(i9, iArr9[i9]);
                    i9++;
                }
            }
        } else {
            if (i2 != 9) {
                return;
            }
            this.f15092t.v(AudioDevice.STORE.DLY_MIXER_LVL.ordinal());
            this.f15092t.v(AudioDevice.STORE.DLY_MIXER_PHASE.ordinal());
            this.f15092t.v(AudioDevice.STORE.DLY_MIXER_TAP.ordinal());
            k1(0);
            int i10 = 0;
            int i11 = 0;
            while (true) {
                int[] iArr10 = this.W8;
                if (i10 >= iArr10.length) {
                    break;
                }
                iArr10[i10] = 10;
                y0.h.s0(69, i11, iArr10[i10]);
                i11++;
                i10++;
            }
            int i12 = 0;
            while (true) {
                int[] iArr11 = this.X8;
                if (i12 >= iArr11.length) {
                    break;
                }
                if (i12 == 0) {
                    iArr11[i12] = 1;
                } else {
                    iArr11[i12] = 0;
                }
                y0.h.s0(69, i11, iArr11[i12]);
                i11++;
                i12++;
            }
            int i13 = 0;
            while (true) {
                int[] iArr12 = this.Y8;
                if (i13 >= iArr12.length) {
                    return;
                }
                iArr12[i13] = 0;
                y0.h.s0(69, i11, iArr12[i13]);
                i11++;
                i13++;
            }
        }
    }

    public void G1(int i2) {
        if (i2 != 0) {
            N1(1);
        } else {
            N1(0);
        }
    }

    public void G2() {
        if (this.J8[0] != 0) {
            C0(65536, 0);
        }
        if (this.K8[0] != 0) {
            C0(131072, 0);
        }
        if (this.J8[1] != 0) {
            D0(65536, 0);
        }
        if (this.K8[1] != 0) {
            D0(131072, 0);
        }
    }

    public void H1(int i2, int i3, int i4, double d2, double d3) {
        f fVar = new f();
        synchronized (this) {
            double dR2 = this.m9[0] == 1 ? r2(d3) : d3;
            int i5 = dR2 == 0.0d ? 21 : 2;
            if (i3 == 1) {
                g2(0, 137, this.Z7[i2], fVar.a(1, i5, i4, d2, dR2, 1));
            } else {
                g2(0, 132, this.Z7[i2], fVar.a(0, i5, i4, d2, dR2, 1));
            }
        }
    }

    public final void H2() {
        int i2 = this.S9;
        Log.e("dspmic", "micGain: " + i2);
        byte bA = (byte) (((byte) (((o0.a(i2, -3, 30) / 3) + 1) << 4)) | ((byte) (((byte) T1(3, 4)) & DhcpPacket.DHCP_DOMAIN_NAME)));
        i2(3, 4, bA);
        Log.e("dspmic", String.format("micGain:0x%02X - Reg0004:0x%02X", Integer.valueOf(this.S9), Byte.valueOf(bA)));
    }

    public void I1(boolean z2, int i2) {
        j jVar = new j();
        synchronized (this) {
            try {
                if (!z2) {
                    g2(0, 130, 13, jVar.b(0));
                } else if (i2 == CHANNEL.IN4.f15966a) {
                    g2(0, 130, 13, jVar.b(2));
                } else {
                    g2(0, 130, 13, jVar.b(1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void I2(int i2, int i3) {
        if (i2 >= 0) {
            int[] iArr = this.L9;
            if (i2 >= iArr.length) {
                return;
            }
            int i4 = i3 == 0 ? 0 : 1;
            if (iArr[i2] != i4) {
                iArr[i2] = i4;
                H0(AudioDevice.STORE.SPK_PHASE, iArr);
                y0.h.s0(77, i2, i4);
            }
            B2(true);
            P1(i2, i4);
            B2(false);
        }
    }

    public void J1() {
        V1(0, 0);
        U1(0, 0);
        a.i.a0(10L);
        M1();
        a.i.a0(10L);
        V1(1, 0);
        a.i.a0(10L);
        this.Y9 = true;
        synchronized (this) {
            int iL1 = 0;
            for (int i2 = 0; i2 < 6; i2++) {
                try {
                    iL1 = K1();
                    if (iL1 == 1) {
                        break;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (iL1 != 1) {
                this.Y9 = false;
            }
            for (int i3 = 0; this.Y9 && i3 < 6 && (iL1 = L1()) != 1; i3++) {
            }
            if (iL1 != 1) {
                this.Y9 = false;
            }
        }
        a.i.a0(10L);
        V1(1, 1);
        U1(1, 1);
        a.i.a0(100L);
    }

    public void J2(int i2, int i3) {
        if (i2 >= 0 || i2 < this.L8.length) {
            int iMax = Math.max(0, Math.min(i3, this.l8.length));
            if (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
                int[] iArr = this.L8;
                if (iArr[i2] != iMax) {
                    iArr[i2] = iMax;
                    y0.h.s0(63, i2, iMax);
                    H0(AudioDevice.STORE.STEREO_PAEAM, this.L8);
                }
                int i4 = !this.C8 ? 1 : 0;
                int[] iArr2 = this.l8;
                int[] iArr3 = this.L8;
                Z1(i4, 0.0d, iArr2[iArr3[0]], iArr2[iArr3[1]], iArr2[iArr3[2]], iArr3[3] / 10.0f, this.k8[iArr3[4]]);
            }
        }
    }

    public synchronized int K1() {
        this.M7 = s0.A(App.c(), R.raw.akm7739_pram_table1_ch8, 16);
        this.N7 = s0.A(App.c(), R.raw.akm7739_cram_table1_ch8, 16);
        int iY2 = y2(Na, new int[]{184, 0, 0}, this.M7);
        int[] iArrR1 = R1(114, 0, 2);
        int iJ2 = j2(new int[]{184, 0, 0}, this.M7);
        if (((iJ2 >> 8) & 255) == (iArrR1[0] & 255) && (iJ2 & 255) == (iArrR1[1] & 255)) {
            Log.e("alex", "Write AkmPramTable1 Crc pass.ret:" + iY2);
            int iY3 = y2(Na, new int[]{180, 0, 0}, this.N7);
            int[] iArrR2 = R1(114, 0, 2);
            int iJ3 = j2(new int[]{180, 0, 0}, this.N7);
            if (((iJ3 >> 8) & 255) == (iArrR2[0] & 255) && (iJ3 & 255) == (iArrR2[1] & 255)) {
                Log.e("alex", "Write AkmCramTable1 Crc pass.ret:" + iY3);
                int iY4 = y2(Na, new int[]{178, 0, 0}, this.P7);
                int[] iArrR3 = R1(114, 0, 2);
                int iJ4 = j2(new int[]{178, 0, 0}, this.P7);
                if (((iJ4 >> 8) & 255) == (iArrR3[0] & 255) && (iJ4 & 255) == (iArrR3[1] & 255)) {
                    Log.e("alex", "Write AkmOfregTable1 Crc pass.ret:" + iY4);
                    return 1;
                }
                Log.e("alex", "Write AkmOfregTable1 error--------!!!-----------ret:" + iY4);
                return 0;
            }
            Log.e("alex", "Write AkmCramTable1 error--------!!!-----------ret:" + iY3);
            return 0;
        }
        Log.e("alex", "Write AkmPramTable1 error--------!!!-----------ret:" + iY2);
        return 0;
    }

    public void K2(int i2, int i3) {
        if (i2 < 0 || i2 >= this.H8.length) {
            return;
        }
        b2(i2, i3);
    }

    @Override // module.sound.AudioDevice
    public void L(int i2, int i3) {
        int i4 = this.f15084p * i2;
        int[] iArr = this.f15086q;
        int i5 = i4 + 2;
        if (iArr.length <= i5) {
            return;
        }
        iArr[i4] = i3;
        int i6 = iArr[i4 + 1];
        if (i6 < this.h8.length) {
            n2(i2, iArr[i4], iArr[i5], i6);
        }
        super.L(i2, i3);
    }

    public synchronized int L1() {
        this.M7 = s0.A(App.c(), R.raw.akm7739_pram_table2_ch8, 16);
        this.N7 = s0.A(App.c(), R.raw.akm7739_cram_table2_ch8, 16);
        int iY2 = y2(Na, new int[]{185, 0, 0}, this.M7);
        int[] iArrR1 = R1(114, 0, 2);
        int iJ2 = j2(new int[]{185, 0, 0}, this.M7);
        if (((iJ2 >> 8) & 255) == (iArrR1[0] & 255) && (iJ2 & 255) == (iArrR1[1] & 255)) {
            Log.e("alex", "Write AkmPramTable2 Crc pass.ret:" + iY2);
            int iY3 = y2(Na, new int[]{181, 0, 0}, this.N7);
            int[] iArrR2 = R1(114, 0, 2);
            int iJ3 = j2(new int[]{181, 0, 0}, this.N7);
            if (((iJ3 >> 8) & 255) == (iArrR2[0] & 255) && (iJ3 & 255) == (iArrR2[1] & 255)) {
                Log.e("alex", "Write AkmCramTable2 Crc pass.ret:" + iY3);
                int iY4 = y2(Na, new int[]{179, 0, 0}, this.O7);
                int[] iArrR3 = R1(114, 0, 2);
                int iJ4 = j2(new int[]{179, 0, 0}, this.O7);
                if (((iJ4 >> 8) & 255) == (iArrR3[0] & 255) && (iJ4 & 255) == (iArrR3[1] & 255)) {
                    Log.e("alex", "Write AkmOfregTable2 Crc pass.ret:" + iY4);
                    return 1;
                }
                Log.e("alex", "Write AkmOfregTable2 Crc error--------!!!-----------ret:" + iY4);
                return 0;
            }
            Log.e("alex", "Write AkmCramTable2 Crc error--------!!!-----------ret:" + iY3);
            return 0;
        }
        Log.e("alex", "Write AkmPramTable2 Crc error--------!!!-----------ret:" + iY2);
        return 0;
    }

    public void L2(int i2, int i3) {
        int i4 = i2;
        if (i4 > 100) {
            i4 = 50;
        }
        int i5 = i3 <= 100 ? i3 : 50;
        int[] iArr = this.M8;
        iArr[0] = i4;
        iArr[1] = i5;
        double d2 = i4;
        double d3 = i5;
        int iSqrt = (int) Math.sqrt(Math.pow(d2, 2.0d) + Math.pow(d3, 2.0d));
        double d4 = 100 - i4;
        int iSqrt2 = (int) Math.sqrt(Math.pow(d4, 2.0d) + Math.pow(d3, 2.0d));
        double d5 = 100 - i5;
        int iSqrt3 = (int) Math.sqrt(Math.pow(d2, 2.0d) + Math.pow(d5, 2.0d));
        int iSqrt4 = (int) Math.sqrt(Math.pow(d4, 2.0d) + Math.pow(d5, 2.0d));
        int i6 = iSqrt < iSqrt2 ? iSqrt : iSqrt2;
        int i7 = iSqrt3 < iSqrt4 ? iSqrt3 : iSqrt4;
        if (i6 >= i7) {
            i6 = i7;
        }
        int i8 = iSqrt - i6;
        int i9 = iSqrt2 - i6;
        int i10 = iSqrt3 - i6;
        int i11 = iSqrt4 - i6;
        int i12 = i8 > i9 ? i8 : i9;
        int i13 = i10 > i11 ? i10 : i11;
        if (i12 <= i13) {
            i12 = i13;
        }
        int i14 = ((i12 - i8) * 100) / BluetoothClass.Device.COMPUTER_HANDHELD_PC_PDA;
        int i15 = ((i12 - i9) * 100) / BluetoothClass.Device.COMPUTER_HANDHELD_PC_PDA;
        int i16 = ((i12 - i10) * 100) / BluetoothClass.Device.COMPUTER_HANDHELD_PC_PDA;
        int i17 = ((i12 - i11) * 100) / BluetoothClass.Device.COMPUTER_HANDHELD_PC_PDA;
        B2(true);
        j1(101, i14);
        j1(102, i15);
        j1(103, i16);
        j1(104, i17);
        j1(106, i14);
        j1(107, i15);
        j1(108, i14);
        j1(109, i15);
        B2(false);
        H0(AudioDevice.STORE.SURR_FIELD, this.M8);
        y0.h.s0(70, i4, i5);
    }

    @Override // module.sound.AudioDevice
    public void M(int i2, int i3) {
        int i4 = this.f15084p * i2;
        int i5 = i4 + 1;
        int[] iArr = this.f15086q;
        if (iArr.length <= i5 + 1) {
            return;
        }
        iArr[i5] = i3;
        n2(i2, iArr[i4], iArr[i4 + 2], iArr[i5]);
        super.M(i2, i3);
    }

    public void M1() {
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int[] iArr = this.I7;
            int i5 = 1;
            if (i4 >= iArr.length) {
                break;
            }
            int i6 = iArr[i4];
            if (i6 == 0) {
                i5 = iArr[i4 + 1] & (-4);
            } else if (i6 != 163) {
                i5 = iArr[i4 + 1];
            } else {
                int i7 = this.U9;
                if (i7 == 1) {
                    i5 = 6;
                } else if (i7 == 2) {
                    i5 = 7;
                }
            }
            i2(0, iArr[i4], i5);
            i4 += 2;
        }
        int i8 = 0;
        while (true) {
            int[] iArr2 = this.J7;
            if (i8 >= iArr2.length) {
                break;
            }
            i2(1, iArr2[i8], iArr2[i8] != 0 ? iArr2[i8 + 1] : iArr2[i8 + 1] & (-8));
            i8 += 2;
        }
        int i9 = 0;
        while (true) {
            int[] iArr3 = this.K7;
            if (i9 >= iArr3.length) {
                break;
            }
            if (iArr3[i9] == 515) {
                int i10 = this.U9;
                if (i10 == 1) {
                    i2 = 10;
                } else {
                    i2 = i10 == 2 ? 14 : 2;
                }
            } else {
                i2 = iArr3[i9 + 1];
            }
            i2(2, iArr3[i9], i2);
            i9 += 2;
        }
        while (true) {
            int[] iArr4 = this.L7;
            if (i3 >= iArr4.length) {
                return;
            }
            i2(3, iArr4[i3], iArr4[i3] != 2 ? iArr4[i3 + 1] : iArr4[i3 + 1] & (-2));
            i3 += 2;
        }
    }

    public void M2(int i2) {
        boolean z2 = pt.W != 0;
        if (i2 == 0) {
            if (z2) {
                L2(75, 25);
                return;
            } else {
                L2(25, 25);
                return;
            }
        }
        if (i2 == 1) {
            if (z2) {
                L2(25, 25);
                return;
            } else {
                L2(75, 25);
                return;
            }
        }
        if (i2 == 2) {
            L2(50, 75);
        } else if (i2 != 3) {
            L2(50, 50);
        } else {
            L2(50, 50);
        }
    }

    @Override // module.sound.AudioDevice
    public void N0() {
        g gVar = new g();
        this.f15057b0 = Math.max(0, Math.min(this.f15057b0, 10));
        Log.e("alex", "beepVolume: " + this.f15057b0);
        synchronized (this) {
            g2(1, 128, 434, new int[]{gVar.a(this.V9[this.f15057b0], 0)});
            g2(1, 128, 569, new int[]{gVar.a(this.V9[this.f15057b0], 0)});
        }
    }

    public void N1(int i2) {
        synchronized (this) {
            try {
                if (i2 != 0) {
                    z2();
                    c2(0, 39, 1);
                } else {
                    c2(0, 39, 0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int N2(int i2) {
        int iMax = Math.max(0, Math.min(i2, AudioDevice.G0.length - 1));
        return iMax == 0 ? this.V7[iMax] : this.V7[iMax] + l2(iMax);
    }

    @Override // module.sound.AudioDevice
    public void O(int i2, int i3) {
        int i4 = this.f15084p * i2;
        int i5 = i4 + 2;
        int[] iArr = this.f15086q;
        if (iArr.length <= i5) {
            return;
        }
        iArr[i5] = i3;
        int i6 = iArr[i4 + 1];
        if (i6 < this.h8.length) {
            n2(i2, iArr[i4], iArr[i5], i6);
        }
        super.O(i2, i3);
    }

    public void O1(int i2, double d2, double d3) {
        new j();
        e eVar = new e();
        g gVar = new g();
        synchronized (this) {
            g2(0, 128, 7, new int[]{eVar.a(d2)});
            g2(0, 128, 10, new int[]{eVar.a(d3)});
            if (d2 > -145.0d) {
                int i3 = this.R9;
                if (i3 > 0) {
                    if (y0.f.Q0 != 0 && y0.f.T0 == 0) {
                        g2(0, 128, 3, new int[]{gVar.a(-145.0d, 0)});
                        g2(0, 128, 1, new int[]{gVar.a(-145.0d, 0)});
                    } else if (i3 == 1) {
                        g2(0, 128, 3, new int[]{gVar.a(0.0d, 0)});
                        g2(0, 128, 1, new int[]{gVar.a(0.0d, 0)});
                    }
                }
            } else if (this.R9 > 0) {
                g2(0, 128, 1, new int[]{gVar.a(-145.0d, 0)});
                g2(0, 128, 3, new int[]{gVar.a(-145.0d, 0)});
            }
        }
    }

    public int O2(int i2, int[] iArr) {
        int iMax = Math.max(0, Math.min(i2, iArr.length - 1));
        return iMax == 0 ? iArr[iMax] : iArr[iMax] + l2(iMax);
    }

    public void P1(int i2, int i3) {
        k kVar = new k();
        if (i2 < 0 || i2 >= this.E8.length) {
            return;
        }
        synchronized (this) {
            g2(1, 128, this.e8[i2], new int[]{kVar.a(0.0d, i3)});
        }
    }

    public void Q1(int i2, int i3) {
        e eVar = new e();
        if (i2 < 0 || i2 >= this.E8.length) {
            return;
        }
        synchronized (this) {
            g2(1, 128, this.d8[i2], new int[]{eVar.a(i3)});
        }
    }

    @Override // module.sound.AudioDevice
    public void R0(boolean z2) {
        super.R0(z2);
        if (z2 || !this.p9) {
            return;
        }
        this.p9 = false;
        int i2 = 0;
        while (true) {
            int[] iArr = this.E8;
            if (i2 >= iArr.length) {
                i2(3, 20, 2);
                y0.h.X(16, false);
                this.P8 = 0;
                return;
            }
            Q1(i2, this.c8[iArr[i2]]);
            i2++;
        }
    }

    public int[] R1(int i2, int i3, int i4) {
        int[] iArr = new int[i4];
        return this.w8.e(i4, Na, false, i2, s0.c(i3, 1), s0.c(i3, 0));
    }

    public synchronized int[] S1(int i2, int i3, int i4, int i5) {
        int[] iArr;
        int i6 = i5 * 4;
        int[] iArrE = new int[i6];
        iArr = new int[i5];
        if (i2 != 0) {
            iArrE = this.w8.e(i6, Na, false, i3, s0.c(i4, 1), s0.c(i4, 0));
        }
        for (int i7 = 0; i7 < i5; i7++) {
            int i8 = i7 * 4;
            iArr[i7] = ((iArrE[i8 + 0] << 24) & (-16777216)) + ((iArrE[i8 + 1] << 16) & Spanned.SPAN_PRIORITY) + ((iArrE[i8 + 2] << 8) & 65280) + (iArrE[i8 + 3] & 255);
        }
        return iArr;
    }

    public int T1(int i2, int i3) {
        return R1(i2 + 64, i3, 1)[0] & 255;
    }

    @Override // module.sound.AudioDevice
    public boolean U(int i2, y.b bVar) {
        boolean z2 = true;
        if (i2 == 9) {
            int[] iArr = this.f15086q;
            for (int i3 = 0; i3 < this.f15072j; i3++) {
                r1(bVar, i2, i3, iArr[(this.f15084p * i3) + 1] + x0(i3));
            }
        } else if (i2 == 10) {
            r1(bVar, i2, this.f15074k);
        } else if (i2 == 18) {
            int[] iArr2 = this.f15086q;
            for (int i4 = 0; i4 < this.f15072j; i4++) {
                r1(bVar, i2, i4, iArr2[this.f15084p * i4]);
            }
        } else if (i2 == 20) {
            int[] iArr3 = this.f15086q;
            for (int i5 = 0; i5 < this.f15072j; i5++) {
                r1(bVar, i2, i5, iArr3[(this.f15084p * i5) + 2] + y0(i5));
            }
        } else if (i2 == 53) {
            int i6 = 0;
            while (true) {
                int[] iArr4 = this.E8;
                if (i6 >= iArr4.length) {
                    break;
                }
                r1(bVar, i2, i6, iArr4[i6]);
                i6++;
            }
        } else if (i2 == 75) {
            r1(bVar, i2, this.H9);
        } else if (i2 == 77) {
            int i7 = 0;
            while (true) {
                int[] iArr5 = this.L9;
                if (i7 >= iArr5.length) {
                    break;
                }
                r1(bVar, i2, i7, iArr5[i7]);
                i7++;
            }
        } else if (i2 == 90) {
            r1(bVar, i2, this.U9);
        } else if (i2 == 29) {
            r1(bVar, i2, 65536, this.J8[1]);
            r1(bVar, i2, 131072, this.K8[1]);
        } else if (i2 == 30) {
            r1(bVar, i2, 65536, this.J8[0]);
            r1(bVar, i2, 131072, this.K8[0]);
        } else if (i2 == 62) {
            r1(bVar, i2, this.F8);
        } else if (i2 != 63) {
            switch (i2) {
                case 32:
                    r1(bVar, i2, this.C8 ? 1 : 0);
                    break;
                case 33:
                    r1(bVar, i2, this.Z9);
                    break;
                case 34:
                    int i8 = 0;
                    while (true) {
                        int[] iArr6 = this.H8;
                        if (i8 < iArr6.length) {
                            r1(bVar, i2, i8 + 100, iArr6[i8]);
                            i8++;
                        }
                        break;
                    }
                    break;
                default:
                    switch (i2) {
                        case 68:
                            int[] iArr7 = new int[21];
                            int[] iArr8 = this.j9;
                            System.arraycopy(iArr8, 0, iArr7, 0, iArr8.length);
                            int[] iArr9 = this.k9;
                            System.arraycopy(iArr9, 0, iArr7, 2, iArr9.length);
                            int[] iArr10 = this.l9;
                            System.arraycopy(iArr10, 0, iArr7, 8, iArr10.length);
                            int[] iArr11 = this.m9;
                            System.arraycopy(iArr11, 0, iArr7, 14, iArr11.length);
                            for (int i9 = 0; i9 < 21; i9++) {
                                r1(bVar, i2, i9, iArr7[i9]);
                            }
                            break;
                        case 69:
                            int i10 = 0;
                            int i11 = 0;
                            while (true) {
                                int[] iArr12 = this.W8;
                                if (i10 >= iArr12.length) {
                                    int i12 = 0;
                                    while (true) {
                                        int[] iArr13 = this.X8;
                                        if (i12 >= iArr13.length) {
                                            int i13 = 0;
                                            while (true) {
                                                int[] iArr14 = this.Y8;
                                                if (i13 < iArr14.length) {
                                                    r1(bVar, i2, i11, iArr14[i13]);
                                                    i11++;
                                                    i13++;
                                                }
                                            }
                                        } else {
                                            r1(bVar, i2, i11, iArr13[i12]);
                                            i11++;
                                            i12++;
                                        }
                                    }
                                } else {
                                    r1(bVar, i2, i11, iArr12[i10]);
                                    i11++;
                                    i10++;
                                }
                                break;
                            }
                            break;
                        case 70:
                            int[] iArr15 = this.M8;
                            r1(bVar, i2, iArr15[0], iArr15[1]);
                            break;
                        default:
                            switch (i2) {
                                case 83:
                                    r1(bVar, i2, this.I9);
                                    break;
                                case 84:
                                    int iV2 = v2(this.H9);
                                    int i14 = 0;
                                    while (true) {
                                        int[][] iArr16 = this.J9;
                                        int i15 = this.H9;
                                        if (i14 < iArr16[i15].length) {
                                            r1(bVar, i2, iV2 + i14, iArr16[i15][i14]);
                                            i14++;
                                        }
                                        break;
                                    }
                                    break;
                                case 85:
                                    r1(bVar, i2, this.T9 ? 1 : 0);
                                    break;
                                default:
                                    z2 = false;
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            int[] iArr17 = this.L8;
            if (iArr17 != null && iArr17.length > 0) {
                int i16 = 0;
                while (true) {
                    int[] iArr18 = this.L8;
                    if (i16 >= iArr18.length) {
                        break;
                    }
                    r1(bVar, i2, i16, iArr18[i16]);
                    i16++;
                }
            }
        }
        return z2 ? z2 : super.U(i2, bVar);
    }

    public void U1(int i2, int i3) {
        byte bT1 = (byte) T1(1, 0);
        i2(1, 0, (byte) (i3 != 0 ? bT1 | 7 : bT1 & (-8)));
        byte bT2 = (byte) T1(3, 2);
        i2(3, 2, (byte) (i2 != 0 ? bT2 | 1 : bT2 & (-2)));
    }

    public void V1(int i2, int i3) {
        byte bT1 = (byte) T1(0, 0);
        byte b2 = (byte) (i2 != 0 ? bT1 | 2 : bT1 & (-3));
        i2(0, 0, (byte) (i3 != 0 ? b2 | 1 : b2 & (-2)));
    }

    @Override // module.sound.AudioDevice
    public void W0() {
        boolean z2;
        super.W0();
        Log.e("C7739CH8", getClass().getSimpleName() + "  setup by alex");
        this.M9 = false;
        this.N9 = true;
        ToolsJni.cmd_251_Normal_Io_Set(0, 0);
        a.i.a0(140L);
        ToolsJni.cmd_251_Normal_Io_Set(0, 1);
        a.i.a0(20L);
        this.Y9 = true;
        int i2 = 0;
        do {
            if (!this.Y9) {
                int i3 = i2 + 1;
                try {
                    Thread.sleep(520L);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
                i2 = i3;
            }
            byte bT1 = (byte) T1(0, 768);
            if (bT1 == 57) {
                this.Y9 = true;
            } else {
                this.Y9 = false;
            }
            Log.e("alex", " Device ID :  " + ((int) bT1));
            z2 = this.Y9;
            if (z2) {
                break;
            }
        } while (i2 < 4);
        if (!z2) {
            return;
        }
        J1();
        if (!this.Y9) {
            return;
        }
        this.M9 = true;
        w0(this.f15074k);
        o2(this.f15086q);
        l(this.f15064f ? 1 : 0);
        a(u0.b.D);
        A1(y0.f.C0, true);
        int i4 = 0;
        while (true) {
            int[] iArr = this.E8;
            if (i4 >= iArr.length) {
                break;
            }
            a1(i4, iArr[i4]);
            i4++;
        }
        int i5 = 0;
        while (true) {
            int[] iArr2 = this.L9;
            if (i5 >= iArr2.length) {
                break;
            }
            I2(i5, iArr2[i5]);
            i5++;
        }
        int i6 = 0;
        while (true) {
            int[] iArr3 = this.H8;
            if (i6 >= iArr3.length) {
                int[] iArr4 = this.J8;
                B0(65536, iArr4[0], iArr4[1]);
                int[] iArr5 = this.K8;
                B0(131072, iArr5[0], iArr5[1]);
                int i7 = !this.C8 ? 1 : 0;
                int[] iArr6 = this.l8;
                int[] iArr7 = this.L8;
                Z1(i7, 0.0d, iArr6[iArr7[0]], iArr6[iArr7[1]], iArr6[iArr7[2]], iArr7[3] / 10.0f, this.k8[iArr7[4]]);
                q2(0);
                s2(this.H9);
                k1(this.Z9);
                E1(0, this.j9[0]);
                E1(1, this.j9[1]);
                E1(2, this.k9[0]);
                E1(5, 1);
                E1(3, this.k9[1]);
                E1(6, 1);
                E1(4, this.k9[2]);
                E1(7, 1);
                E1(18, this.m9[4]);
                E1(19, this.m9[5]);
                E1(20, this.m9[6]);
                E1(8, this.l9[0]);
                E1(9, this.l9[1]);
                E1(10, this.l9[2]);
                E1(11, 1);
                E1(12, 1);
                E1(13, 1);
                E1(17, this.m9[3]);
                E1(16, this.m9[2]);
                E1(14, this.m9[0]);
                E1(15, this.m9[1]);
                D2();
                C2(0);
                e eVar = new e();
                synchronized (this) {
                    g2(1, 128, 746, new int[]{eVar.a(0.0d)});
                }
                w2();
                N0();
                this.N9 = false;
                m(7, y0.f.f18079w0[7]);
                g gVar = new g();
                synchronized (this) {
                    g2(0, 128, 20, new int[]{gVar.a(0.0d, 0)});
                    g2(0, 128, 22, new int[]{gVar.a(0.0d, 0)});
                    g2(0, 128, 351, new int[]{eVar.a(0.0d)});
                    g2(0, 128, 83, new int[]{eVar.a(0.0d)});
                    g2(1, 128, 436, new int[]{gVar.a(0.0d, 0)});
                    g2(1, 128, 571, new int[]{gVar.a(0.0d, 0)});
                    g2(0, 128, 19, new int[]{gVar.a(0.0d, 0)});
                    g2(0, 128, 21, new int[]{gVar.a(0.0d, 0)});
                }
                return;
            }
            K2(i6 + 100, iArr3[i6]);
            i6++;
        }
    }

    public void W1(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        new j();
        l lVar = new l();
        int[] iArr = this.W8;
        int length = i2 % iArr.length;
        int i9 = 69;
        if (i2 < iArr.length) {
            if (iArr[length] != i3) {
                int iMax = Math.max(0, Math.min(i3, 10));
                this.W8[length] = iMax;
                y0.h.s0(69, i2, iMax);
                H0(AudioDevice.STORE.DLY_MIXER_LVL, this.W8);
            }
        } else if (i2 < iArr.length * 2) {
            int[] iArr2 = this.X8;
            if (iArr2[length] != i3) {
                iArr2[length] = i3;
                y0.h.s0(69, i2, i3);
                H0(AudioDevice.STORE.DLY_MIXER_PHASE, this.X8);
            }
        } else if (i2 < iArr.length * 3) {
            int[] iArr3 = this.Y8;
            if (iArr3[length] != i3) {
                iArr3[length] = i3;
                y0.h.s0(69, i2, i3);
                H0(AudioDevice.STORE.DLY_MIXER_TAP, this.Y8);
            }
        }
        synchronized (this) {
            int[] iArr4 = this.W8;
            if (i2 < iArr4.length * 2) {
                if (length == 0) {
                    i8 = this.S8[iArr4[length]];
                    i7 = 75;
                } else {
                    i9 = (length + 69) - 1;
                    i7 = (length + 75) - 1;
                    i8 = this.T8[iArr4[length]];
                }
                if (i2 == iArr4.length) {
                    B2(true);
                }
                double d2 = i8;
                g2(0, 128, i9, new int[]{lVar.a(d2, this.X8[length])});
                g2(0, 128, i7, new int[]{lVar.a(d2, this.X8[length])});
                if (i2 == this.W8.length) {
                    B2(false);
                }
            } else if (i2 < iArr4.length * 3) {
                if (length == 0) {
                    i5 = 8;
                    i6 = this.U8[this.Y8[0]];
                    i4 = 1;
                } else {
                    i4 = (length + 1) - 1;
                    i5 = (length + 8) - 1;
                    i6 = this.Y8[length] + this.V8[length];
                }
                h2(0, 144, i4, new int[]{499 - i6});
                h2(0, 144, i5, new int[]{999 - i6});
            }
        }
    }

    public void X1(int i2, int i3, int i4, int i5, int i6) {
        new j();
        l lVar = new l();
        if (i2 >= this.W8.length) {
            return;
        }
        synchronized (this) {
            int i7 = i2 + 69;
            int i8 = i2 + 75;
            if (i2 != 0) {
                i7--;
                i8--;
            }
            double d2 = i4;
            g2(0, 128, i7, new int[]{lVar.a(d2, i3)});
            g2(0, 128, i8, new int[]{lVar.a(d2, i3)});
            int i9 = i2 + 1;
            int i10 = i2 + 8;
            if (i2 != 0) {
                i9--;
                i10--;
            }
            h2(0, 144, i9, new int[]{499 - i5});
            h2(0, 144, i10, new int[]{999 - i5});
        }
    }

    public int Y1(int i2) {
        h hVar = new h();
        synchronized (this) {
            g2(0, 128, 476, new int[]{((i2 + 456) << 16) & (-65536)});
        }
        a.i.a0(1L);
        return hVar.a((S1(1, 118, 0, 1)[0] >> 8) & (-1));
    }

    public void Z1(int i2, double d2, double d3, double d4, double d5, double d6, int i3) {
        j jVar = new j();
        i iVar = new i();
        synchronized (this) {
            try {
                if (i2 != 0) {
                    g2(0, 129, 67, jVar.a(1));
                } else {
                    g2(0, 129, 67, jVar.a(0));
                    g2(0, 128, 41, new int[]{iVar.c(-6.0d)});
                    g2(0, 128, 42, new int[]{iVar.g(d3)});
                    g2(0, 128, 53, new int[]{iVar.d(d4)});
                    g2(0, 128, 66, new int[]{iVar.b(d5)});
                    g2(0, 128, 65, new int[]{iVar.e(d6)});
                    g2(0, 128, 64, new int[]{iVar.f(d6)});
                    int[] iArrA = iVar.a(1, i3, 0.70711d, 1);
                    g2(0, 132, 43, iArrA);
                    g2(0, 132, 48, iArrA);
                    int[] iArrA2 = iVar.a(0, i3, 0.70711d, 1);
                    g2(0, 132, 54, iArrA2);
                    g2(0, 132, 59, iArrA2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0099  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // y0.e
    public void a(int i2) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String name;
        Class cls;
        g.g gVar;
        if (h0.c.G == 1) {
            i2 = 2;
        }
        int i3 = u0.b.E;
        if (i3 >= 0) {
            i2 = i3;
        }
        this.f15076l = i2;
        int i4 = this.f15060d.get(i2) & 15;
        if (i4 < 0) {
            i4 = CHANNEL.IN1.f15966a;
        }
        boolean z6 = i4 == CHANNEL.IN1.f15966a;
        d4 d4Var = k4.f16510d;
        if (d4Var == null || !d4Var.l3()) {
            z2 = false;
            z3 = z6;
        } else {
            z2 = true;
            z3 = false;
        }
        if (!z2 && i2 == 1 && (gVar = g.e.f2290a) != null && ((Chip) gVar).N()) {
            z2 = true;
            z3 = false;
        }
        boolean z7 = z3;
        boolean z8 = z3;
        if (this.f15098w) {
            if (i2 == 2) {
                z7 = false;
            } else {
                if (!z3) {
                    boolean z9 = !z2;
                    z4 = z3 ? 1 : 0;
                    z5 = z9;
                }
                name = AudioManager.class.getName();
                cls = Boolean.TYPE;
                if (d0.c(name, "setVoiceSwitch2iis", cls) != null) {
                    d0.e(AudioManager.class.getName(), this.B8, "setVoiceSwitch2iis", new Class[]{cls}, Boolean.valueOf(z5));
                    d0.e(AudioManager.class.getName(), this.B8, "setAudioSwitch2iis", new Class[]{cls}, Boolean.valueOf(z5));
                } else {
                    String name2 = AudioManager.class.getName();
                    AudioManager audioManager = this.B8;
                    Class cls2 = Integer.TYPE;
                    d0.e(name2, audioManager, "setWiredDeviceConnectionState", new Class[]{cls2, cls2, String.class, String.class}, 8, Integer.valueOf(!z5), ProxyProperties.LOCAL_EXCL_LIST, ProxyProperties.LOCAL_EXCL_LIST);
                }
                z8 = z4;
            }
            z4 = z7 ? 1 : 0;
            z5 = z7;
            name = AudioManager.class.getName();
            cls = Boolean.TYPE;
            if (d0.c(name, "setVoiceSwitch2iis", cls) != null) {
                d0.e(AudioManager.class.getName(), this.B8, "setVoiceSwitch2iis", new Class[]{cls}, Boolean.valueOf(z5));
                d0.e(AudioManager.class.getName(), this.B8, "setAudioSwitch2iis", new Class[]{cls}, Boolean.valueOf(z5));
            } else {
                String name3 = AudioManager.class.getName();
                AudioManager audioManager2 = this.B8;
                Class cls3 = Integer.TYPE;
                d0.e(name3, audioManager2, "setWiredDeviceConnectionState", new Class[]{cls3, cls3, String.class, String.class}, 8, Integer.valueOf(!z5), ProxyProperties.LOCAL_EXCL_LIST, ProxyProperties.LOCAL_EXCL_LIST);
            }
            z8 = z4;
        }
        I1(z8, i4);
        F1(i4);
        int i5 = y0.f.f18085z0[i2];
        if (i5 < 0 || i5 >= 48) {
            return;
        }
        m(i5, y0.f.f18079w0[i5]);
    }

    @Override // module.sound.AudioDevice
    public void a1(int i2, int i3) {
        if (p2(i2, o0.a(i3, 0, 20))) {
            super.a1(i2, i3);
        }
    }

    public void a2(int i2) {
        synchronized (this) {
            try {
                if (i2 != 0) {
                    c2(0, 67, 1);
                } else {
                    c2(0, 67, 0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b2(int i2, int i3) {
        int i4 = (i3 * 768) / 100;
        new d();
        synchronized (this) {
            if (i2 >= 0) {
                if (i2 < this.H8.length) {
                    h2(1, 144, this.f8[i2], new int[]{(this.g8[i2] - 1) - i4});
                }
            }
        }
    }

    @Override // module.sound.AudioDevice
    public int[] c1() {
        int i2;
        if (!this.f15062e) {
            return null;
        }
        int[] iArr = new int[9];
        boolean z2 = false;
        for (int i3 = 0; i3 < 9; i3++) {
            iArr[i3] = Y1(i3);
            z2 = z2 || iArr[i3] > -140;
        }
        boolean z3 = z2 || e0();
        if ((Configure.Property.BLUETOOTH_TYPE.d(0) == 7 && ((i2 = u0.b.D) == 3 || i2 == 2)) || u0.b.D == 1) {
            z3 = true;
        }
        if (this.J) {
            if (z3) {
                if (this.p9) {
                    this.p9 = false;
                    int i4 = 0;
                    while (true) {
                        int[] iArr2 = this.E8;
                        if (i4 >= iArr2.length) {
                            break;
                        }
                        Q1(i4, this.c8[iArr2[i4]]);
                        i4++;
                    }
                    i2(3, 20, 2);
                    y0.h.X(16, false);
                }
                this.P8 = 0;
            } else {
                int i5 = this.P8;
                if (i5 < 7) {
                    this.P8 = i5 + 1;
                }
                if (this.P8 == 6) {
                    this.p9 = true;
                    for (int i6 = 0; i6 < this.E8.length; i6++) {
                        Q1(i6, this.c8[0]);
                    }
                    i2(3, 20, 50);
                    y0.h.X(16, true);
                }
            }
        }
        int[] iArr3 = new int[9];
        for (int i7 = 0; i7 < 9; i7++) {
            iArr3[i7] = iArr[i7] + 145;
            iArr3[i7] = (iArr3[i7] * 255) / 145;
            iArr3[i7] = o0.a(iArr3[i7], 0, 255);
        }
        return iArr3;
    }

    public void c2(int i2, int i3, int i4) {
        j jVar = new j();
        B2(true);
        synchronized (this) {
            try {
                if (i4 != 0) {
                    g2(i2, 129, i3, jVar.a(0));
                } else {
                    g2(i2, 129, i3, jVar.a(1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        B2(false);
    }

    public void d2(double d2) {
        e eVar = new e();
        synchronized (this) {
            g2(0, 128, 26, new int[]{eVar.a(d2)});
        }
    }

    public void e2(double d2) {
        e eVar = new e();
        synchronized (this) {
            g2(0, 128, 16, new int[]{eVar.a(d2)});
        }
    }

    public synchronized int f2(int i2, int i3, int[] iArr) {
        return y2(Na, new int[]{i2, s0.c(i3, 1), s0.c(i3, 0)}, iArr);
    }

    public synchronized int g2(int i2, int i3, int i4, int[] iArr) {
        if (!this.M9) {
            return 0;
        }
        int[] iArr2 = new int[iArr.length * 4];
        for (int i5 = 0; i5 < iArr.length; i5++) {
            int i6 = i5 * 4;
            iArr2[i6 + 0] = (iArr[i5] >> 24) & 255;
            iArr2[i6 + 1] = (iArr[i5] >> 16) & 255;
            iArr2[i6 + 2] = (iArr[i5] >> 8) & 255;
            iArr2[i6 + 3] = iArr[i5] & 255;
        }
        y2(Na, new int[]{i3, (i4 >> 8) & 255, i4 & 255}, iArr2);
        return i2 == 0 ? y2(Na, new int[]{164}, 0, 0) : y2(Na, new int[]{165}, 0, 0);
    }

    public synchronized int h2(int i2, int i3, int i4, int[] iArr) {
        if (!this.M9) {
            return 0;
        }
        int[] iArr2 = new int[iArr.length * 4];
        for (int i5 = 0; i5 < iArr.length; i5++) {
            int i6 = i5 * 4;
            iArr2[i6 + 0] = (iArr[i5] >> 24) & 255;
            iArr2[i6 + 1] = (iArr[i5] >> 16) & 255;
            iArr2[i6 + 2] = (iArr[i5] >> 8) & 255;
            iArr2[i6 + 3] = iArr[i5] & 255;
        }
        y2(Na, new int[]{i3, (i4 >> 8) & 255, i4 & 255}, iArr2);
        return i2 == 0 ? y2(Na, new int[]{162}, 0, 0) : y2(Na, new int[]{163}, 0, 0);
    }

    public int i2(int i2, int i3, int i4) {
        return f2(i2 + 192, i3, new int[]{i4});
    }

    @Override // module.sound.AudioDevice, y0.e
    public void j(int[] iArr) {
    }

    @Override // module.sound.AudioDevice
    public int j0(int i2) {
        int i3 = this.f15060d.get(i2);
        if (i3 < 0) {
            i3 = CHANNEL.IN1.f15966a;
        }
        return i3 == CHANNEL.IN1.f15966a ? 1 : 0;
    }

    @Override // module.sound.AudioDevice
    public void j1(int i2, int i3) {
        Log.e("C7739CH8", "surroundField 1 index: " + i2 + " level: " + i3);
        int i4 = (i3 > 100 || i3 < 0) ? 0 : i3;
        if (i2 < 100 || i2 >= 108) {
            return;
        }
        int i5 = i2 - 100;
        int[] iArr = this.H8;
        boolean z2 = i4 != iArr[i5];
        iArr[i5] = i4;
        Log.e("C7739CH8", "surroundField 1 index: " + i5 + " level: " + i3 + " changed: " + z2);
        b2(i5, i4);
        if (z2) {
            H0(AudioDevice.STORE.SURRLEVEL, this.H8);
            super.j1(i5 + 100, i4);
        }
    }

    public int j2(int[] iArr, int... iArr2) {
        int i2 = 0;
        for (int i3 : iArr) {
            i2 ^= ((byte) (i3 & 255)) << 8;
            for (int i4 = 0; i4 < 8; i4++) {
                i2 = ((i2 & 32768) != 0 ? (i2 << 1) ^ 4129 : i2 << 1) & 65535;
            }
        }
        for (int i5 : iArr2) {
            i2 = (((byte) (i5 & 255)) << 8) ^ i2;
            for (int i6 = 0; i6 < 8; i6++) {
                i2 = ((i2 & 32768) != 0 ? (i2 << 1) ^ 4129 : i2 << 1) & 65535;
            }
        }
        return i2;
    }

    @Override // module.sound.AudioDevice
    public void k1(int i2) {
        new j();
        int i3 = i2 > 2 ? 0 : i2;
        if (i3 == 0) {
            c2(0, 81, 0);
            a.f.p().t(LogType.AUDIO, String.format(" 关闭混响------", new Object[0]));
        } else if (i3 == 1) {
            c2(0, 81, 1);
            a.f.p().t(LogType.AUDIO, String.format("进入混响  1--- ", new Object[0]));
            X1(0, this.X8[0], this.S8[this.W8[0]], this.U8[this.Y8[0]], 0);
            X1(2, 0, this.S8[4], 0, 0);
            X1(3, 0, this.S8[0], 0, 0);
            X1(4, 0, this.S8[0], 0, 0);
            X1(5, 0, this.S8[0], 0, 0);
            X1(6, 0, this.S8[0], 0, 0);
        } else if (i3 == 2) {
            c2(0, 81, 1);
            a.f.p().t(LogType.AUDIO, String.format("进入混响  2--- ", new Object[0]));
            X1(1, this.X8[1], this.T8[this.W8[1]], this.V8[1] + this.Y8[1], 0);
            X1(2, this.X8[2], this.T8[this.W8[2]], this.V8[2] + this.Y8[2], 0);
            X1(3, this.X8[3], this.T8[this.W8[3]], this.Y8[3] + this.V8[3], 0);
            X1(4, this.X8[4], this.T8[this.W8[4]], this.V8[4] + this.Y8[4], 0);
            X1(5, this.X8[5], this.T8[this.W8[5]], this.Y8[5] + this.V8[5], 0);
            X1(6, this.X8[6], this.T8[this.W8[6]], this.Y8[6] + this.V8[6], 0);
        }
        if (this.Z9 == i3) {
            return;
        }
        this.Z9 = i3;
        super.k1(i3);
        int i4 = this.Z9;
        if (i4 == 1 || i4 == 2) {
            G2();
        }
    }

    public boolean k2(int[] iArr, int i2) {
        int[] iArrX2;
        return i2 == 0 || (iArrX2 = x2(i2)) == null || !Arrays.equals(iArr, iArrX2);
    }

    @Override // module.sound.AudioDevice, y0.e
    public void l(int i2) {
        this.f15064f = i2 == 1;
        super.l(i2);
        G1(this.f15064f ? 1 : 0);
    }

    @Override // module.sound.AudioDevice
    public void l1(boolean z2) {
        if (this.C8 == z2) {
            return;
        }
        this.C8 = z2;
        a2(z2 ? 1 : 0);
        super.l1(z2);
    }

    public int l2(int i2) {
        int iJ = J(i2);
        int i3 = this.f15063e0.get();
        if (i3 <= 60 || iJ <= i2) {
            return 0;
        }
        if (i3 >= 120) {
            int[] iArr = this.V7;
            return iArr[iJ] - iArr[i2];
        }
        int[] iArr2 = this.V7;
        return (int) ((((double) (iArr2[iJ] - iArr2[i2])) * s0.w(((((double) (i3 - 60)) * 14.0d) / 60.0d) + 1.0d, 15.0d)) + 0.5d);
    }

    @Override // y0.e
    public void m(int i2, int i3) {
        double d2;
        double d3;
        double d4;
        if (i2 < 0 || i2 >= 48) {
            return;
        }
        int i4 = u0.b.D;
        e eVar = new e();
        synchronized (this) {
            if (i4 >= 0 && i4 < 20) {
                int iA = o0.a(i3, 0, 10);
                if (i2 == 7) {
                    g2(0, 128, 4, new int[]{eVar.a(this.j8[iA] - 10.0d)});
                } else if (y0.f.f18085z0[i4] == i2) {
                    if (j0(u0.b.D) != 1) {
                        if (i4 == 1) {
                            d3 = this.j8[iA];
                            d4 = 4.0d;
                        } else if (i4 == 2 || i4 == 3) {
                            d3 = this.j8[iA];
                            d4 = 6.0d;
                        } else {
                            d3 = this.j8[iA];
                            d4 = 9.0d;
                        }
                        d2 = d3 - d4;
                    } else {
                        d2 = this.j8[iA] - 10.0d;
                    }
                    g2(0, 128, 23, new int[]{eVar.a(d2)});
                }
            }
        }
    }

    @Override // module.sound.AudioDevice
    public void m0() {
        super.m0();
        this.C8 = Y(AudioDevice.STORE.SURRON, 0) == 1;
        this.H8 = Z(AudioDevice.STORE.SURRLEVEL, this.H8);
        this.Z9 = Y(AudioDevice.STORE.SURRMOED, this.Z9);
        this.z8 = Y(AudioDevice.STORE.SBWLFREQ, this.z8);
        this.A8 = Y(AudioDevice.STORE.SBWHFREQ, this.A8);
        this.x8 = Y(AudioDevice.STORE.SUBWOOF_QVAL, 47);
        this.L8 = Z(AudioDevice.STORE.STEREO_PAEAM, this.L8);
        this.E8 = Z(AudioDevice.STORE.SPEAKER_GAINS, this.E8);
        this.F8 = Z(AudioDevice.STORE.NOISE_GATE, this.F8);
        this.J8[0] = Y(AudioDevice.STORE.P2BFFREQ, 0);
        this.J8[1] = Y(AudioDevice.STORE.P2BFGAIN, 0);
        this.K8[0] = Y(AudioDevice.STORE.P2BRFREQ, 0);
        this.K8[1] = Y(AudioDevice.STORE.P2BRGAIN, 0);
        this.G8[0] = Y(AudioDevice.STORE.HPFFA, 20);
        this.G8[1] = Y(AudioDevice.STORE.HPFFB, 200);
        this.G8[2] = Y(AudioDevice.STORE.HPFRA, 20);
        this.G8[3] = Y(AudioDevice.STORE.HPFRB, 200);
        this.M8 = Z(AudioDevice.STORE.SURR_FIELD, this.M8);
        this.j9 = Z(AudioDevice.STORE.CSAUTO_SRS, this.j9);
        this.k9 = Z(AudioDevice.STORE.CSAUTO_FOC, this.k9);
        this.l9 = Z(AudioDevice.STORE.CSAUTO_TRUBASS, this.l9);
        this.m9 = Z(AudioDevice.STORE.CSAUTO_OTHERS, this.m9);
        this.W8 = Z(AudioDevice.STORE.DLY_MIXER_LVL, this.W8);
        this.X8 = Z(AudioDevice.STORE.DLY_MIXER_PHASE, this.X8);
        this.Y8 = Z(AudioDevice.STORE.DLY_MIXER_TAP, this.Y8);
        this.L9 = Z(AudioDevice.STORE.SPK_PHASE, this.L9);
        this.H9 = Y(AudioDevice.STORE.FREQ_CUT_MODE, this.H9);
        int[][] iArr = this.J9;
        iArr[0] = Z(AudioDevice.STORE.FREQ_CUT_5_1CH, iArr[0]);
        int[][] iArr2 = this.J9;
        iArr2[1] = Z(AudioDevice.STORE.FREQ_CUT_2WAY, iArr2[1]);
        this.T9 = Y(AudioDevice.STORE.OPTICAL_DIRECT, s0.m("sys.lsec.opticalDirectDef", 1)) == 1;
        this.U9 = Y(AudioDevice.STORE.OPTICAL_TYPE, 1);
        this.R9 = g.f.n(11) ? SystemProperties.getInt("persist.lsec.navi_direct", 0) : 0;
        int i2 = SystemProperties.getInt("persist.dspmic.gain", 21);
        this.S9 = i2;
        this.S9 = o0.a(i2, -10, 30);
    }

    public final void m2(int i2) {
        if (i2 != this.S9) {
            i2 = o0.a(i2, -10, 30);
            this.S9 = i2;
            H2();
            SystemProperties.set("persist.dspmic.gain", String.valueOf(i2));
        }
        y0.h.s0(93, i2);
    }

    public void n2(int i2, int... iArr) {
        if (i2 < 0 || i2 >= this.f15072j || iArr.length != this.f15084p) {
            return;
        }
        int iMin = Math.min(this.h8.length - 1, iArr[2]);
        if (i2 < 17) {
            H1(i2, 1, iArr[0], iArr[1] / 10.0f, this.h8[iMin]);
        } else {
            H1(i2, 0, iArr[0], iArr[1] / 10.0f, this.h8[iMin]);
        }
    }

    public void o2(int[] iArr) {
        int length = iArr.length / this.f15084p;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = this.f15084p;
            n2(i2, iArr[i2 * i3], iArr[(i2 * i3) + 2], iArr[(i3 * i2) + 1]);
        }
    }

    @Override // module.sound.AudioDevice
    public int p0() {
        int[] iArr = this.T7;
        return iArr[iArr.length - 1];
    }

    public boolean p2(int i2, int i3) {
        boolean z2 = false;
        if (i2 >= 0 && i2 < this.E8.length) {
            int iA = o0.a(i3, 0, 20);
            int[] iArr = this.E8;
            if (iArr[i2] != iA) {
                iArr[i2] = iA;
                h0 h0Var = this.f15092t;
                AudioDevice.STORE store = AudioDevice.STORE.SPEAKER_GAINS;
                h0Var.r(store.ordinal(), this.E8);
                this.f15092t.e(store.ordinal());
                z2 = true;
            }
            Q1(i2, this.c8[this.E8[i2]]);
        }
        return z2;
    }

    @Override // module.sound.AudioDevice
    public int q0() {
        return -1090;
    }

    public void q2(int i2) {
        int iA = o0.a(i2, 0, 7);
        this.I9 = iA;
        y0.h.s0(83, iA);
    }

    @Override // module.sound.AudioDevice
    public void r0(int i2) {
        int iMax = Math.max(0, Math.min(i2, this.W7.length - 1));
        this.f15068h = iMax;
        super.r0(iMax);
        O1(1, x1(iMax, this.W7) / 10.0f, O2(iMax, this.Y7) / 10.0f);
    }

    public final double r2(double d2) {
        return Math.max(-10.0d, Math.min(d2 >= 0.0d ? (0.8d - (0.02d * d2)) * d2 : d2 * ((0.02d * d2) + 0.8d), Math.min(10.0d, d2)));
    }

    @Override // module.sound.AudioDevice
    public boolean s0() {
        int i2 = this.R9;
        if (i2 == 2) {
            return (y0.f.R0 == 0 && y0.f.Q0 == 0 && y0.f.T0 == 0 && !BusKtv.f17029g) ? false : true;
        }
        if (i2 == 1) {
            return super.s0() || (y0.f.Q0 != 0 && y0.f.T0 == 0);
        }
        return super.s0();
    }

    public void s2(int i2) {
        int i3 = 0;
        int iA = o0.a(i2, 0, 1);
        if (this.H9 != iA) {
            this.H9 = iA;
            AudioDevice.STORE store = AudioDevice.STORE.FREQ_CUT_MODE;
            G0(store, iA);
            this.f15092t.e(store.ordinal());
            y0.h.s0(75, iA);
            this.I9 = 0;
            y0.h.s0(83, 0);
        }
        int iV2 = v2(this.H9);
        while (true) {
            int[][] iArr = this.J9;
            int i4 = this.H9;
            if (i3 >= iArr[i4].length) {
                return;
            }
            t2(iV2 + i3, iArr[i4][i3]);
            i3++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    public void t2(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        byte b2;
        int i8;
        f fVar = new f();
        if (i2 < 0 || i2 >= 56) {
            return;
        }
        if (i2 < 24) {
            i4 = i2;
            i5 = 0;
        } else {
            i4 = i2 - 24;
            i5 = 1;
        }
        int i9 = i2 % 4;
        int i10 = i4 / 2;
        int i11 = i4 % 2;
        int i12 = i10 % 2;
        if (i5 != this.H9) {
            Log.e("C7739CH8", "freqCutParasSet err--------------------------");
        }
        int iA = i11 != 0 ? o0.a(i3, 0, 7) : o0.a(i3, 20, Window.PROGRESS_SECONDARY_START);
        if (i9 == 0 && i12 == 0) {
            int[][] iArr = this.J9;
            int i13 = this.H9;
            if (iArr[i13][i4] <= iA) {
                i6 = 0;
                i7 = 0;
            } else {
                int i14 = iArr[i13][i4] - iA;
                if (i14 > 260) {
                    i6 = iA < 280 ? 280 : 0;
                    i7 = iA < 140 ? 140 : 0;
                } else if (i14 <= 120 || iA >= 140) {
                    i6 = 0;
                    i7 = 0;
                } else {
                    i7 = 140;
                    i6 = 0;
                }
            }
        } else {
            i6 = 0;
            i7 = 0;
        }
        int[][] iArr2 = this.J9;
        int i15 = this.H9;
        if (iArr2[i15][i4] != iA) {
            iArr2[i15][i4] = iA;
            b2 = 1;
        } else {
            b2 = -1;
        }
        int i16 = this.Z8[i10];
        int i17 = i12 == 0 ? this.a9[iArr2[i15][(i10 * 2) + 1]] : this.b9[iArr2[i15][(i10 * 2) + 1]];
        synchronized (this) {
            int iA2 = o0.a(this.J9[this.H9][i10 * 2], 20, Window.PROGRESS_SECONDARY_START);
            int i18 = 132;
            if (i6 == 280 && i12 == 0) {
                int i19 = 0;
                for (int i20 = 4; i19 < i20; i20 = 4) {
                    int i21 = i19;
                    int i22 = i18;
                    g2(1, i22, (i21 * 5) + i16, fVar.d(0, i17, i19, i6, 0.70711d, 10.0d, 1));
                    i19 = i21 + 1;
                    i18 = i22;
                    iA = iA;
                    i6 = i6;
                    i7 = i7;
                }
            }
            int i23 = i18;
            i8 = iA;
            int i24 = i7;
            if (i24 == 140 && i12 == 0) {
                int i25 = 0;
                for (int i26 = 4; i25 < i26; i26 = 4) {
                    g2(1, i23, (i25 * 5) + i16, fVar.d(0, i17, i25, i24, 0.70711d, 10.0d, 1));
                    i25++;
                    i24 = i24;
                }
            }
            int i27 = 0;
            for (int i28 = 4; i27 < i28; i28 = i28) {
                g2(1, i23, (i27 * 5) + i16, fVar.d(0, i17, i27, iA2, 0.70711d, 10.0d, 1));
                i27++;
            }
        }
        y0.h.s0(84, i2, i8);
        if (b2 > 0) {
            int i29 = this.H9;
            if (i29 == 0) {
                H0(AudioDevice.STORE.FREQ_CUT_5_1CH, this.J9[i29]);
            } else {
                H0(AudioDevice.STORE.FREQ_CUT_2WAY, this.J9[i29]);
            }
        }
    }

    @Override // module.sound.AudioDevice
    public int u1() {
        return super.u1();
    }

    public double u2(int i2) {
        return ((double) i2) / 100.0d;
    }

    @Override // module.sound.AudioDevice
    public void v0(boolean z2) {
        super.v0(z2);
        if (this.f15062e) {
            if (z2) {
                for (int i2 = 0; i2 < this.E8.length; i2++) {
                    Q1(i2, this.c8[0]);
                }
            } else if (!this.p9) {
                int i3 = 0;
                while (true) {
                    int[] iArr = this.E8;
                    if (i3 >= iArr.length) {
                        break;
                    }
                    Q1(i3, this.c8[iArr[i3]]);
                    i3++;
                }
            }
            i2(2, 5, z2 ? 16 : 0);
        }
    }

    public final int v2(int i2) {
        return i2 == 0 ? 0 : 24;
    }

    @Override // module.sound.AudioDevice
    public void w0(int i2) {
        int[] iArrX2 = x2(i2);
        if (k2(this.f15086q, i2)) {
            System.arraycopy(iArrX2, 0, this.f15086q, 0, iArrX2.length);
            int i3 = this.f15072j;
            int[] iArr = new int[i3];
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            for (int i4 = 0; i4 < this.f15072j; i4++) {
                int i5 = this.f15084p;
                iArr2[i4] = iArrX2[i4 * i5];
                iArr[i4] = iArrX2[(i4 * i5) + 1];
                iArr3[i4] = iArrX2[(i5 * i4) + 2];
            }
            o2(iArrX2);
            y0.h.H(iArr, iArr2, iArr3, this.f15072j, this);
        }
    }

    public final void w2() {
        H2();
        int i2 = SystemProperties.getInt("persist.dspref.gain", 0);
        Log.e("dspmic", "refGain : " + i2);
        int iA = (o0.a(i2, -3, 30) / 3) + 1;
        byte bT1 = (byte) (((byte) (((byte) T1(3, 4)) & (-16))) | ((byte) iA));
        i2(3, 4, bT1);
        Log.e("dspmic", String.format("refGain:0x%02X -micGain:0x%02X- Reg0004:0x%02X", Integer.valueOf(iA), Integer.valueOf(this.S9), Byte.valueOf(bT1)));
    }

    @Override // module.sound.AudioDevice
    public int x0(int i2) {
        int[] iArr = this.f15080n;
        if (iArr != null) {
            int i3 = i2 + 1;
            int i4 = this.f15084p;
            if (i3 * i4 <= iArr.length) {
                return iArr[(i3 * i4) - 1];
            }
        }
        return 0;
    }

    public int[] x2(int i2) {
        int[] iArr = new int[this.f15072j * this.f15084p];
        int[] iArrX = X(i2);
        if (iArrX != null) {
            int length = iArrX.length;
            int i3 = this.f15072j;
            int i4 = this.f15084p;
            if (length == i3 * i4) {
                System.arraycopy(iArrX, 0, iArr, 0, length);
            } else if (length < i3 * i4) {
                System.arraycopy(iArrX, 0, iArr, 0, length);
                System.arraycopy(iArrX, 0, iArr, length, (this.f15072j * this.f15084p) - length);
            }
        }
        return iArr;
    }

    @Override // module.sound.AudioDevice
    public void y() {
        if (this.f15066g == 0 || y0.f.f18050i == 1) {
            return;
        }
        synchronized (this) {
            g2(1, 128, Downloads.Impl.STATUS_NOT_ACCEPTABLE, new int[]{65536});
        }
    }

    public final synchronized int y2(int i2, int[] iArr, int... iArr2) {
        int iD;
        iD = -1;
        for (int i3 = 0; i3 < 6; i3++) {
            iD = this.w8.d(Na, iArr, iArr2);
            if (iD > 0) {
                break;
            }
        }
        return iD;
    }

    @Override // module.sound.AudioDevice
    public void z0() {
        C2(0);
    }

    public final void z2() {
        synchronized (this) {
            f fVar = new f();
            g2(0, 132, 29, fVar.a(0, 4, 320, 0.70711d, La[this.f15066g], 1));
            g2(0, 132, 34, fVar.a(0, 3, 2000, 0.70711d, Ma[this.f15066g], 3));
        }
    }
}

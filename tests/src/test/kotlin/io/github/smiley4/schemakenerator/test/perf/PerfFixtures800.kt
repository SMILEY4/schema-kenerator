package io.github.smiley4.schemakenerator.test.perf

import kotlin.reflect.KType
import kotlin.reflect.typeOf

data class PerfShared800(val a: String, val b: Int, val c: List<String>, val d: Map<String, Int>)

data class PerfType800_0(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_0)
data class PerfNested800_0(val x: String, val y: Int)
data class PerfType800_1(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_1)
data class PerfNested800_1(val x: String, val y: Int)
data class PerfType800_2(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_2)
data class PerfNested800_2(val x: String, val y: Int)
data class PerfType800_3(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_3)
data class PerfNested800_3(val x: String, val y: Int)
data class PerfType800_4(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_4)
data class PerfNested800_4(val x: String, val y: Int)
data class PerfType800_5(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_5)
data class PerfNested800_5(val x: String, val y: Int)
data class PerfType800_6(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_6)
data class PerfNested800_6(val x: String, val y: Int)
data class PerfType800_7(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_7)
data class PerfNested800_7(val x: String, val y: Int)
data class PerfType800_8(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_8)
data class PerfNested800_8(val x: String, val y: Int)
data class PerfType800_9(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_9)
data class PerfNested800_9(val x: String, val y: Int)
data class PerfType800_10(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_10)
data class PerfNested800_10(val x: String, val y: Int)
data class PerfType800_11(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_11)
data class PerfNested800_11(val x: String, val y: Int)
data class PerfType800_12(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_12)
data class PerfNested800_12(val x: String, val y: Int)
data class PerfType800_13(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_13)
data class PerfNested800_13(val x: String, val y: Int)
data class PerfType800_14(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_14)
data class PerfNested800_14(val x: String, val y: Int)
data class PerfType800_15(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_15)
data class PerfNested800_15(val x: String, val y: Int)
data class PerfType800_16(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_16)
data class PerfNested800_16(val x: String, val y: Int)
data class PerfType800_17(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_17)
data class PerfNested800_17(val x: String, val y: Int)
data class PerfType800_18(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_18)
data class PerfNested800_18(val x: String, val y: Int)
data class PerfType800_19(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_19)
data class PerfNested800_19(val x: String, val y: Int)
data class PerfType800_20(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_20)
data class PerfNested800_20(val x: String, val y: Int)
data class PerfType800_21(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_21)
data class PerfNested800_21(val x: String, val y: Int)
data class PerfType800_22(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_22)
data class PerfNested800_22(val x: String, val y: Int)
data class PerfType800_23(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_23)
data class PerfNested800_23(val x: String, val y: Int)
data class PerfType800_24(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_24)
data class PerfNested800_24(val x: String, val y: Int)
data class PerfType800_25(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_25)
data class PerfNested800_25(val x: String, val y: Int)
data class PerfType800_26(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_26)
data class PerfNested800_26(val x: String, val y: Int)
data class PerfType800_27(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_27)
data class PerfNested800_27(val x: String, val y: Int)
data class PerfType800_28(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_28)
data class PerfNested800_28(val x: String, val y: Int)
data class PerfType800_29(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_29)
data class PerfNested800_29(val x: String, val y: Int)
data class PerfType800_30(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_30)
data class PerfNested800_30(val x: String, val y: Int)
data class PerfType800_31(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_31)
data class PerfNested800_31(val x: String, val y: Int)
data class PerfType800_32(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_32)
data class PerfNested800_32(val x: String, val y: Int)
data class PerfType800_33(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_33)
data class PerfNested800_33(val x: String, val y: Int)
data class PerfType800_34(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_34)
data class PerfNested800_34(val x: String, val y: Int)
data class PerfType800_35(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_35)
data class PerfNested800_35(val x: String, val y: Int)
data class PerfType800_36(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_36)
data class PerfNested800_36(val x: String, val y: Int)
data class PerfType800_37(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_37)
data class PerfNested800_37(val x: String, val y: Int)
data class PerfType800_38(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_38)
data class PerfNested800_38(val x: String, val y: Int)
data class PerfType800_39(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_39)
data class PerfNested800_39(val x: String, val y: Int)
data class PerfType800_40(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_40)
data class PerfNested800_40(val x: String, val y: Int)
data class PerfType800_41(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_41)
data class PerfNested800_41(val x: String, val y: Int)
data class PerfType800_42(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_42)
data class PerfNested800_42(val x: String, val y: Int)
data class PerfType800_43(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_43)
data class PerfNested800_43(val x: String, val y: Int)
data class PerfType800_44(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_44)
data class PerfNested800_44(val x: String, val y: Int)
data class PerfType800_45(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_45)
data class PerfNested800_45(val x: String, val y: Int)
data class PerfType800_46(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_46)
data class PerfNested800_46(val x: String, val y: Int)
data class PerfType800_47(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_47)
data class PerfNested800_47(val x: String, val y: Int)
data class PerfType800_48(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_48)
data class PerfNested800_48(val x: String, val y: Int)
data class PerfType800_49(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_49)
data class PerfNested800_49(val x: String, val y: Int)
data class PerfType800_50(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_50)
data class PerfNested800_50(val x: String, val y: Int)
data class PerfType800_51(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_51)
data class PerfNested800_51(val x: String, val y: Int)
data class PerfType800_52(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_52)
data class PerfNested800_52(val x: String, val y: Int)
data class PerfType800_53(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_53)
data class PerfNested800_53(val x: String, val y: Int)
data class PerfType800_54(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_54)
data class PerfNested800_54(val x: String, val y: Int)
data class PerfType800_55(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_55)
data class PerfNested800_55(val x: String, val y: Int)
data class PerfType800_56(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_56)
data class PerfNested800_56(val x: String, val y: Int)
data class PerfType800_57(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_57)
data class PerfNested800_57(val x: String, val y: Int)
data class PerfType800_58(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_58)
data class PerfNested800_58(val x: String, val y: Int)
data class PerfType800_59(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_59)
data class PerfNested800_59(val x: String, val y: Int)
data class PerfType800_60(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_60)
data class PerfNested800_60(val x: String, val y: Int)
data class PerfType800_61(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_61)
data class PerfNested800_61(val x: String, val y: Int)
data class PerfType800_62(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_62)
data class PerfNested800_62(val x: String, val y: Int)
data class PerfType800_63(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_63)
data class PerfNested800_63(val x: String, val y: Int)
data class PerfType800_64(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_64)
data class PerfNested800_64(val x: String, val y: Int)
data class PerfType800_65(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_65)
data class PerfNested800_65(val x: String, val y: Int)
data class PerfType800_66(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_66)
data class PerfNested800_66(val x: String, val y: Int)
data class PerfType800_67(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_67)
data class PerfNested800_67(val x: String, val y: Int)
data class PerfType800_68(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_68)
data class PerfNested800_68(val x: String, val y: Int)
data class PerfType800_69(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_69)
data class PerfNested800_69(val x: String, val y: Int)
data class PerfType800_70(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_70)
data class PerfNested800_70(val x: String, val y: Int)
data class PerfType800_71(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_71)
data class PerfNested800_71(val x: String, val y: Int)
data class PerfType800_72(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_72)
data class PerfNested800_72(val x: String, val y: Int)
data class PerfType800_73(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_73)
data class PerfNested800_73(val x: String, val y: Int)
data class PerfType800_74(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_74)
data class PerfNested800_74(val x: String, val y: Int)
data class PerfType800_75(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_75)
data class PerfNested800_75(val x: String, val y: Int)
data class PerfType800_76(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_76)
data class PerfNested800_76(val x: String, val y: Int)
data class PerfType800_77(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_77)
data class PerfNested800_77(val x: String, val y: Int)
data class PerfType800_78(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_78)
data class PerfNested800_78(val x: String, val y: Int)
data class PerfType800_79(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_79)
data class PerfNested800_79(val x: String, val y: Int)
data class PerfType800_80(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_80)
data class PerfNested800_80(val x: String, val y: Int)
data class PerfType800_81(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_81)
data class PerfNested800_81(val x: String, val y: Int)
data class PerfType800_82(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_82)
data class PerfNested800_82(val x: String, val y: Int)
data class PerfType800_83(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_83)
data class PerfNested800_83(val x: String, val y: Int)
data class PerfType800_84(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_84)
data class PerfNested800_84(val x: String, val y: Int)
data class PerfType800_85(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_85)
data class PerfNested800_85(val x: String, val y: Int)
data class PerfType800_86(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_86)
data class PerfNested800_86(val x: String, val y: Int)
data class PerfType800_87(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_87)
data class PerfNested800_87(val x: String, val y: Int)
data class PerfType800_88(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_88)
data class PerfNested800_88(val x: String, val y: Int)
data class PerfType800_89(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_89)
data class PerfNested800_89(val x: String, val y: Int)
data class PerfType800_90(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_90)
data class PerfNested800_90(val x: String, val y: Int)
data class PerfType800_91(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_91)
data class PerfNested800_91(val x: String, val y: Int)
data class PerfType800_92(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_92)
data class PerfNested800_92(val x: String, val y: Int)
data class PerfType800_93(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_93)
data class PerfNested800_93(val x: String, val y: Int)
data class PerfType800_94(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_94)
data class PerfNested800_94(val x: String, val y: Int)
data class PerfType800_95(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_95)
data class PerfNested800_95(val x: String, val y: Int)
data class PerfType800_96(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_96)
data class PerfNested800_96(val x: String, val y: Int)
data class PerfType800_97(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_97)
data class PerfNested800_97(val x: String, val y: Int)
data class PerfType800_98(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_98)
data class PerfNested800_98(val x: String, val y: Int)
data class PerfType800_99(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_99)
data class PerfNested800_99(val x: String, val y: Int)
data class PerfType800_100(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_100)
data class PerfNested800_100(val x: String, val y: Int)
data class PerfType800_101(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_101)
data class PerfNested800_101(val x: String, val y: Int)
data class PerfType800_102(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_102)
data class PerfNested800_102(val x: String, val y: Int)
data class PerfType800_103(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_103)
data class PerfNested800_103(val x: String, val y: Int)
data class PerfType800_104(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_104)
data class PerfNested800_104(val x: String, val y: Int)
data class PerfType800_105(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_105)
data class PerfNested800_105(val x: String, val y: Int)
data class PerfType800_106(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_106)
data class PerfNested800_106(val x: String, val y: Int)
data class PerfType800_107(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_107)
data class PerfNested800_107(val x: String, val y: Int)
data class PerfType800_108(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_108)
data class PerfNested800_108(val x: String, val y: Int)
data class PerfType800_109(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_109)
data class PerfNested800_109(val x: String, val y: Int)
data class PerfType800_110(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_110)
data class PerfNested800_110(val x: String, val y: Int)
data class PerfType800_111(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_111)
data class PerfNested800_111(val x: String, val y: Int)
data class PerfType800_112(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_112)
data class PerfNested800_112(val x: String, val y: Int)
data class PerfType800_113(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_113)
data class PerfNested800_113(val x: String, val y: Int)
data class PerfType800_114(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_114)
data class PerfNested800_114(val x: String, val y: Int)
data class PerfType800_115(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_115)
data class PerfNested800_115(val x: String, val y: Int)
data class PerfType800_116(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_116)
data class PerfNested800_116(val x: String, val y: Int)
data class PerfType800_117(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_117)
data class PerfNested800_117(val x: String, val y: Int)
data class PerfType800_118(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_118)
data class PerfNested800_118(val x: String, val y: Int)
data class PerfType800_119(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_119)
data class PerfNested800_119(val x: String, val y: Int)
data class PerfType800_120(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_120)
data class PerfNested800_120(val x: String, val y: Int)
data class PerfType800_121(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_121)
data class PerfNested800_121(val x: String, val y: Int)
data class PerfType800_122(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_122)
data class PerfNested800_122(val x: String, val y: Int)
data class PerfType800_123(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_123)
data class PerfNested800_123(val x: String, val y: Int)
data class PerfType800_124(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_124)
data class PerfNested800_124(val x: String, val y: Int)
data class PerfType800_125(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_125)
data class PerfNested800_125(val x: String, val y: Int)
data class PerfType800_126(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_126)
data class PerfNested800_126(val x: String, val y: Int)
data class PerfType800_127(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_127)
data class PerfNested800_127(val x: String, val y: Int)
data class PerfType800_128(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_128)
data class PerfNested800_128(val x: String, val y: Int)
data class PerfType800_129(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_129)
data class PerfNested800_129(val x: String, val y: Int)
data class PerfType800_130(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_130)
data class PerfNested800_130(val x: String, val y: Int)
data class PerfType800_131(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_131)
data class PerfNested800_131(val x: String, val y: Int)
data class PerfType800_132(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_132)
data class PerfNested800_132(val x: String, val y: Int)
data class PerfType800_133(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_133)
data class PerfNested800_133(val x: String, val y: Int)
data class PerfType800_134(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_134)
data class PerfNested800_134(val x: String, val y: Int)
data class PerfType800_135(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_135)
data class PerfNested800_135(val x: String, val y: Int)
data class PerfType800_136(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_136)
data class PerfNested800_136(val x: String, val y: Int)
data class PerfType800_137(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_137)
data class PerfNested800_137(val x: String, val y: Int)
data class PerfType800_138(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_138)
data class PerfNested800_138(val x: String, val y: Int)
data class PerfType800_139(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_139)
data class PerfNested800_139(val x: String, val y: Int)
data class PerfType800_140(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_140)
data class PerfNested800_140(val x: String, val y: Int)
data class PerfType800_141(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_141)
data class PerfNested800_141(val x: String, val y: Int)
data class PerfType800_142(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_142)
data class PerfNested800_142(val x: String, val y: Int)
data class PerfType800_143(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_143)
data class PerfNested800_143(val x: String, val y: Int)
data class PerfType800_144(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_144)
data class PerfNested800_144(val x: String, val y: Int)
data class PerfType800_145(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_145)
data class PerfNested800_145(val x: String, val y: Int)
data class PerfType800_146(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_146)
data class PerfNested800_146(val x: String, val y: Int)
data class PerfType800_147(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_147)
data class PerfNested800_147(val x: String, val y: Int)
data class PerfType800_148(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_148)
data class PerfNested800_148(val x: String, val y: Int)
data class PerfType800_149(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_149)
data class PerfNested800_149(val x: String, val y: Int)
data class PerfType800_150(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_150)
data class PerfNested800_150(val x: String, val y: Int)
data class PerfType800_151(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_151)
data class PerfNested800_151(val x: String, val y: Int)
data class PerfType800_152(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_152)
data class PerfNested800_152(val x: String, val y: Int)
data class PerfType800_153(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_153)
data class PerfNested800_153(val x: String, val y: Int)
data class PerfType800_154(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_154)
data class PerfNested800_154(val x: String, val y: Int)
data class PerfType800_155(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_155)
data class PerfNested800_155(val x: String, val y: Int)
data class PerfType800_156(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_156)
data class PerfNested800_156(val x: String, val y: Int)
data class PerfType800_157(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_157)
data class PerfNested800_157(val x: String, val y: Int)
data class PerfType800_158(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_158)
data class PerfNested800_158(val x: String, val y: Int)
data class PerfType800_159(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_159)
data class PerfNested800_159(val x: String, val y: Int)
data class PerfType800_160(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_160)
data class PerfNested800_160(val x: String, val y: Int)
data class PerfType800_161(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_161)
data class PerfNested800_161(val x: String, val y: Int)
data class PerfType800_162(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_162)
data class PerfNested800_162(val x: String, val y: Int)
data class PerfType800_163(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_163)
data class PerfNested800_163(val x: String, val y: Int)
data class PerfType800_164(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_164)
data class PerfNested800_164(val x: String, val y: Int)
data class PerfType800_165(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_165)
data class PerfNested800_165(val x: String, val y: Int)
data class PerfType800_166(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_166)
data class PerfNested800_166(val x: String, val y: Int)
data class PerfType800_167(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_167)
data class PerfNested800_167(val x: String, val y: Int)
data class PerfType800_168(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_168)
data class PerfNested800_168(val x: String, val y: Int)
data class PerfType800_169(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_169)
data class PerfNested800_169(val x: String, val y: Int)
data class PerfType800_170(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_170)
data class PerfNested800_170(val x: String, val y: Int)
data class PerfType800_171(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_171)
data class PerfNested800_171(val x: String, val y: Int)
data class PerfType800_172(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_172)
data class PerfNested800_172(val x: String, val y: Int)
data class PerfType800_173(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_173)
data class PerfNested800_173(val x: String, val y: Int)
data class PerfType800_174(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_174)
data class PerfNested800_174(val x: String, val y: Int)
data class PerfType800_175(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_175)
data class PerfNested800_175(val x: String, val y: Int)
data class PerfType800_176(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_176)
data class PerfNested800_176(val x: String, val y: Int)
data class PerfType800_177(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_177)
data class PerfNested800_177(val x: String, val y: Int)
data class PerfType800_178(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_178)
data class PerfNested800_178(val x: String, val y: Int)
data class PerfType800_179(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_179)
data class PerfNested800_179(val x: String, val y: Int)
data class PerfType800_180(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_180)
data class PerfNested800_180(val x: String, val y: Int)
data class PerfType800_181(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_181)
data class PerfNested800_181(val x: String, val y: Int)
data class PerfType800_182(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_182)
data class PerfNested800_182(val x: String, val y: Int)
data class PerfType800_183(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_183)
data class PerfNested800_183(val x: String, val y: Int)
data class PerfType800_184(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_184)
data class PerfNested800_184(val x: String, val y: Int)
data class PerfType800_185(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_185)
data class PerfNested800_185(val x: String, val y: Int)
data class PerfType800_186(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_186)
data class PerfNested800_186(val x: String, val y: Int)
data class PerfType800_187(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_187)
data class PerfNested800_187(val x: String, val y: Int)
data class PerfType800_188(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_188)
data class PerfNested800_188(val x: String, val y: Int)
data class PerfType800_189(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_189)
data class PerfNested800_189(val x: String, val y: Int)
data class PerfType800_190(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_190)
data class PerfNested800_190(val x: String, val y: Int)
data class PerfType800_191(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_191)
data class PerfNested800_191(val x: String, val y: Int)
data class PerfType800_192(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_192)
data class PerfNested800_192(val x: String, val y: Int)
data class PerfType800_193(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_193)
data class PerfNested800_193(val x: String, val y: Int)
data class PerfType800_194(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_194)
data class PerfNested800_194(val x: String, val y: Int)
data class PerfType800_195(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_195)
data class PerfNested800_195(val x: String, val y: Int)
data class PerfType800_196(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_196)
data class PerfNested800_196(val x: String, val y: Int)
data class PerfType800_197(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_197)
data class PerfNested800_197(val x: String, val y: Int)
data class PerfType800_198(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_198)
data class PerfNested800_198(val x: String, val y: Int)
data class PerfType800_199(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_199)
data class PerfNested800_199(val x: String, val y: Int)
data class PerfType800_200(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_200)
data class PerfNested800_200(val x: String, val y: Int)
data class PerfType800_201(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_201)
data class PerfNested800_201(val x: String, val y: Int)
data class PerfType800_202(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_202)
data class PerfNested800_202(val x: String, val y: Int)
data class PerfType800_203(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_203)
data class PerfNested800_203(val x: String, val y: Int)
data class PerfType800_204(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_204)
data class PerfNested800_204(val x: String, val y: Int)
data class PerfType800_205(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_205)
data class PerfNested800_205(val x: String, val y: Int)
data class PerfType800_206(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_206)
data class PerfNested800_206(val x: String, val y: Int)
data class PerfType800_207(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_207)
data class PerfNested800_207(val x: String, val y: Int)
data class PerfType800_208(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_208)
data class PerfNested800_208(val x: String, val y: Int)
data class PerfType800_209(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_209)
data class PerfNested800_209(val x: String, val y: Int)
data class PerfType800_210(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_210)
data class PerfNested800_210(val x: String, val y: Int)
data class PerfType800_211(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_211)
data class PerfNested800_211(val x: String, val y: Int)
data class PerfType800_212(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_212)
data class PerfNested800_212(val x: String, val y: Int)
data class PerfType800_213(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_213)
data class PerfNested800_213(val x: String, val y: Int)
data class PerfType800_214(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_214)
data class PerfNested800_214(val x: String, val y: Int)
data class PerfType800_215(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_215)
data class PerfNested800_215(val x: String, val y: Int)
data class PerfType800_216(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_216)
data class PerfNested800_216(val x: String, val y: Int)
data class PerfType800_217(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_217)
data class PerfNested800_217(val x: String, val y: Int)
data class PerfType800_218(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_218)
data class PerfNested800_218(val x: String, val y: Int)
data class PerfType800_219(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_219)
data class PerfNested800_219(val x: String, val y: Int)
data class PerfType800_220(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_220)
data class PerfNested800_220(val x: String, val y: Int)
data class PerfType800_221(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_221)
data class PerfNested800_221(val x: String, val y: Int)
data class PerfType800_222(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_222)
data class PerfNested800_222(val x: String, val y: Int)
data class PerfType800_223(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_223)
data class PerfNested800_223(val x: String, val y: Int)
data class PerfType800_224(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_224)
data class PerfNested800_224(val x: String, val y: Int)
data class PerfType800_225(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_225)
data class PerfNested800_225(val x: String, val y: Int)
data class PerfType800_226(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_226)
data class PerfNested800_226(val x: String, val y: Int)
data class PerfType800_227(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_227)
data class PerfNested800_227(val x: String, val y: Int)
data class PerfType800_228(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_228)
data class PerfNested800_228(val x: String, val y: Int)
data class PerfType800_229(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_229)
data class PerfNested800_229(val x: String, val y: Int)
data class PerfType800_230(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_230)
data class PerfNested800_230(val x: String, val y: Int)
data class PerfType800_231(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_231)
data class PerfNested800_231(val x: String, val y: Int)
data class PerfType800_232(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_232)
data class PerfNested800_232(val x: String, val y: Int)
data class PerfType800_233(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_233)
data class PerfNested800_233(val x: String, val y: Int)
data class PerfType800_234(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_234)
data class PerfNested800_234(val x: String, val y: Int)
data class PerfType800_235(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_235)
data class PerfNested800_235(val x: String, val y: Int)
data class PerfType800_236(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_236)
data class PerfNested800_236(val x: String, val y: Int)
data class PerfType800_237(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_237)
data class PerfNested800_237(val x: String, val y: Int)
data class PerfType800_238(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_238)
data class PerfNested800_238(val x: String, val y: Int)
data class PerfType800_239(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_239)
data class PerfNested800_239(val x: String, val y: Int)
data class PerfType800_240(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_240)
data class PerfNested800_240(val x: String, val y: Int)
data class PerfType800_241(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_241)
data class PerfNested800_241(val x: String, val y: Int)
data class PerfType800_242(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_242)
data class PerfNested800_242(val x: String, val y: Int)
data class PerfType800_243(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_243)
data class PerfNested800_243(val x: String, val y: Int)
data class PerfType800_244(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_244)
data class PerfNested800_244(val x: String, val y: Int)
data class PerfType800_245(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_245)
data class PerfNested800_245(val x: String, val y: Int)
data class PerfType800_246(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_246)
data class PerfNested800_246(val x: String, val y: Int)
data class PerfType800_247(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_247)
data class PerfNested800_247(val x: String, val y: Int)
data class PerfType800_248(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_248)
data class PerfNested800_248(val x: String, val y: Int)
data class PerfType800_249(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_249)
data class PerfNested800_249(val x: String, val y: Int)
data class PerfType800_250(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_250)
data class PerfNested800_250(val x: String, val y: Int)
data class PerfType800_251(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_251)
data class PerfNested800_251(val x: String, val y: Int)
data class PerfType800_252(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_252)
data class PerfNested800_252(val x: String, val y: Int)
data class PerfType800_253(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_253)
data class PerfNested800_253(val x: String, val y: Int)
data class PerfType800_254(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_254)
data class PerfNested800_254(val x: String, val y: Int)
data class PerfType800_255(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_255)
data class PerfNested800_255(val x: String, val y: Int)
data class PerfType800_256(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_256)
data class PerfNested800_256(val x: String, val y: Int)
data class PerfType800_257(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_257)
data class PerfNested800_257(val x: String, val y: Int)
data class PerfType800_258(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_258)
data class PerfNested800_258(val x: String, val y: Int)
data class PerfType800_259(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_259)
data class PerfNested800_259(val x: String, val y: Int)
data class PerfType800_260(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_260)
data class PerfNested800_260(val x: String, val y: Int)
data class PerfType800_261(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_261)
data class PerfNested800_261(val x: String, val y: Int)
data class PerfType800_262(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_262)
data class PerfNested800_262(val x: String, val y: Int)
data class PerfType800_263(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_263)
data class PerfNested800_263(val x: String, val y: Int)
data class PerfType800_264(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_264)
data class PerfNested800_264(val x: String, val y: Int)
data class PerfType800_265(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_265)
data class PerfNested800_265(val x: String, val y: Int)
data class PerfType800_266(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_266)
data class PerfNested800_266(val x: String, val y: Int)
data class PerfType800_267(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_267)
data class PerfNested800_267(val x: String, val y: Int)
data class PerfType800_268(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_268)
data class PerfNested800_268(val x: String, val y: Int)
data class PerfType800_269(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_269)
data class PerfNested800_269(val x: String, val y: Int)
data class PerfType800_270(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_270)
data class PerfNested800_270(val x: String, val y: Int)
data class PerfType800_271(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_271)
data class PerfNested800_271(val x: String, val y: Int)
data class PerfType800_272(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_272)
data class PerfNested800_272(val x: String, val y: Int)
data class PerfType800_273(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_273)
data class PerfNested800_273(val x: String, val y: Int)
data class PerfType800_274(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_274)
data class PerfNested800_274(val x: String, val y: Int)
data class PerfType800_275(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_275)
data class PerfNested800_275(val x: String, val y: Int)
data class PerfType800_276(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_276)
data class PerfNested800_276(val x: String, val y: Int)
data class PerfType800_277(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_277)
data class PerfNested800_277(val x: String, val y: Int)
data class PerfType800_278(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_278)
data class PerfNested800_278(val x: String, val y: Int)
data class PerfType800_279(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_279)
data class PerfNested800_279(val x: String, val y: Int)
data class PerfType800_280(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_280)
data class PerfNested800_280(val x: String, val y: Int)
data class PerfType800_281(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_281)
data class PerfNested800_281(val x: String, val y: Int)
data class PerfType800_282(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_282)
data class PerfNested800_282(val x: String, val y: Int)
data class PerfType800_283(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_283)
data class PerfNested800_283(val x: String, val y: Int)
data class PerfType800_284(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_284)
data class PerfNested800_284(val x: String, val y: Int)
data class PerfType800_285(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_285)
data class PerfNested800_285(val x: String, val y: Int)
data class PerfType800_286(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_286)
data class PerfNested800_286(val x: String, val y: Int)
data class PerfType800_287(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_287)
data class PerfNested800_287(val x: String, val y: Int)
data class PerfType800_288(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_288)
data class PerfNested800_288(val x: String, val y: Int)
data class PerfType800_289(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_289)
data class PerfNested800_289(val x: String, val y: Int)
data class PerfType800_290(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_290)
data class PerfNested800_290(val x: String, val y: Int)
data class PerfType800_291(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_291)
data class PerfNested800_291(val x: String, val y: Int)
data class PerfType800_292(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_292)
data class PerfNested800_292(val x: String, val y: Int)
data class PerfType800_293(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_293)
data class PerfNested800_293(val x: String, val y: Int)
data class PerfType800_294(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_294)
data class PerfNested800_294(val x: String, val y: Int)
data class PerfType800_295(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_295)
data class PerfNested800_295(val x: String, val y: Int)
data class PerfType800_296(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_296)
data class PerfNested800_296(val x: String, val y: Int)
data class PerfType800_297(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_297)
data class PerfNested800_297(val x: String, val y: Int)
data class PerfType800_298(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_298)
data class PerfNested800_298(val x: String, val y: Int)
data class PerfType800_299(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_299)
data class PerfNested800_299(val x: String, val y: Int)
data class PerfType800_300(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_300)
data class PerfNested800_300(val x: String, val y: Int)
data class PerfType800_301(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_301)
data class PerfNested800_301(val x: String, val y: Int)
data class PerfType800_302(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_302)
data class PerfNested800_302(val x: String, val y: Int)
data class PerfType800_303(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_303)
data class PerfNested800_303(val x: String, val y: Int)
data class PerfType800_304(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_304)
data class PerfNested800_304(val x: String, val y: Int)
data class PerfType800_305(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_305)
data class PerfNested800_305(val x: String, val y: Int)
data class PerfType800_306(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_306)
data class PerfNested800_306(val x: String, val y: Int)
data class PerfType800_307(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_307)
data class PerfNested800_307(val x: String, val y: Int)
data class PerfType800_308(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_308)
data class PerfNested800_308(val x: String, val y: Int)
data class PerfType800_309(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_309)
data class PerfNested800_309(val x: String, val y: Int)
data class PerfType800_310(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_310)
data class PerfNested800_310(val x: String, val y: Int)
data class PerfType800_311(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_311)
data class PerfNested800_311(val x: String, val y: Int)
data class PerfType800_312(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_312)
data class PerfNested800_312(val x: String, val y: Int)
data class PerfType800_313(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_313)
data class PerfNested800_313(val x: String, val y: Int)
data class PerfType800_314(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_314)
data class PerfNested800_314(val x: String, val y: Int)
data class PerfType800_315(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_315)
data class PerfNested800_315(val x: String, val y: Int)
data class PerfType800_316(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_316)
data class PerfNested800_316(val x: String, val y: Int)
data class PerfType800_317(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_317)
data class PerfNested800_317(val x: String, val y: Int)
data class PerfType800_318(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_318)
data class PerfNested800_318(val x: String, val y: Int)
data class PerfType800_319(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_319)
data class PerfNested800_319(val x: String, val y: Int)
data class PerfType800_320(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_320)
data class PerfNested800_320(val x: String, val y: Int)
data class PerfType800_321(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_321)
data class PerfNested800_321(val x: String, val y: Int)
data class PerfType800_322(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_322)
data class PerfNested800_322(val x: String, val y: Int)
data class PerfType800_323(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_323)
data class PerfNested800_323(val x: String, val y: Int)
data class PerfType800_324(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_324)
data class PerfNested800_324(val x: String, val y: Int)
data class PerfType800_325(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_325)
data class PerfNested800_325(val x: String, val y: Int)
data class PerfType800_326(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_326)
data class PerfNested800_326(val x: String, val y: Int)
data class PerfType800_327(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_327)
data class PerfNested800_327(val x: String, val y: Int)
data class PerfType800_328(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_328)
data class PerfNested800_328(val x: String, val y: Int)
data class PerfType800_329(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_329)
data class PerfNested800_329(val x: String, val y: Int)
data class PerfType800_330(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_330)
data class PerfNested800_330(val x: String, val y: Int)
data class PerfType800_331(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_331)
data class PerfNested800_331(val x: String, val y: Int)
data class PerfType800_332(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_332)
data class PerfNested800_332(val x: String, val y: Int)
data class PerfType800_333(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_333)
data class PerfNested800_333(val x: String, val y: Int)
data class PerfType800_334(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_334)
data class PerfNested800_334(val x: String, val y: Int)
data class PerfType800_335(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_335)
data class PerfNested800_335(val x: String, val y: Int)
data class PerfType800_336(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_336)
data class PerfNested800_336(val x: String, val y: Int)
data class PerfType800_337(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_337)
data class PerfNested800_337(val x: String, val y: Int)
data class PerfType800_338(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_338)
data class PerfNested800_338(val x: String, val y: Int)
data class PerfType800_339(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_339)
data class PerfNested800_339(val x: String, val y: Int)
data class PerfType800_340(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_340)
data class PerfNested800_340(val x: String, val y: Int)
data class PerfType800_341(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_341)
data class PerfNested800_341(val x: String, val y: Int)
data class PerfType800_342(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_342)
data class PerfNested800_342(val x: String, val y: Int)
data class PerfType800_343(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_343)
data class PerfNested800_343(val x: String, val y: Int)
data class PerfType800_344(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_344)
data class PerfNested800_344(val x: String, val y: Int)
data class PerfType800_345(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_345)
data class PerfNested800_345(val x: String, val y: Int)
data class PerfType800_346(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_346)
data class PerfNested800_346(val x: String, val y: Int)
data class PerfType800_347(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_347)
data class PerfNested800_347(val x: String, val y: Int)
data class PerfType800_348(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_348)
data class PerfNested800_348(val x: String, val y: Int)
data class PerfType800_349(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_349)
data class PerfNested800_349(val x: String, val y: Int)
data class PerfType800_350(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_350)
data class PerfNested800_350(val x: String, val y: Int)
data class PerfType800_351(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_351)
data class PerfNested800_351(val x: String, val y: Int)
data class PerfType800_352(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_352)
data class PerfNested800_352(val x: String, val y: Int)
data class PerfType800_353(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_353)
data class PerfNested800_353(val x: String, val y: Int)
data class PerfType800_354(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_354)
data class PerfNested800_354(val x: String, val y: Int)
data class PerfType800_355(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_355)
data class PerfNested800_355(val x: String, val y: Int)
data class PerfType800_356(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_356)
data class PerfNested800_356(val x: String, val y: Int)
data class PerfType800_357(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_357)
data class PerfNested800_357(val x: String, val y: Int)
data class PerfType800_358(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_358)
data class PerfNested800_358(val x: String, val y: Int)
data class PerfType800_359(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_359)
data class PerfNested800_359(val x: String, val y: Int)
data class PerfType800_360(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_360)
data class PerfNested800_360(val x: String, val y: Int)
data class PerfType800_361(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_361)
data class PerfNested800_361(val x: String, val y: Int)
data class PerfType800_362(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_362)
data class PerfNested800_362(val x: String, val y: Int)
data class PerfType800_363(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_363)
data class PerfNested800_363(val x: String, val y: Int)
data class PerfType800_364(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_364)
data class PerfNested800_364(val x: String, val y: Int)
data class PerfType800_365(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_365)
data class PerfNested800_365(val x: String, val y: Int)
data class PerfType800_366(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_366)
data class PerfNested800_366(val x: String, val y: Int)
data class PerfType800_367(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_367)
data class PerfNested800_367(val x: String, val y: Int)
data class PerfType800_368(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_368)
data class PerfNested800_368(val x: String, val y: Int)
data class PerfType800_369(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_369)
data class PerfNested800_369(val x: String, val y: Int)
data class PerfType800_370(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_370)
data class PerfNested800_370(val x: String, val y: Int)
data class PerfType800_371(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_371)
data class PerfNested800_371(val x: String, val y: Int)
data class PerfType800_372(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_372)
data class PerfNested800_372(val x: String, val y: Int)
data class PerfType800_373(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_373)
data class PerfNested800_373(val x: String, val y: Int)
data class PerfType800_374(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_374)
data class PerfNested800_374(val x: String, val y: Int)
data class PerfType800_375(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_375)
data class PerfNested800_375(val x: String, val y: Int)
data class PerfType800_376(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_376)
data class PerfNested800_376(val x: String, val y: Int)
data class PerfType800_377(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_377)
data class PerfNested800_377(val x: String, val y: Int)
data class PerfType800_378(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_378)
data class PerfNested800_378(val x: String, val y: Int)
data class PerfType800_379(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_379)
data class PerfNested800_379(val x: String, val y: Int)
data class PerfType800_380(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_380)
data class PerfNested800_380(val x: String, val y: Int)
data class PerfType800_381(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_381)
data class PerfNested800_381(val x: String, val y: Int)
data class PerfType800_382(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_382)
data class PerfNested800_382(val x: String, val y: Int)
data class PerfType800_383(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_383)
data class PerfNested800_383(val x: String, val y: Int)
data class PerfType800_384(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_384)
data class PerfNested800_384(val x: String, val y: Int)
data class PerfType800_385(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_385)
data class PerfNested800_385(val x: String, val y: Int)
data class PerfType800_386(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_386)
data class PerfNested800_386(val x: String, val y: Int)
data class PerfType800_387(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_387)
data class PerfNested800_387(val x: String, val y: Int)
data class PerfType800_388(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_388)
data class PerfNested800_388(val x: String, val y: Int)
data class PerfType800_389(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_389)
data class PerfNested800_389(val x: String, val y: Int)
data class PerfType800_390(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_390)
data class PerfNested800_390(val x: String, val y: Int)
data class PerfType800_391(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_391)
data class PerfNested800_391(val x: String, val y: Int)
data class PerfType800_392(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_392)
data class PerfNested800_392(val x: String, val y: Int)
data class PerfType800_393(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_393)
data class PerfNested800_393(val x: String, val y: Int)
data class PerfType800_394(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_394)
data class PerfNested800_394(val x: String, val y: Int)
data class PerfType800_395(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_395)
data class PerfNested800_395(val x: String, val y: Int)
data class PerfType800_396(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_396)
data class PerfNested800_396(val x: String, val y: Int)
data class PerfType800_397(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_397)
data class PerfNested800_397(val x: String, val y: Int)
data class PerfType800_398(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_398)
data class PerfNested800_398(val x: String, val y: Int)
data class PerfType800_399(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_399)
data class PerfNested800_399(val x: String, val y: Int)
data class PerfType800_400(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_400)
data class PerfNested800_400(val x: String, val y: Int)
data class PerfType800_401(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_401)
data class PerfNested800_401(val x: String, val y: Int)
data class PerfType800_402(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_402)
data class PerfNested800_402(val x: String, val y: Int)
data class PerfType800_403(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_403)
data class PerfNested800_403(val x: String, val y: Int)
data class PerfType800_404(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_404)
data class PerfNested800_404(val x: String, val y: Int)
data class PerfType800_405(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_405)
data class PerfNested800_405(val x: String, val y: Int)
data class PerfType800_406(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_406)
data class PerfNested800_406(val x: String, val y: Int)
data class PerfType800_407(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_407)
data class PerfNested800_407(val x: String, val y: Int)
data class PerfType800_408(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_408)
data class PerfNested800_408(val x: String, val y: Int)
data class PerfType800_409(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_409)
data class PerfNested800_409(val x: String, val y: Int)
data class PerfType800_410(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_410)
data class PerfNested800_410(val x: String, val y: Int)
data class PerfType800_411(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_411)
data class PerfNested800_411(val x: String, val y: Int)
data class PerfType800_412(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_412)
data class PerfNested800_412(val x: String, val y: Int)
data class PerfType800_413(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_413)
data class PerfNested800_413(val x: String, val y: Int)
data class PerfType800_414(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_414)
data class PerfNested800_414(val x: String, val y: Int)
data class PerfType800_415(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_415)
data class PerfNested800_415(val x: String, val y: Int)
data class PerfType800_416(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_416)
data class PerfNested800_416(val x: String, val y: Int)
data class PerfType800_417(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_417)
data class PerfNested800_417(val x: String, val y: Int)
data class PerfType800_418(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_418)
data class PerfNested800_418(val x: String, val y: Int)
data class PerfType800_419(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_419)
data class PerfNested800_419(val x: String, val y: Int)
data class PerfType800_420(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_420)
data class PerfNested800_420(val x: String, val y: Int)
data class PerfType800_421(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_421)
data class PerfNested800_421(val x: String, val y: Int)
data class PerfType800_422(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_422)
data class PerfNested800_422(val x: String, val y: Int)
data class PerfType800_423(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_423)
data class PerfNested800_423(val x: String, val y: Int)
data class PerfType800_424(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_424)
data class PerfNested800_424(val x: String, val y: Int)
data class PerfType800_425(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_425)
data class PerfNested800_425(val x: String, val y: Int)
data class PerfType800_426(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_426)
data class PerfNested800_426(val x: String, val y: Int)
data class PerfType800_427(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_427)
data class PerfNested800_427(val x: String, val y: Int)
data class PerfType800_428(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_428)
data class PerfNested800_428(val x: String, val y: Int)
data class PerfType800_429(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_429)
data class PerfNested800_429(val x: String, val y: Int)
data class PerfType800_430(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_430)
data class PerfNested800_430(val x: String, val y: Int)
data class PerfType800_431(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_431)
data class PerfNested800_431(val x: String, val y: Int)
data class PerfType800_432(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_432)
data class PerfNested800_432(val x: String, val y: Int)
data class PerfType800_433(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_433)
data class PerfNested800_433(val x: String, val y: Int)
data class PerfType800_434(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_434)
data class PerfNested800_434(val x: String, val y: Int)
data class PerfType800_435(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_435)
data class PerfNested800_435(val x: String, val y: Int)
data class PerfType800_436(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_436)
data class PerfNested800_436(val x: String, val y: Int)
data class PerfType800_437(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_437)
data class PerfNested800_437(val x: String, val y: Int)
data class PerfType800_438(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_438)
data class PerfNested800_438(val x: String, val y: Int)
data class PerfType800_439(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_439)
data class PerfNested800_439(val x: String, val y: Int)
data class PerfType800_440(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_440)
data class PerfNested800_440(val x: String, val y: Int)
data class PerfType800_441(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_441)
data class PerfNested800_441(val x: String, val y: Int)
data class PerfType800_442(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_442)
data class PerfNested800_442(val x: String, val y: Int)
data class PerfType800_443(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_443)
data class PerfNested800_443(val x: String, val y: Int)
data class PerfType800_444(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_444)
data class PerfNested800_444(val x: String, val y: Int)
data class PerfType800_445(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_445)
data class PerfNested800_445(val x: String, val y: Int)
data class PerfType800_446(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_446)
data class PerfNested800_446(val x: String, val y: Int)
data class PerfType800_447(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_447)
data class PerfNested800_447(val x: String, val y: Int)
data class PerfType800_448(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_448)
data class PerfNested800_448(val x: String, val y: Int)
data class PerfType800_449(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_449)
data class PerfNested800_449(val x: String, val y: Int)
data class PerfType800_450(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_450)
data class PerfNested800_450(val x: String, val y: Int)
data class PerfType800_451(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_451)
data class PerfNested800_451(val x: String, val y: Int)
data class PerfType800_452(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_452)
data class PerfNested800_452(val x: String, val y: Int)
data class PerfType800_453(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_453)
data class PerfNested800_453(val x: String, val y: Int)
data class PerfType800_454(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_454)
data class PerfNested800_454(val x: String, val y: Int)
data class PerfType800_455(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_455)
data class PerfNested800_455(val x: String, val y: Int)
data class PerfType800_456(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_456)
data class PerfNested800_456(val x: String, val y: Int)
data class PerfType800_457(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_457)
data class PerfNested800_457(val x: String, val y: Int)
data class PerfType800_458(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_458)
data class PerfNested800_458(val x: String, val y: Int)
data class PerfType800_459(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_459)
data class PerfNested800_459(val x: String, val y: Int)
data class PerfType800_460(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_460)
data class PerfNested800_460(val x: String, val y: Int)
data class PerfType800_461(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_461)
data class PerfNested800_461(val x: String, val y: Int)
data class PerfType800_462(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_462)
data class PerfNested800_462(val x: String, val y: Int)
data class PerfType800_463(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_463)
data class PerfNested800_463(val x: String, val y: Int)
data class PerfType800_464(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_464)
data class PerfNested800_464(val x: String, val y: Int)
data class PerfType800_465(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_465)
data class PerfNested800_465(val x: String, val y: Int)
data class PerfType800_466(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_466)
data class PerfNested800_466(val x: String, val y: Int)
data class PerfType800_467(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_467)
data class PerfNested800_467(val x: String, val y: Int)
data class PerfType800_468(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_468)
data class PerfNested800_468(val x: String, val y: Int)
data class PerfType800_469(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_469)
data class PerfNested800_469(val x: String, val y: Int)
data class PerfType800_470(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_470)
data class PerfNested800_470(val x: String, val y: Int)
data class PerfType800_471(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_471)
data class PerfNested800_471(val x: String, val y: Int)
data class PerfType800_472(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_472)
data class PerfNested800_472(val x: String, val y: Int)
data class PerfType800_473(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_473)
data class PerfNested800_473(val x: String, val y: Int)
data class PerfType800_474(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_474)
data class PerfNested800_474(val x: String, val y: Int)
data class PerfType800_475(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_475)
data class PerfNested800_475(val x: String, val y: Int)
data class PerfType800_476(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_476)
data class PerfNested800_476(val x: String, val y: Int)
data class PerfType800_477(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_477)
data class PerfNested800_477(val x: String, val y: Int)
data class PerfType800_478(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_478)
data class PerfNested800_478(val x: String, val y: Int)
data class PerfType800_479(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_479)
data class PerfNested800_479(val x: String, val y: Int)
data class PerfType800_480(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_480)
data class PerfNested800_480(val x: String, val y: Int)
data class PerfType800_481(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_481)
data class PerfNested800_481(val x: String, val y: Int)
data class PerfType800_482(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_482)
data class PerfNested800_482(val x: String, val y: Int)
data class PerfType800_483(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_483)
data class PerfNested800_483(val x: String, val y: Int)
data class PerfType800_484(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_484)
data class PerfNested800_484(val x: String, val y: Int)
data class PerfType800_485(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_485)
data class PerfNested800_485(val x: String, val y: Int)
data class PerfType800_486(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_486)
data class PerfNested800_486(val x: String, val y: Int)
data class PerfType800_487(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_487)
data class PerfNested800_487(val x: String, val y: Int)
data class PerfType800_488(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_488)
data class PerfNested800_488(val x: String, val y: Int)
data class PerfType800_489(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_489)
data class PerfNested800_489(val x: String, val y: Int)
data class PerfType800_490(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_490)
data class PerfNested800_490(val x: String, val y: Int)
data class PerfType800_491(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_491)
data class PerfNested800_491(val x: String, val y: Int)
data class PerfType800_492(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_492)
data class PerfNested800_492(val x: String, val y: Int)
data class PerfType800_493(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_493)
data class PerfNested800_493(val x: String, val y: Int)
data class PerfType800_494(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_494)
data class PerfNested800_494(val x: String, val y: Int)
data class PerfType800_495(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_495)
data class PerfNested800_495(val x: String, val y: Int)
data class PerfType800_496(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_496)
data class PerfNested800_496(val x: String, val y: Int)
data class PerfType800_497(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_497)
data class PerfNested800_497(val x: String, val y: Int)
data class PerfType800_498(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_498)
data class PerfNested800_498(val x: String, val y: Int)
data class PerfType800_499(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_499)
data class PerfNested800_499(val x: String, val y: Int)
data class PerfType800_500(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_500)
data class PerfNested800_500(val x: String, val y: Int)
data class PerfType800_501(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_501)
data class PerfNested800_501(val x: String, val y: Int)
data class PerfType800_502(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_502)
data class PerfNested800_502(val x: String, val y: Int)
data class PerfType800_503(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_503)
data class PerfNested800_503(val x: String, val y: Int)
data class PerfType800_504(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_504)
data class PerfNested800_504(val x: String, val y: Int)
data class PerfType800_505(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_505)
data class PerfNested800_505(val x: String, val y: Int)
data class PerfType800_506(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_506)
data class PerfNested800_506(val x: String, val y: Int)
data class PerfType800_507(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_507)
data class PerfNested800_507(val x: String, val y: Int)
data class PerfType800_508(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_508)
data class PerfNested800_508(val x: String, val y: Int)
data class PerfType800_509(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_509)
data class PerfNested800_509(val x: String, val y: Int)
data class PerfType800_510(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_510)
data class PerfNested800_510(val x: String, val y: Int)
data class PerfType800_511(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_511)
data class PerfNested800_511(val x: String, val y: Int)
data class PerfType800_512(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_512)
data class PerfNested800_512(val x: String, val y: Int)
data class PerfType800_513(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_513)
data class PerfNested800_513(val x: String, val y: Int)
data class PerfType800_514(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_514)
data class PerfNested800_514(val x: String, val y: Int)
data class PerfType800_515(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_515)
data class PerfNested800_515(val x: String, val y: Int)
data class PerfType800_516(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_516)
data class PerfNested800_516(val x: String, val y: Int)
data class PerfType800_517(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_517)
data class PerfNested800_517(val x: String, val y: Int)
data class PerfType800_518(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_518)
data class PerfNested800_518(val x: String, val y: Int)
data class PerfType800_519(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_519)
data class PerfNested800_519(val x: String, val y: Int)
data class PerfType800_520(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_520)
data class PerfNested800_520(val x: String, val y: Int)
data class PerfType800_521(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_521)
data class PerfNested800_521(val x: String, val y: Int)
data class PerfType800_522(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_522)
data class PerfNested800_522(val x: String, val y: Int)
data class PerfType800_523(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_523)
data class PerfNested800_523(val x: String, val y: Int)
data class PerfType800_524(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_524)
data class PerfNested800_524(val x: String, val y: Int)
data class PerfType800_525(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_525)
data class PerfNested800_525(val x: String, val y: Int)
data class PerfType800_526(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_526)
data class PerfNested800_526(val x: String, val y: Int)
data class PerfType800_527(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_527)
data class PerfNested800_527(val x: String, val y: Int)
data class PerfType800_528(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_528)
data class PerfNested800_528(val x: String, val y: Int)
data class PerfType800_529(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_529)
data class PerfNested800_529(val x: String, val y: Int)
data class PerfType800_530(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_530)
data class PerfNested800_530(val x: String, val y: Int)
data class PerfType800_531(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_531)
data class PerfNested800_531(val x: String, val y: Int)
data class PerfType800_532(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_532)
data class PerfNested800_532(val x: String, val y: Int)
data class PerfType800_533(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_533)
data class PerfNested800_533(val x: String, val y: Int)
data class PerfType800_534(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_534)
data class PerfNested800_534(val x: String, val y: Int)
data class PerfType800_535(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_535)
data class PerfNested800_535(val x: String, val y: Int)
data class PerfType800_536(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_536)
data class PerfNested800_536(val x: String, val y: Int)
data class PerfType800_537(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_537)
data class PerfNested800_537(val x: String, val y: Int)
data class PerfType800_538(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_538)
data class PerfNested800_538(val x: String, val y: Int)
data class PerfType800_539(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_539)
data class PerfNested800_539(val x: String, val y: Int)
data class PerfType800_540(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_540)
data class PerfNested800_540(val x: String, val y: Int)
data class PerfType800_541(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_541)
data class PerfNested800_541(val x: String, val y: Int)
data class PerfType800_542(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_542)
data class PerfNested800_542(val x: String, val y: Int)
data class PerfType800_543(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_543)
data class PerfNested800_543(val x: String, val y: Int)
data class PerfType800_544(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_544)
data class PerfNested800_544(val x: String, val y: Int)
data class PerfType800_545(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_545)
data class PerfNested800_545(val x: String, val y: Int)
data class PerfType800_546(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_546)
data class PerfNested800_546(val x: String, val y: Int)
data class PerfType800_547(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_547)
data class PerfNested800_547(val x: String, val y: Int)
data class PerfType800_548(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_548)
data class PerfNested800_548(val x: String, val y: Int)
data class PerfType800_549(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_549)
data class PerfNested800_549(val x: String, val y: Int)
data class PerfType800_550(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_550)
data class PerfNested800_550(val x: String, val y: Int)
data class PerfType800_551(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_551)
data class PerfNested800_551(val x: String, val y: Int)
data class PerfType800_552(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_552)
data class PerfNested800_552(val x: String, val y: Int)
data class PerfType800_553(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_553)
data class PerfNested800_553(val x: String, val y: Int)
data class PerfType800_554(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_554)
data class PerfNested800_554(val x: String, val y: Int)
data class PerfType800_555(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_555)
data class PerfNested800_555(val x: String, val y: Int)
data class PerfType800_556(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_556)
data class PerfNested800_556(val x: String, val y: Int)
data class PerfType800_557(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_557)
data class PerfNested800_557(val x: String, val y: Int)
data class PerfType800_558(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_558)
data class PerfNested800_558(val x: String, val y: Int)
data class PerfType800_559(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_559)
data class PerfNested800_559(val x: String, val y: Int)
data class PerfType800_560(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_560)
data class PerfNested800_560(val x: String, val y: Int)
data class PerfType800_561(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_561)
data class PerfNested800_561(val x: String, val y: Int)
data class PerfType800_562(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_562)
data class PerfNested800_562(val x: String, val y: Int)
data class PerfType800_563(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_563)
data class PerfNested800_563(val x: String, val y: Int)
data class PerfType800_564(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_564)
data class PerfNested800_564(val x: String, val y: Int)
data class PerfType800_565(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_565)
data class PerfNested800_565(val x: String, val y: Int)
data class PerfType800_566(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_566)
data class PerfNested800_566(val x: String, val y: Int)
data class PerfType800_567(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_567)
data class PerfNested800_567(val x: String, val y: Int)
data class PerfType800_568(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_568)
data class PerfNested800_568(val x: String, val y: Int)
data class PerfType800_569(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_569)
data class PerfNested800_569(val x: String, val y: Int)
data class PerfType800_570(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_570)
data class PerfNested800_570(val x: String, val y: Int)
data class PerfType800_571(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_571)
data class PerfNested800_571(val x: String, val y: Int)
data class PerfType800_572(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_572)
data class PerfNested800_572(val x: String, val y: Int)
data class PerfType800_573(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_573)
data class PerfNested800_573(val x: String, val y: Int)
data class PerfType800_574(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_574)
data class PerfNested800_574(val x: String, val y: Int)
data class PerfType800_575(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_575)
data class PerfNested800_575(val x: String, val y: Int)
data class PerfType800_576(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_576)
data class PerfNested800_576(val x: String, val y: Int)
data class PerfType800_577(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_577)
data class PerfNested800_577(val x: String, val y: Int)
data class PerfType800_578(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_578)
data class PerfNested800_578(val x: String, val y: Int)
data class PerfType800_579(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_579)
data class PerfNested800_579(val x: String, val y: Int)
data class PerfType800_580(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_580)
data class PerfNested800_580(val x: String, val y: Int)
data class PerfType800_581(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_581)
data class PerfNested800_581(val x: String, val y: Int)
data class PerfType800_582(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_582)
data class PerfNested800_582(val x: String, val y: Int)
data class PerfType800_583(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_583)
data class PerfNested800_583(val x: String, val y: Int)
data class PerfType800_584(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_584)
data class PerfNested800_584(val x: String, val y: Int)
data class PerfType800_585(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_585)
data class PerfNested800_585(val x: String, val y: Int)
data class PerfType800_586(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_586)
data class PerfNested800_586(val x: String, val y: Int)
data class PerfType800_587(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_587)
data class PerfNested800_587(val x: String, val y: Int)
data class PerfType800_588(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_588)
data class PerfNested800_588(val x: String, val y: Int)
data class PerfType800_589(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_589)
data class PerfNested800_589(val x: String, val y: Int)
data class PerfType800_590(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_590)
data class PerfNested800_590(val x: String, val y: Int)
data class PerfType800_591(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_591)
data class PerfNested800_591(val x: String, val y: Int)
data class PerfType800_592(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_592)
data class PerfNested800_592(val x: String, val y: Int)
data class PerfType800_593(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_593)
data class PerfNested800_593(val x: String, val y: Int)
data class PerfType800_594(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_594)
data class PerfNested800_594(val x: String, val y: Int)
data class PerfType800_595(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_595)
data class PerfNested800_595(val x: String, val y: Int)
data class PerfType800_596(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_596)
data class PerfNested800_596(val x: String, val y: Int)
data class PerfType800_597(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_597)
data class PerfNested800_597(val x: String, val y: Int)
data class PerfType800_598(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_598)
data class PerfNested800_598(val x: String, val y: Int)
data class PerfType800_599(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_599)
data class PerfNested800_599(val x: String, val y: Int)
data class PerfType800_600(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_600)
data class PerfNested800_600(val x: String, val y: Int)
data class PerfType800_601(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_601)
data class PerfNested800_601(val x: String, val y: Int)
data class PerfType800_602(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_602)
data class PerfNested800_602(val x: String, val y: Int)
data class PerfType800_603(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_603)
data class PerfNested800_603(val x: String, val y: Int)
data class PerfType800_604(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_604)
data class PerfNested800_604(val x: String, val y: Int)
data class PerfType800_605(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_605)
data class PerfNested800_605(val x: String, val y: Int)
data class PerfType800_606(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_606)
data class PerfNested800_606(val x: String, val y: Int)
data class PerfType800_607(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_607)
data class PerfNested800_607(val x: String, val y: Int)
data class PerfType800_608(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_608)
data class PerfNested800_608(val x: String, val y: Int)
data class PerfType800_609(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_609)
data class PerfNested800_609(val x: String, val y: Int)
data class PerfType800_610(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_610)
data class PerfNested800_610(val x: String, val y: Int)
data class PerfType800_611(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_611)
data class PerfNested800_611(val x: String, val y: Int)
data class PerfType800_612(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_612)
data class PerfNested800_612(val x: String, val y: Int)
data class PerfType800_613(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_613)
data class PerfNested800_613(val x: String, val y: Int)
data class PerfType800_614(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_614)
data class PerfNested800_614(val x: String, val y: Int)
data class PerfType800_615(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_615)
data class PerfNested800_615(val x: String, val y: Int)
data class PerfType800_616(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_616)
data class PerfNested800_616(val x: String, val y: Int)
data class PerfType800_617(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_617)
data class PerfNested800_617(val x: String, val y: Int)
data class PerfType800_618(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_618)
data class PerfNested800_618(val x: String, val y: Int)
data class PerfType800_619(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_619)
data class PerfNested800_619(val x: String, val y: Int)
data class PerfType800_620(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_620)
data class PerfNested800_620(val x: String, val y: Int)
data class PerfType800_621(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_621)
data class PerfNested800_621(val x: String, val y: Int)
data class PerfType800_622(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_622)
data class PerfNested800_622(val x: String, val y: Int)
data class PerfType800_623(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_623)
data class PerfNested800_623(val x: String, val y: Int)
data class PerfType800_624(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_624)
data class PerfNested800_624(val x: String, val y: Int)
data class PerfType800_625(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_625)
data class PerfNested800_625(val x: String, val y: Int)
data class PerfType800_626(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_626)
data class PerfNested800_626(val x: String, val y: Int)
data class PerfType800_627(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_627)
data class PerfNested800_627(val x: String, val y: Int)
data class PerfType800_628(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_628)
data class PerfNested800_628(val x: String, val y: Int)
data class PerfType800_629(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_629)
data class PerfNested800_629(val x: String, val y: Int)
data class PerfType800_630(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_630)
data class PerfNested800_630(val x: String, val y: Int)
data class PerfType800_631(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_631)
data class PerfNested800_631(val x: String, val y: Int)
data class PerfType800_632(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_632)
data class PerfNested800_632(val x: String, val y: Int)
data class PerfType800_633(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_633)
data class PerfNested800_633(val x: String, val y: Int)
data class PerfType800_634(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_634)
data class PerfNested800_634(val x: String, val y: Int)
data class PerfType800_635(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_635)
data class PerfNested800_635(val x: String, val y: Int)
data class PerfType800_636(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_636)
data class PerfNested800_636(val x: String, val y: Int)
data class PerfType800_637(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_637)
data class PerfNested800_637(val x: String, val y: Int)
data class PerfType800_638(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_638)
data class PerfNested800_638(val x: String, val y: Int)
data class PerfType800_639(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_639)
data class PerfNested800_639(val x: String, val y: Int)
data class PerfType800_640(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_640)
data class PerfNested800_640(val x: String, val y: Int)
data class PerfType800_641(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_641)
data class PerfNested800_641(val x: String, val y: Int)
data class PerfType800_642(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_642)
data class PerfNested800_642(val x: String, val y: Int)
data class PerfType800_643(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_643)
data class PerfNested800_643(val x: String, val y: Int)
data class PerfType800_644(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_644)
data class PerfNested800_644(val x: String, val y: Int)
data class PerfType800_645(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_645)
data class PerfNested800_645(val x: String, val y: Int)
data class PerfType800_646(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_646)
data class PerfNested800_646(val x: String, val y: Int)
data class PerfType800_647(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_647)
data class PerfNested800_647(val x: String, val y: Int)
data class PerfType800_648(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_648)
data class PerfNested800_648(val x: String, val y: Int)
data class PerfType800_649(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_649)
data class PerfNested800_649(val x: String, val y: Int)
data class PerfType800_650(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_650)
data class PerfNested800_650(val x: String, val y: Int)
data class PerfType800_651(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_651)
data class PerfNested800_651(val x: String, val y: Int)
data class PerfType800_652(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_652)
data class PerfNested800_652(val x: String, val y: Int)
data class PerfType800_653(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_653)
data class PerfNested800_653(val x: String, val y: Int)
data class PerfType800_654(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_654)
data class PerfNested800_654(val x: String, val y: Int)
data class PerfType800_655(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_655)
data class PerfNested800_655(val x: String, val y: Int)
data class PerfType800_656(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_656)
data class PerfNested800_656(val x: String, val y: Int)
data class PerfType800_657(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_657)
data class PerfNested800_657(val x: String, val y: Int)
data class PerfType800_658(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_658)
data class PerfNested800_658(val x: String, val y: Int)
data class PerfType800_659(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_659)
data class PerfNested800_659(val x: String, val y: Int)
data class PerfType800_660(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_660)
data class PerfNested800_660(val x: String, val y: Int)
data class PerfType800_661(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_661)
data class PerfNested800_661(val x: String, val y: Int)
data class PerfType800_662(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_662)
data class PerfNested800_662(val x: String, val y: Int)
data class PerfType800_663(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_663)
data class PerfNested800_663(val x: String, val y: Int)
data class PerfType800_664(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_664)
data class PerfNested800_664(val x: String, val y: Int)
data class PerfType800_665(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_665)
data class PerfNested800_665(val x: String, val y: Int)
data class PerfType800_666(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_666)
data class PerfNested800_666(val x: String, val y: Int)
data class PerfType800_667(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_667)
data class PerfNested800_667(val x: String, val y: Int)
data class PerfType800_668(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_668)
data class PerfNested800_668(val x: String, val y: Int)
data class PerfType800_669(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_669)
data class PerfNested800_669(val x: String, val y: Int)
data class PerfType800_670(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_670)
data class PerfNested800_670(val x: String, val y: Int)
data class PerfType800_671(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_671)
data class PerfNested800_671(val x: String, val y: Int)
data class PerfType800_672(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_672)
data class PerfNested800_672(val x: String, val y: Int)
data class PerfType800_673(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_673)
data class PerfNested800_673(val x: String, val y: Int)
data class PerfType800_674(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_674)
data class PerfNested800_674(val x: String, val y: Int)
data class PerfType800_675(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_675)
data class PerfNested800_675(val x: String, val y: Int)
data class PerfType800_676(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_676)
data class PerfNested800_676(val x: String, val y: Int)
data class PerfType800_677(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_677)
data class PerfNested800_677(val x: String, val y: Int)
data class PerfType800_678(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_678)
data class PerfNested800_678(val x: String, val y: Int)
data class PerfType800_679(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_679)
data class PerfNested800_679(val x: String, val y: Int)
data class PerfType800_680(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_680)
data class PerfNested800_680(val x: String, val y: Int)
data class PerfType800_681(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_681)
data class PerfNested800_681(val x: String, val y: Int)
data class PerfType800_682(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_682)
data class PerfNested800_682(val x: String, val y: Int)
data class PerfType800_683(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_683)
data class PerfNested800_683(val x: String, val y: Int)
data class PerfType800_684(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_684)
data class PerfNested800_684(val x: String, val y: Int)
data class PerfType800_685(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_685)
data class PerfNested800_685(val x: String, val y: Int)
data class PerfType800_686(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_686)
data class PerfNested800_686(val x: String, val y: Int)
data class PerfType800_687(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_687)
data class PerfNested800_687(val x: String, val y: Int)
data class PerfType800_688(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_688)
data class PerfNested800_688(val x: String, val y: Int)
data class PerfType800_689(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_689)
data class PerfNested800_689(val x: String, val y: Int)
data class PerfType800_690(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_690)
data class PerfNested800_690(val x: String, val y: Int)
data class PerfType800_691(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_691)
data class PerfNested800_691(val x: String, val y: Int)
data class PerfType800_692(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_692)
data class PerfNested800_692(val x: String, val y: Int)
data class PerfType800_693(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_693)
data class PerfNested800_693(val x: String, val y: Int)
data class PerfType800_694(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_694)
data class PerfNested800_694(val x: String, val y: Int)
data class PerfType800_695(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_695)
data class PerfNested800_695(val x: String, val y: Int)
data class PerfType800_696(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_696)
data class PerfNested800_696(val x: String, val y: Int)
data class PerfType800_697(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_697)
data class PerfNested800_697(val x: String, val y: Int)
data class PerfType800_698(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_698)
data class PerfNested800_698(val x: String, val y: Int)
data class PerfType800_699(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_699)
data class PerfNested800_699(val x: String, val y: Int)
data class PerfType800_700(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_700)
data class PerfNested800_700(val x: String, val y: Int)
data class PerfType800_701(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_701)
data class PerfNested800_701(val x: String, val y: Int)
data class PerfType800_702(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_702)
data class PerfNested800_702(val x: String, val y: Int)
data class PerfType800_703(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_703)
data class PerfNested800_703(val x: String, val y: Int)
data class PerfType800_704(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_704)
data class PerfNested800_704(val x: String, val y: Int)
data class PerfType800_705(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_705)
data class PerfNested800_705(val x: String, val y: Int)
data class PerfType800_706(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_706)
data class PerfNested800_706(val x: String, val y: Int)
data class PerfType800_707(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_707)
data class PerfNested800_707(val x: String, val y: Int)
data class PerfType800_708(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_708)
data class PerfNested800_708(val x: String, val y: Int)
data class PerfType800_709(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_709)
data class PerfNested800_709(val x: String, val y: Int)
data class PerfType800_710(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_710)
data class PerfNested800_710(val x: String, val y: Int)
data class PerfType800_711(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_711)
data class PerfNested800_711(val x: String, val y: Int)
data class PerfType800_712(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_712)
data class PerfNested800_712(val x: String, val y: Int)
data class PerfType800_713(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_713)
data class PerfNested800_713(val x: String, val y: Int)
data class PerfType800_714(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_714)
data class PerfNested800_714(val x: String, val y: Int)
data class PerfType800_715(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_715)
data class PerfNested800_715(val x: String, val y: Int)
data class PerfType800_716(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_716)
data class PerfNested800_716(val x: String, val y: Int)
data class PerfType800_717(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_717)
data class PerfNested800_717(val x: String, val y: Int)
data class PerfType800_718(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_718)
data class PerfNested800_718(val x: String, val y: Int)
data class PerfType800_719(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_719)
data class PerfNested800_719(val x: String, val y: Int)
data class PerfType800_720(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_720)
data class PerfNested800_720(val x: String, val y: Int)
data class PerfType800_721(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_721)
data class PerfNested800_721(val x: String, val y: Int)
data class PerfType800_722(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_722)
data class PerfNested800_722(val x: String, val y: Int)
data class PerfType800_723(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_723)
data class PerfNested800_723(val x: String, val y: Int)
data class PerfType800_724(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_724)
data class PerfNested800_724(val x: String, val y: Int)
data class PerfType800_725(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_725)
data class PerfNested800_725(val x: String, val y: Int)
data class PerfType800_726(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_726)
data class PerfNested800_726(val x: String, val y: Int)
data class PerfType800_727(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_727)
data class PerfNested800_727(val x: String, val y: Int)
data class PerfType800_728(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_728)
data class PerfNested800_728(val x: String, val y: Int)
data class PerfType800_729(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_729)
data class PerfNested800_729(val x: String, val y: Int)
data class PerfType800_730(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_730)
data class PerfNested800_730(val x: String, val y: Int)
data class PerfType800_731(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_731)
data class PerfNested800_731(val x: String, val y: Int)
data class PerfType800_732(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_732)
data class PerfNested800_732(val x: String, val y: Int)
data class PerfType800_733(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_733)
data class PerfNested800_733(val x: String, val y: Int)
data class PerfType800_734(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_734)
data class PerfNested800_734(val x: String, val y: Int)
data class PerfType800_735(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_735)
data class PerfNested800_735(val x: String, val y: Int)
data class PerfType800_736(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_736)
data class PerfNested800_736(val x: String, val y: Int)
data class PerfType800_737(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_737)
data class PerfNested800_737(val x: String, val y: Int)
data class PerfType800_738(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_738)
data class PerfNested800_738(val x: String, val y: Int)
data class PerfType800_739(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_739)
data class PerfNested800_739(val x: String, val y: Int)
data class PerfType800_740(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_740)
data class PerfNested800_740(val x: String, val y: Int)
data class PerfType800_741(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_741)
data class PerfNested800_741(val x: String, val y: Int)
data class PerfType800_742(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_742)
data class PerfNested800_742(val x: String, val y: Int)
data class PerfType800_743(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_743)
data class PerfNested800_743(val x: String, val y: Int)
data class PerfType800_744(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_744)
data class PerfNested800_744(val x: String, val y: Int)
data class PerfType800_745(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_745)
data class PerfNested800_745(val x: String, val y: Int)
data class PerfType800_746(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_746)
data class PerfNested800_746(val x: String, val y: Int)
data class PerfType800_747(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_747)
data class PerfNested800_747(val x: String, val y: Int)
data class PerfType800_748(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_748)
data class PerfNested800_748(val x: String, val y: Int)
data class PerfType800_749(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_749)
data class PerfNested800_749(val x: String, val y: Int)
data class PerfType800_750(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_750)
data class PerfNested800_750(val x: String, val y: Int)
data class PerfType800_751(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_751)
data class PerfNested800_751(val x: String, val y: Int)
data class PerfType800_752(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_752)
data class PerfNested800_752(val x: String, val y: Int)
data class PerfType800_753(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_753)
data class PerfNested800_753(val x: String, val y: Int)
data class PerfType800_754(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_754)
data class PerfNested800_754(val x: String, val y: Int)
data class PerfType800_755(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_755)
data class PerfNested800_755(val x: String, val y: Int)
data class PerfType800_756(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_756)
data class PerfNested800_756(val x: String, val y: Int)
data class PerfType800_757(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_757)
data class PerfNested800_757(val x: String, val y: Int)
data class PerfType800_758(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_758)
data class PerfNested800_758(val x: String, val y: Int)
data class PerfType800_759(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_759)
data class PerfNested800_759(val x: String, val y: Int)
data class PerfType800_760(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_760)
data class PerfNested800_760(val x: String, val y: Int)
data class PerfType800_761(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_761)
data class PerfNested800_761(val x: String, val y: Int)
data class PerfType800_762(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_762)
data class PerfNested800_762(val x: String, val y: Int)
data class PerfType800_763(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_763)
data class PerfNested800_763(val x: String, val y: Int)
data class PerfType800_764(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_764)
data class PerfNested800_764(val x: String, val y: Int)
data class PerfType800_765(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_765)
data class PerfNested800_765(val x: String, val y: Int)
data class PerfType800_766(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_766)
data class PerfNested800_766(val x: String, val y: Int)
data class PerfType800_767(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_767)
data class PerfNested800_767(val x: String, val y: Int)
data class PerfType800_768(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_768)
data class PerfNested800_768(val x: String, val y: Int)
data class PerfType800_769(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_769)
data class PerfNested800_769(val x: String, val y: Int)
data class PerfType800_770(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_770)
data class PerfNested800_770(val x: String, val y: Int)
data class PerfType800_771(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_771)
data class PerfNested800_771(val x: String, val y: Int)
data class PerfType800_772(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_772)
data class PerfNested800_772(val x: String, val y: Int)
data class PerfType800_773(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_773)
data class PerfNested800_773(val x: String, val y: Int)
data class PerfType800_774(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_774)
data class PerfNested800_774(val x: String, val y: Int)
data class PerfType800_775(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_775)
data class PerfNested800_775(val x: String, val y: Int)
data class PerfType800_776(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_776)
data class PerfNested800_776(val x: String, val y: Int)
data class PerfType800_777(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_777)
data class PerfNested800_777(val x: String, val y: Int)
data class PerfType800_778(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_778)
data class PerfNested800_778(val x: String, val y: Int)
data class PerfType800_779(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_779)
data class PerfNested800_779(val x: String, val y: Int)
data class PerfType800_780(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_780)
data class PerfNested800_780(val x: String, val y: Int)
data class PerfType800_781(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_781)
data class PerfNested800_781(val x: String, val y: Int)
data class PerfType800_782(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_782)
data class PerfNested800_782(val x: String, val y: Int)
data class PerfType800_783(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_783)
data class PerfNested800_783(val x: String, val y: Int)
data class PerfType800_784(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_784)
data class PerfNested800_784(val x: String, val y: Int)
data class PerfType800_785(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_785)
data class PerfNested800_785(val x: String, val y: Int)
data class PerfType800_786(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_786)
data class PerfNested800_786(val x: String, val y: Int)
data class PerfType800_787(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_787)
data class PerfNested800_787(val x: String, val y: Int)
data class PerfType800_788(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_788)
data class PerfNested800_788(val x: String, val y: Int)
data class PerfType800_789(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_789)
data class PerfNested800_789(val x: String, val y: Int)
data class PerfType800_790(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_790)
data class PerfNested800_790(val x: String, val y: Int)
data class PerfType800_791(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_791)
data class PerfNested800_791(val x: String, val y: Int)
data class PerfType800_792(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_792)
data class PerfNested800_792(val x: String, val y: Int)
data class PerfType800_793(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_793)
data class PerfNested800_793(val x: String, val y: Int)
data class PerfType800_794(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_794)
data class PerfNested800_794(val x: String, val y: Int)
data class PerfType800_795(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_795)
data class PerfNested800_795(val x: String, val y: Int)
data class PerfType800_796(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_796)
data class PerfNested800_796(val x: String, val y: Int)
data class PerfType800_797(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_797)
data class PerfNested800_797(val x: String, val y: Int)
data class PerfType800_798(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_798)
data class PerfNested800_798(val x: String, val y: Int)
data class PerfType800_799(val f1: String, val f2: Int, val f3: Boolean, val f4: PerfShared800, val f5: PerfNested800_799)
data class PerfNested800_799(val x: String, val y: Int)
fun perfAllTypes800(): List<KType> = listOf(
    typeOf<PerfType800_0>(),
    typeOf<PerfType800_1>(),
    typeOf<PerfType800_2>(),
    typeOf<PerfType800_3>(),
    typeOf<PerfType800_4>(),
    typeOf<PerfType800_5>(),
    typeOf<PerfType800_6>(),
    typeOf<PerfType800_7>(),
    typeOf<PerfType800_8>(),
    typeOf<PerfType800_9>(),
    typeOf<PerfType800_10>(),
    typeOf<PerfType800_11>(),
    typeOf<PerfType800_12>(),
    typeOf<PerfType800_13>(),
    typeOf<PerfType800_14>(),
    typeOf<PerfType800_15>(),
    typeOf<PerfType800_16>(),
    typeOf<PerfType800_17>(),
    typeOf<PerfType800_18>(),
    typeOf<PerfType800_19>(),
    typeOf<PerfType800_20>(),
    typeOf<PerfType800_21>(),
    typeOf<PerfType800_22>(),
    typeOf<PerfType800_23>(),
    typeOf<PerfType800_24>(),
    typeOf<PerfType800_25>(),
    typeOf<PerfType800_26>(),
    typeOf<PerfType800_27>(),
    typeOf<PerfType800_28>(),
    typeOf<PerfType800_29>(),
    typeOf<PerfType800_30>(),
    typeOf<PerfType800_31>(),
    typeOf<PerfType800_32>(),
    typeOf<PerfType800_33>(),
    typeOf<PerfType800_34>(),
    typeOf<PerfType800_35>(),
    typeOf<PerfType800_36>(),
    typeOf<PerfType800_37>(),
    typeOf<PerfType800_38>(),
    typeOf<PerfType800_39>(),
    typeOf<PerfType800_40>(),
    typeOf<PerfType800_41>(),
    typeOf<PerfType800_42>(),
    typeOf<PerfType800_43>(),
    typeOf<PerfType800_44>(),
    typeOf<PerfType800_45>(),
    typeOf<PerfType800_46>(),
    typeOf<PerfType800_47>(),
    typeOf<PerfType800_48>(),
    typeOf<PerfType800_49>(),
    typeOf<PerfType800_50>(),
    typeOf<PerfType800_51>(),
    typeOf<PerfType800_52>(),
    typeOf<PerfType800_53>(),
    typeOf<PerfType800_54>(),
    typeOf<PerfType800_55>(),
    typeOf<PerfType800_56>(),
    typeOf<PerfType800_57>(),
    typeOf<PerfType800_58>(),
    typeOf<PerfType800_59>(),
    typeOf<PerfType800_60>(),
    typeOf<PerfType800_61>(),
    typeOf<PerfType800_62>(),
    typeOf<PerfType800_63>(),
    typeOf<PerfType800_64>(),
    typeOf<PerfType800_65>(),
    typeOf<PerfType800_66>(),
    typeOf<PerfType800_67>(),
    typeOf<PerfType800_68>(),
    typeOf<PerfType800_69>(),
    typeOf<PerfType800_70>(),
    typeOf<PerfType800_71>(),
    typeOf<PerfType800_72>(),
    typeOf<PerfType800_73>(),
    typeOf<PerfType800_74>(),
    typeOf<PerfType800_75>(),
    typeOf<PerfType800_76>(),
    typeOf<PerfType800_77>(),
    typeOf<PerfType800_78>(),
    typeOf<PerfType800_79>(),
    typeOf<PerfType800_80>(),
    typeOf<PerfType800_81>(),
    typeOf<PerfType800_82>(),
    typeOf<PerfType800_83>(),
    typeOf<PerfType800_84>(),
    typeOf<PerfType800_85>(),
    typeOf<PerfType800_86>(),
    typeOf<PerfType800_87>(),
    typeOf<PerfType800_88>(),
    typeOf<PerfType800_89>(),
    typeOf<PerfType800_90>(),
    typeOf<PerfType800_91>(),
    typeOf<PerfType800_92>(),
    typeOf<PerfType800_93>(),
    typeOf<PerfType800_94>(),
    typeOf<PerfType800_95>(),
    typeOf<PerfType800_96>(),
    typeOf<PerfType800_97>(),
    typeOf<PerfType800_98>(),
    typeOf<PerfType800_99>(),
    typeOf<PerfType800_100>(),
    typeOf<PerfType800_101>(),
    typeOf<PerfType800_102>(),
    typeOf<PerfType800_103>(),
    typeOf<PerfType800_104>(),
    typeOf<PerfType800_105>(),
    typeOf<PerfType800_106>(),
    typeOf<PerfType800_107>(),
    typeOf<PerfType800_108>(),
    typeOf<PerfType800_109>(),
    typeOf<PerfType800_110>(),
    typeOf<PerfType800_111>(),
    typeOf<PerfType800_112>(),
    typeOf<PerfType800_113>(),
    typeOf<PerfType800_114>(),
    typeOf<PerfType800_115>(),
    typeOf<PerfType800_116>(),
    typeOf<PerfType800_117>(),
    typeOf<PerfType800_118>(),
    typeOf<PerfType800_119>(),
    typeOf<PerfType800_120>(),
    typeOf<PerfType800_121>(),
    typeOf<PerfType800_122>(),
    typeOf<PerfType800_123>(),
    typeOf<PerfType800_124>(),
    typeOf<PerfType800_125>(),
    typeOf<PerfType800_126>(),
    typeOf<PerfType800_127>(),
    typeOf<PerfType800_128>(),
    typeOf<PerfType800_129>(),
    typeOf<PerfType800_130>(),
    typeOf<PerfType800_131>(),
    typeOf<PerfType800_132>(),
    typeOf<PerfType800_133>(),
    typeOf<PerfType800_134>(),
    typeOf<PerfType800_135>(),
    typeOf<PerfType800_136>(),
    typeOf<PerfType800_137>(),
    typeOf<PerfType800_138>(),
    typeOf<PerfType800_139>(),
    typeOf<PerfType800_140>(),
    typeOf<PerfType800_141>(),
    typeOf<PerfType800_142>(),
    typeOf<PerfType800_143>(),
    typeOf<PerfType800_144>(),
    typeOf<PerfType800_145>(),
    typeOf<PerfType800_146>(),
    typeOf<PerfType800_147>(),
    typeOf<PerfType800_148>(),
    typeOf<PerfType800_149>(),
    typeOf<PerfType800_150>(),
    typeOf<PerfType800_151>(),
    typeOf<PerfType800_152>(),
    typeOf<PerfType800_153>(),
    typeOf<PerfType800_154>(),
    typeOf<PerfType800_155>(),
    typeOf<PerfType800_156>(),
    typeOf<PerfType800_157>(),
    typeOf<PerfType800_158>(),
    typeOf<PerfType800_159>(),
    typeOf<PerfType800_160>(),
    typeOf<PerfType800_161>(),
    typeOf<PerfType800_162>(),
    typeOf<PerfType800_163>(),
    typeOf<PerfType800_164>(),
    typeOf<PerfType800_165>(),
    typeOf<PerfType800_166>(),
    typeOf<PerfType800_167>(),
    typeOf<PerfType800_168>(),
    typeOf<PerfType800_169>(),
    typeOf<PerfType800_170>(),
    typeOf<PerfType800_171>(),
    typeOf<PerfType800_172>(),
    typeOf<PerfType800_173>(),
    typeOf<PerfType800_174>(),
    typeOf<PerfType800_175>(),
    typeOf<PerfType800_176>(),
    typeOf<PerfType800_177>(),
    typeOf<PerfType800_178>(),
    typeOf<PerfType800_179>(),
    typeOf<PerfType800_180>(),
    typeOf<PerfType800_181>(),
    typeOf<PerfType800_182>(),
    typeOf<PerfType800_183>(),
    typeOf<PerfType800_184>(),
    typeOf<PerfType800_185>(),
    typeOf<PerfType800_186>(),
    typeOf<PerfType800_187>(),
    typeOf<PerfType800_188>(),
    typeOf<PerfType800_189>(),
    typeOf<PerfType800_190>(),
    typeOf<PerfType800_191>(),
    typeOf<PerfType800_192>(),
    typeOf<PerfType800_193>(),
    typeOf<PerfType800_194>(),
    typeOf<PerfType800_195>(),
    typeOf<PerfType800_196>(),
    typeOf<PerfType800_197>(),
    typeOf<PerfType800_198>(),
    typeOf<PerfType800_199>(),
    typeOf<PerfType800_200>(),
    typeOf<PerfType800_201>(),
    typeOf<PerfType800_202>(),
    typeOf<PerfType800_203>(),
    typeOf<PerfType800_204>(),
    typeOf<PerfType800_205>(),
    typeOf<PerfType800_206>(),
    typeOf<PerfType800_207>(),
    typeOf<PerfType800_208>(),
    typeOf<PerfType800_209>(),
    typeOf<PerfType800_210>(),
    typeOf<PerfType800_211>(),
    typeOf<PerfType800_212>(),
    typeOf<PerfType800_213>(),
    typeOf<PerfType800_214>(),
    typeOf<PerfType800_215>(),
    typeOf<PerfType800_216>(),
    typeOf<PerfType800_217>(),
    typeOf<PerfType800_218>(),
    typeOf<PerfType800_219>(),
    typeOf<PerfType800_220>(),
    typeOf<PerfType800_221>(),
    typeOf<PerfType800_222>(),
    typeOf<PerfType800_223>(),
    typeOf<PerfType800_224>(),
    typeOf<PerfType800_225>(),
    typeOf<PerfType800_226>(),
    typeOf<PerfType800_227>(),
    typeOf<PerfType800_228>(),
    typeOf<PerfType800_229>(),
    typeOf<PerfType800_230>(),
    typeOf<PerfType800_231>(),
    typeOf<PerfType800_232>(),
    typeOf<PerfType800_233>(),
    typeOf<PerfType800_234>(),
    typeOf<PerfType800_235>(),
    typeOf<PerfType800_236>(),
    typeOf<PerfType800_237>(),
    typeOf<PerfType800_238>(),
    typeOf<PerfType800_239>(),
    typeOf<PerfType800_240>(),
    typeOf<PerfType800_241>(),
    typeOf<PerfType800_242>(),
    typeOf<PerfType800_243>(),
    typeOf<PerfType800_244>(),
    typeOf<PerfType800_245>(),
    typeOf<PerfType800_246>(),
    typeOf<PerfType800_247>(),
    typeOf<PerfType800_248>(),
    typeOf<PerfType800_249>(),
    typeOf<PerfType800_250>(),
    typeOf<PerfType800_251>(),
    typeOf<PerfType800_252>(),
    typeOf<PerfType800_253>(),
    typeOf<PerfType800_254>(),
    typeOf<PerfType800_255>(),
    typeOf<PerfType800_256>(),
    typeOf<PerfType800_257>(),
    typeOf<PerfType800_258>(),
    typeOf<PerfType800_259>(),
    typeOf<PerfType800_260>(),
    typeOf<PerfType800_261>(),
    typeOf<PerfType800_262>(),
    typeOf<PerfType800_263>(),
    typeOf<PerfType800_264>(),
    typeOf<PerfType800_265>(),
    typeOf<PerfType800_266>(),
    typeOf<PerfType800_267>(),
    typeOf<PerfType800_268>(),
    typeOf<PerfType800_269>(),
    typeOf<PerfType800_270>(),
    typeOf<PerfType800_271>(),
    typeOf<PerfType800_272>(),
    typeOf<PerfType800_273>(),
    typeOf<PerfType800_274>(),
    typeOf<PerfType800_275>(),
    typeOf<PerfType800_276>(),
    typeOf<PerfType800_277>(),
    typeOf<PerfType800_278>(),
    typeOf<PerfType800_279>(),
    typeOf<PerfType800_280>(),
    typeOf<PerfType800_281>(),
    typeOf<PerfType800_282>(),
    typeOf<PerfType800_283>(),
    typeOf<PerfType800_284>(),
    typeOf<PerfType800_285>(),
    typeOf<PerfType800_286>(),
    typeOf<PerfType800_287>(),
    typeOf<PerfType800_288>(),
    typeOf<PerfType800_289>(),
    typeOf<PerfType800_290>(),
    typeOf<PerfType800_291>(),
    typeOf<PerfType800_292>(),
    typeOf<PerfType800_293>(),
    typeOf<PerfType800_294>(),
    typeOf<PerfType800_295>(),
    typeOf<PerfType800_296>(),
    typeOf<PerfType800_297>(),
    typeOf<PerfType800_298>(),
    typeOf<PerfType800_299>(),
    typeOf<PerfType800_300>(),
    typeOf<PerfType800_301>(),
    typeOf<PerfType800_302>(),
    typeOf<PerfType800_303>(),
    typeOf<PerfType800_304>(),
    typeOf<PerfType800_305>(),
    typeOf<PerfType800_306>(),
    typeOf<PerfType800_307>(),
    typeOf<PerfType800_308>(),
    typeOf<PerfType800_309>(),
    typeOf<PerfType800_310>(),
    typeOf<PerfType800_311>(),
    typeOf<PerfType800_312>(),
    typeOf<PerfType800_313>(),
    typeOf<PerfType800_314>(),
    typeOf<PerfType800_315>(),
    typeOf<PerfType800_316>(),
    typeOf<PerfType800_317>(),
    typeOf<PerfType800_318>(),
    typeOf<PerfType800_319>(),
    typeOf<PerfType800_320>(),
    typeOf<PerfType800_321>(),
    typeOf<PerfType800_322>(),
    typeOf<PerfType800_323>(),
    typeOf<PerfType800_324>(),
    typeOf<PerfType800_325>(),
    typeOf<PerfType800_326>(),
    typeOf<PerfType800_327>(),
    typeOf<PerfType800_328>(),
    typeOf<PerfType800_329>(),
    typeOf<PerfType800_330>(),
    typeOf<PerfType800_331>(),
    typeOf<PerfType800_332>(),
    typeOf<PerfType800_333>(),
    typeOf<PerfType800_334>(),
    typeOf<PerfType800_335>(),
    typeOf<PerfType800_336>(),
    typeOf<PerfType800_337>(),
    typeOf<PerfType800_338>(),
    typeOf<PerfType800_339>(),
    typeOf<PerfType800_340>(),
    typeOf<PerfType800_341>(),
    typeOf<PerfType800_342>(),
    typeOf<PerfType800_343>(),
    typeOf<PerfType800_344>(),
    typeOf<PerfType800_345>(),
    typeOf<PerfType800_346>(),
    typeOf<PerfType800_347>(),
    typeOf<PerfType800_348>(),
    typeOf<PerfType800_349>(),
    typeOf<PerfType800_350>(),
    typeOf<PerfType800_351>(),
    typeOf<PerfType800_352>(),
    typeOf<PerfType800_353>(),
    typeOf<PerfType800_354>(),
    typeOf<PerfType800_355>(),
    typeOf<PerfType800_356>(),
    typeOf<PerfType800_357>(),
    typeOf<PerfType800_358>(),
    typeOf<PerfType800_359>(),
    typeOf<PerfType800_360>(),
    typeOf<PerfType800_361>(),
    typeOf<PerfType800_362>(),
    typeOf<PerfType800_363>(),
    typeOf<PerfType800_364>(),
    typeOf<PerfType800_365>(),
    typeOf<PerfType800_366>(),
    typeOf<PerfType800_367>(),
    typeOf<PerfType800_368>(),
    typeOf<PerfType800_369>(),
    typeOf<PerfType800_370>(),
    typeOf<PerfType800_371>(),
    typeOf<PerfType800_372>(),
    typeOf<PerfType800_373>(),
    typeOf<PerfType800_374>(),
    typeOf<PerfType800_375>(),
    typeOf<PerfType800_376>(),
    typeOf<PerfType800_377>(),
    typeOf<PerfType800_378>(),
    typeOf<PerfType800_379>(),
    typeOf<PerfType800_380>(),
    typeOf<PerfType800_381>(),
    typeOf<PerfType800_382>(),
    typeOf<PerfType800_383>(),
    typeOf<PerfType800_384>(),
    typeOf<PerfType800_385>(),
    typeOf<PerfType800_386>(),
    typeOf<PerfType800_387>(),
    typeOf<PerfType800_388>(),
    typeOf<PerfType800_389>(),
    typeOf<PerfType800_390>(),
    typeOf<PerfType800_391>(),
    typeOf<PerfType800_392>(),
    typeOf<PerfType800_393>(),
    typeOf<PerfType800_394>(),
    typeOf<PerfType800_395>(),
    typeOf<PerfType800_396>(),
    typeOf<PerfType800_397>(),
    typeOf<PerfType800_398>(),
    typeOf<PerfType800_399>(),
    typeOf<PerfType800_400>(),
    typeOf<PerfType800_401>(),
    typeOf<PerfType800_402>(),
    typeOf<PerfType800_403>(),
    typeOf<PerfType800_404>(),
    typeOf<PerfType800_405>(),
    typeOf<PerfType800_406>(),
    typeOf<PerfType800_407>(),
    typeOf<PerfType800_408>(),
    typeOf<PerfType800_409>(),
    typeOf<PerfType800_410>(),
    typeOf<PerfType800_411>(),
    typeOf<PerfType800_412>(),
    typeOf<PerfType800_413>(),
    typeOf<PerfType800_414>(),
    typeOf<PerfType800_415>(),
    typeOf<PerfType800_416>(),
    typeOf<PerfType800_417>(),
    typeOf<PerfType800_418>(),
    typeOf<PerfType800_419>(),
    typeOf<PerfType800_420>(),
    typeOf<PerfType800_421>(),
    typeOf<PerfType800_422>(),
    typeOf<PerfType800_423>(),
    typeOf<PerfType800_424>(),
    typeOf<PerfType800_425>(),
    typeOf<PerfType800_426>(),
    typeOf<PerfType800_427>(),
    typeOf<PerfType800_428>(),
    typeOf<PerfType800_429>(),
    typeOf<PerfType800_430>(),
    typeOf<PerfType800_431>(),
    typeOf<PerfType800_432>(),
    typeOf<PerfType800_433>(),
    typeOf<PerfType800_434>(),
    typeOf<PerfType800_435>(),
    typeOf<PerfType800_436>(),
    typeOf<PerfType800_437>(),
    typeOf<PerfType800_438>(),
    typeOf<PerfType800_439>(),
    typeOf<PerfType800_440>(),
    typeOf<PerfType800_441>(),
    typeOf<PerfType800_442>(),
    typeOf<PerfType800_443>(),
    typeOf<PerfType800_444>(),
    typeOf<PerfType800_445>(),
    typeOf<PerfType800_446>(),
    typeOf<PerfType800_447>(),
    typeOf<PerfType800_448>(),
    typeOf<PerfType800_449>(),
    typeOf<PerfType800_450>(),
    typeOf<PerfType800_451>(),
    typeOf<PerfType800_452>(),
    typeOf<PerfType800_453>(),
    typeOf<PerfType800_454>(),
    typeOf<PerfType800_455>(),
    typeOf<PerfType800_456>(),
    typeOf<PerfType800_457>(),
    typeOf<PerfType800_458>(),
    typeOf<PerfType800_459>(),
    typeOf<PerfType800_460>(),
    typeOf<PerfType800_461>(),
    typeOf<PerfType800_462>(),
    typeOf<PerfType800_463>(),
    typeOf<PerfType800_464>(),
    typeOf<PerfType800_465>(),
    typeOf<PerfType800_466>(),
    typeOf<PerfType800_467>(),
    typeOf<PerfType800_468>(),
    typeOf<PerfType800_469>(),
    typeOf<PerfType800_470>(),
    typeOf<PerfType800_471>(),
    typeOf<PerfType800_472>(),
    typeOf<PerfType800_473>(),
    typeOf<PerfType800_474>(),
    typeOf<PerfType800_475>(),
    typeOf<PerfType800_476>(),
    typeOf<PerfType800_477>(),
    typeOf<PerfType800_478>(),
    typeOf<PerfType800_479>(),
    typeOf<PerfType800_480>(),
    typeOf<PerfType800_481>(),
    typeOf<PerfType800_482>(),
    typeOf<PerfType800_483>(),
    typeOf<PerfType800_484>(),
    typeOf<PerfType800_485>(),
    typeOf<PerfType800_486>(),
    typeOf<PerfType800_487>(),
    typeOf<PerfType800_488>(),
    typeOf<PerfType800_489>(),
    typeOf<PerfType800_490>(),
    typeOf<PerfType800_491>(),
    typeOf<PerfType800_492>(),
    typeOf<PerfType800_493>(),
    typeOf<PerfType800_494>(),
    typeOf<PerfType800_495>(),
    typeOf<PerfType800_496>(),
    typeOf<PerfType800_497>(),
    typeOf<PerfType800_498>(),
    typeOf<PerfType800_499>(),
    typeOf<PerfType800_500>(),
    typeOf<PerfType800_501>(),
    typeOf<PerfType800_502>(),
    typeOf<PerfType800_503>(),
    typeOf<PerfType800_504>(),
    typeOf<PerfType800_505>(),
    typeOf<PerfType800_506>(),
    typeOf<PerfType800_507>(),
    typeOf<PerfType800_508>(),
    typeOf<PerfType800_509>(),
    typeOf<PerfType800_510>(),
    typeOf<PerfType800_511>(),
    typeOf<PerfType800_512>(),
    typeOf<PerfType800_513>(),
    typeOf<PerfType800_514>(),
    typeOf<PerfType800_515>(),
    typeOf<PerfType800_516>(),
    typeOf<PerfType800_517>(),
    typeOf<PerfType800_518>(),
    typeOf<PerfType800_519>(),
    typeOf<PerfType800_520>(),
    typeOf<PerfType800_521>(),
    typeOf<PerfType800_522>(),
    typeOf<PerfType800_523>(),
    typeOf<PerfType800_524>(),
    typeOf<PerfType800_525>(),
    typeOf<PerfType800_526>(),
    typeOf<PerfType800_527>(),
    typeOf<PerfType800_528>(),
    typeOf<PerfType800_529>(),
    typeOf<PerfType800_530>(),
    typeOf<PerfType800_531>(),
    typeOf<PerfType800_532>(),
    typeOf<PerfType800_533>(),
    typeOf<PerfType800_534>(),
    typeOf<PerfType800_535>(),
    typeOf<PerfType800_536>(),
    typeOf<PerfType800_537>(),
    typeOf<PerfType800_538>(),
    typeOf<PerfType800_539>(),
    typeOf<PerfType800_540>(),
    typeOf<PerfType800_541>(),
    typeOf<PerfType800_542>(),
    typeOf<PerfType800_543>(),
    typeOf<PerfType800_544>(),
    typeOf<PerfType800_545>(),
    typeOf<PerfType800_546>(),
    typeOf<PerfType800_547>(),
    typeOf<PerfType800_548>(),
    typeOf<PerfType800_549>(),
    typeOf<PerfType800_550>(),
    typeOf<PerfType800_551>(),
    typeOf<PerfType800_552>(),
    typeOf<PerfType800_553>(),
    typeOf<PerfType800_554>(),
    typeOf<PerfType800_555>(),
    typeOf<PerfType800_556>(),
    typeOf<PerfType800_557>(),
    typeOf<PerfType800_558>(),
    typeOf<PerfType800_559>(),
    typeOf<PerfType800_560>(),
    typeOf<PerfType800_561>(),
    typeOf<PerfType800_562>(),
    typeOf<PerfType800_563>(),
    typeOf<PerfType800_564>(),
    typeOf<PerfType800_565>(),
    typeOf<PerfType800_566>(),
    typeOf<PerfType800_567>(),
    typeOf<PerfType800_568>(),
    typeOf<PerfType800_569>(),
    typeOf<PerfType800_570>(),
    typeOf<PerfType800_571>(),
    typeOf<PerfType800_572>(),
    typeOf<PerfType800_573>(),
    typeOf<PerfType800_574>(),
    typeOf<PerfType800_575>(),
    typeOf<PerfType800_576>(),
    typeOf<PerfType800_577>(),
    typeOf<PerfType800_578>(),
    typeOf<PerfType800_579>(),
    typeOf<PerfType800_580>(),
    typeOf<PerfType800_581>(),
    typeOf<PerfType800_582>(),
    typeOf<PerfType800_583>(),
    typeOf<PerfType800_584>(),
    typeOf<PerfType800_585>(),
    typeOf<PerfType800_586>(),
    typeOf<PerfType800_587>(),
    typeOf<PerfType800_588>(),
    typeOf<PerfType800_589>(),
    typeOf<PerfType800_590>(),
    typeOf<PerfType800_591>(),
    typeOf<PerfType800_592>(),
    typeOf<PerfType800_593>(),
    typeOf<PerfType800_594>(),
    typeOf<PerfType800_595>(),
    typeOf<PerfType800_596>(),
    typeOf<PerfType800_597>(),
    typeOf<PerfType800_598>(),
    typeOf<PerfType800_599>(),
    typeOf<PerfType800_600>(),
    typeOf<PerfType800_601>(),
    typeOf<PerfType800_602>(),
    typeOf<PerfType800_603>(),
    typeOf<PerfType800_604>(),
    typeOf<PerfType800_605>(),
    typeOf<PerfType800_606>(),
    typeOf<PerfType800_607>(),
    typeOf<PerfType800_608>(),
    typeOf<PerfType800_609>(),
    typeOf<PerfType800_610>(),
    typeOf<PerfType800_611>(),
    typeOf<PerfType800_612>(),
    typeOf<PerfType800_613>(),
    typeOf<PerfType800_614>(),
    typeOf<PerfType800_615>(),
    typeOf<PerfType800_616>(),
    typeOf<PerfType800_617>(),
    typeOf<PerfType800_618>(),
    typeOf<PerfType800_619>(),
    typeOf<PerfType800_620>(),
    typeOf<PerfType800_621>(),
    typeOf<PerfType800_622>(),
    typeOf<PerfType800_623>(),
    typeOf<PerfType800_624>(),
    typeOf<PerfType800_625>(),
    typeOf<PerfType800_626>(),
    typeOf<PerfType800_627>(),
    typeOf<PerfType800_628>(),
    typeOf<PerfType800_629>(),
    typeOf<PerfType800_630>(),
    typeOf<PerfType800_631>(),
    typeOf<PerfType800_632>(),
    typeOf<PerfType800_633>(),
    typeOf<PerfType800_634>(),
    typeOf<PerfType800_635>(),
    typeOf<PerfType800_636>(),
    typeOf<PerfType800_637>(),
    typeOf<PerfType800_638>(),
    typeOf<PerfType800_639>(),
    typeOf<PerfType800_640>(),
    typeOf<PerfType800_641>(),
    typeOf<PerfType800_642>(),
    typeOf<PerfType800_643>(),
    typeOf<PerfType800_644>(),
    typeOf<PerfType800_645>(),
    typeOf<PerfType800_646>(),
    typeOf<PerfType800_647>(),
    typeOf<PerfType800_648>(),
    typeOf<PerfType800_649>(),
    typeOf<PerfType800_650>(),
    typeOf<PerfType800_651>(),
    typeOf<PerfType800_652>(),
    typeOf<PerfType800_653>(),
    typeOf<PerfType800_654>(),
    typeOf<PerfType800_655>(),
    typeOf<PerfType800_656>(),
    typeOf<PerfType800_657>(),
    typeOf<PerfType800_658>(),
    typeOf<PerfType800_659>(),
    typeOf<PerfType800_660>(),
    typeOf<PerfType800_661>(),
    typeOf<PerfType800_662>(),
    typeOf<PerfType800_663>(),
    typeOf<PerfType800_664>(),
    typeOf<PerfType800_665>(),
    typeOf<PerfType800_666>(),
    typeOf<PerfType800_667>(),
    typeOf<PerfType800_668>(),
    typeOf<PerfType800_669>(),
    typeOf<PerfType800_670>(),
    typeOf<PerfType800_671>(),
    typeOf<PerfType800_672>(),
    typeOf<PerfType800_673>(),
    typeOf<PerfType800_674>(),
    typeOf<PerfType800_675>(),
    typeOf<PerfType800_676>(),
    typeOf<PerfType800_677>(),
    typeOf<PerfType800_678>(),
    typeOf<PerfType800_679>(),
    typeOf<PerfType800_680>(),
    typeOf<PerfType800_681>(),
    typeOf<PerfType800_682>(),
    typeOf<PerfType800_683>(),
    typeOf<PerfType800_684>(),
    typeOf<PerfType800_685>(),
    typeOf<PerfType800_686>(),
    typeOf<PerfType800_687>(),
    typeOf<PerfType800_688>(),
    typeOf<PerfType800_689>(),
    typeOf<PerfType800_690>(),
    typeOf<PerfType800_691>(),
    typeOf<PerfType800_692>(),
    typeOf<PerfType800_693>(),
    typeOf<PerfType800_694>(),
    typeOf<PerfType800_695>(),
    typeOf<PerfType800_696>(),
    typeOf<PerfType800_697>(),
    typeOf<PerfType800_698>(),
    typeOf<PerfType800_699>(),
    typeOf<PerfType800_700>(),
    typeOf<PerfType800_701>(),
    typeOf<PerfType800_702>(),
    typeOf<PerfType800_703>(),
    typeOf<PerfType800_704>(),
    typeOf<PerfType800_705>(),
    typeOf<PerfType800_706>(),
    typeOf<PerfType800_707>(),
    typeOf<PerfType800_708>(),
    typeOf<PerfType800_709>(),
    typeOf<PerfType800_710>(),
    typeOf<PerfType800_711>(),
    typeOf<PerfType800_712>(),
    typeOf<PerfType800_713>(),
    typeOf<PerfType800_714>(),
    typeOf<PerfType800_715>(),
    typeOf<PerfType800_716>(),
    typeOf<PerfType800_717>(),
    typeOf<PerfType800_718>(),
    typeOf<PerfType800_719>(),
    typeOf<PerfType800_720>(),
    typeOf<PerfType800_721>(),
    typeOf<PerfType800_722>(),
    typeOf<PerfType800_723>(),
    typeOf<PerfType800_724>(),
    typeOf<PerfType800_725>(),
    typeOf<PerfType800_726>(),
    typeOf<PerfType800_727>(),
    typeOf<PerfType800_728>(),
    typeOf<PerfType800_729>(),
    typeOf<PerfType800_730>(),
    typeOf<PerfType800_731>(),
    typeOf<PerfType800_732>(),
    typeOf<PerfType800_733>(),
    typeOf<PerfType800_734>(),
    typeOf<PerfType800_735>(),
    typeOf<PerfType800_736>(),
    typeOf<PerfType800_737>(),
    typeOf<PerfType800_738>(),
    typeOf<PerfType800_739>(),
    typeOf<PerfType800_740>(),
    typeOf<PerfType800_741>(),
    typeOf<PerfType800_742>(),
    typeOf<PerfType800_743>(),
    typeOf<PerfType800_744>(),
    typeOf<PerfType800_745>(),
    typeOf<PerfType800_746>(),
    typeOf<PerfType800_747>(),
    typeOf<PerfType800_748>(),
    typeOf<PerfType800_749>(),
    typeOf<PerfType800_750>(),
    typeOf<PerfType800_751>(),
    typeOf<PerfType800_752>(),
    typeOf<PerfType800_753>(),
    typeOf<PerfType800_754>(),
    typeOf<PerfType800_755>(),
    typeOf<PerfType800_756>(),
    typeOf<PerfType800_757>(),
    typeOf<PerfType800_758>(),
    typeOf<PerfType800_759>(),
    typeOf<PerfType800_760>(),
    typeOf<PerfType800_761>(),
    typeOf<PerfType800_762>(),
    typeOf<PerfType800_763>(),
    typeOf<PerfType800_764>(),
    typeOf<PerfType800_765>(),
    typeOf<PerfType800_766>(),
    typeOf<PerfType800_767>(),
    typeOf<PerfType800_768>(),
    typeOf<PerfType800_769>(),
    typeOf<PerfType800_770>(),
    typeOf<PerfType800_771>(),
    typeOf<PerfType800_772>(),
    typeOf<PerfType800_773>(),
    typeOf<PerfType800_774>(),
    typeOf<PerfType800_775>(),
    typeOf<PerfType800_776>(),
    typeOf<PerfType800_777>(),
    typeOf<PerfType800_778>(),
    typeOf<PerfType800_779>(),
    typeOf<PerfType800_780>(),
    typeOf<PerfType800_781>(),
    typeOf<PerfType800_782>(),
    typeOf<PerfType800_783>(),
    typeOf<PerfType800_784>(),
    typeOf<PerfType800_785>(),
    typeOf<PerfType800_786>(),
    typeOf<PerfType800_787>(),
    typeOf<PerfType800_788>(),
    typeOf<PerfType800_789>(),
    typeOf<PerfType800_790>(),
    typeOf<PerfType800_791>(),
    typeOf<PerfType800_792>(),
    typeOf<PerfType800_793>(),
    typeOf<PerfType800_794>(),
    typeOf<PerfType800_795>(),
    typeOf<PerfType800_796>(),
    typeOf<PerfType800_797>(),
    typeOf<PerfType800_798>(),
    typeOf<PerfType800_799>(),
)

package app.absentmotion.ui.home

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp

internal object HomeIcons {
    // Release Sparkle Card (ganti ikon kertas polos)
    val Notes = icon("Notes", stroke = "M14.2 3.6 H6.8 A2.5 2.5 0 0 0 4.3 6.1 V18.1 A2.5 2.5 0 0 0 6.8 20.6 H16.6 A2.5 2.5 0 0 0 19.1 18.1 V9.8 M8.0 10.2 H13.8 M8.0 13.8 H15.4 M8.0 17.4 H12.2", fill = "M18.2 2.4 C18.35 4.25 18.95 4.85 20.8 5 C18.95 5.15 18.35 5.75 18.2 7.6 C18.05 5.75 17.45 5.15 15.6 5 C17.45 4.85 18.05 4.25 18.2 2.4 Z", width = 1.8f)
    // Kinetic 3-line menu (selaras garis gerak logo)
    val Menu = icon("Menu", stroke = "M3.5 6.8 H20.5 M3.5 12.0 H16.0 M3.5 17.2 H11.5", width = 2.0f)
    val ChevronUp = icon("ChevronUp", stroke = "M5.1 15.45L12 8.55L18.9 15.45", width = 1.8f)
    val ChevronDown = icon("ChevronDown", stroke = "M5.1 8.55L12 15.45L18.9 8.55", width = 1.8f)
    val ChevronRight = icon("ChevronRight", stroke = "M9 18L15 12L9 6", mirror = true)
    val Close = icon("Close", stroke = "M19.2 4.8L4.8 19.2M4.8 4.8L19.2 19.2", width = 1.8f)
    val Discord = icon("Discord", fill = "M 20.317 4.3698 a 19.7913 19.7913 0 0 0 -4.8851 -1.5152 .0741 .0741 0 0 0 -.0785 .0371 c -.211 .3753 -.4447 .8648 -.6083 1.2495 -1.8447 -.2762 -3.68 -.2762 -5.4868 0 -.1636 -.3933 -.4058 -.8742 -.6177 -1.2495 a .077 .077 0 0 0 -.0785 -.037 19.7363 19.7363 0 0 0 -4.8852 1.515 .0699 .0699 0 0 0 -.0321 .0277 C .5334 9.0458 -.319 13.5799 .0992 18.0578 a .0824 .0824 0 0 0 .0312 .0561 c 2.0528 1.5076 4.0413 2.4228 5.9929 3.0294 a .0777 .0777 0 0 0 .0842 -.0276 c .4616 -.6304 .8731 -1.2952 1.226 -1.9942 a .076 .076 0 0 0 -.0416 -.1057 c -.6528 -.2476 -1.2743 -.5495 -1.8722 -.8923 a .077 .077 0 0 1 -.0076 -.1277 c .1258 -.0943 .2517 -.1923 .3718 -.2914 a .0743 .0743 0 0 1 .0776 -.0105 c 3.9278 1.7933 8.18 1.7933 12.0614 0 a .0739 .0739 0 0 1 .0785 .0095 c .1202 .099 .246 .1981 .3728 .2924 a .077 .077 0 0 1 -.0066 .1276 12.2986 12.2986 0 0 1 -1.873 .8914 .0766 .0766 0 0 0 -.0407 .1067 c .3604 .698 .7719 1.3628 1.225 1.9932 a .076 .076 0 0 0 .0842 .0286 c 1.961 -.6067 3.9495 -1.5219 6.0023 -3.0294 a .077 .077 0 0 0 .0313 -.0552 c .5004 -5.177 -.8382 -9.6739 -3.5485 -13.6604 a .061 .061 0 0 0 -.0312 -.0286z M 8.02 15.3312 c -1.1825 0 -2.1569 -1.0857 -2.1569 -2.419 0 -1.3332 .9555 -2.4189 2.157 -2.4189 1.2108 0 2.1757 1.0952 2.1568 2.419 0 1.3332 -.9555 2.4189 -2.1569 2.4189z m 7.9748 0 c -1.1825 0 -2.1569 -1.0857 -2.1569 -2.419 0 -1.3332 .9554 -2.4189 2.1569 -2.4189 1.2108 0 2.1757 1.0952 2.1568 2.419 0 1.3332 -.946 2.4189 -2.1568 2.4189Z")
    val TikTok = icon("TikTok", fill = "M12.525.02c1.31-.02 2.61-.01 3.91-.02.08 1.53.63 3.09 1.75 4.17 1.12 1.11 2.7 1.62 4.24 1.79v4.03c-1.44-.05-2.89-.35-4.2-.97-.57-.26-1.1-.59-1.62-.93-.01 2.92.01 5.84-.02 8.75-.08 1.4-.54 2.79-1.35 3.94-1.31 1.92-3.58 3.17-5.91 3.21-1.43.08-2.86-.31-4.08-1.03-2.02-1.19-3.44-3.37-3.65-5.71-.02-.5-.03-1-.01-1.49.18-1.9 1.12-3.72 2.58-4.96 1.66-1.44 3.98-2.13 6.15-1.72.02 1.48-.04 2.96-.04 4.44-.99-.32-2.15-.23-3.02.37-.63.41-1.11 1.04-1.36 1.75-.21.51-.15 1.07-.14 1.61.24 1.64 1.82 3.02 3.5 2.87 1.12-.01 2.19-.66 2.77-1.61.19-.33.4-.67.41-1.06.1-1.79.06-3.57.07-5.36.01-4.03-.01-8.05.02-12.07z")
    val YouTube = icon("YouTube", fill = "M23.498 6.186a3.016 3.016 0 0 0-2.122-2.136C19.505 3.545 12 3.545 12 3.545s-7.505 0-9.377.505A3.017 3.017 0 0 0 .502 6.186C0 8.07 0 12 0 12s0 3.93.502 5.814a3.016 3.016 0 0 0 2.122 2.136c1.871.505 9.376.505 9.376.505s7.505 0 9.377-.505a3.015 3.015 0 0 0 2.122-2.136C24 15.93 24 12 24 12s0-3.93-.502-5.814zM9.545 15.568V8.432L15.818 12l-6.273 3.568z")
    // Tanda + proporsional & tebal untuk FAB
    val Plus = icon("Plus", stroke = "M12 4.5 V19.5 M4.5 12 H19.5", width = 2.3f)
    val ClearCircle = icon("ClearCircle", stroke = "M4.2 12A7.8 7.8 0 1 0 19.8 12A7.8 7.8 0 1 0 4.2 12ZM14.34 9.66L9.66 14.34M9.66 9.66L14.34 14.34", width = 1.4f)
    val More = icon("More", stroke = "M10.9 12A1.1 1.1 0 1 0 13.1 12A1.1 1.1 0 1 0 10.9 12ZM18.6 12A1.1 1.1 0 1 0 20.8 12A1.1 1.1 0 1 0 18.6 12ZM3.2 12A1.1 1.1 0 1 0 5.4 12" +
            "A1.1 1.1 0 1 0 3.2 12Z", width = 3.4f)
    val Pencil = icon("Pencil", stroke = "M21.174 6.812A1 1 0 0 0 17.188 2.825L3.842 16.174A2 2 0 0 0 3.342 17.004L2.021 21.356A0.5 0.5 0 0 0 2.644 21.978L6.997 20.658A2 2 0 0 0 7.827 20.161Z" +
            "M15 5L19 9")
    val Upload = icon("Upload", stroke = "M6 22A2 2 0 0 1 4 20L4 4A2 2 0 0 1 6 2L14 2A2.4 2.4 0 0 1 15.704 2.706L19.292 6.294A2.4 2.4 0 0 1 20 8L20 20A2 2 0 0 1 18 22ZM14 2L14 7A1 1 0 0 0 15 8" +
            "L20 8M12 12L12 18M15 15L12 12L9 15")
    // Rantai diagonal 45° modern
    val Link = icon("Link", stroke = "M10.2 13.8 A4.2 4.2 0 0 0 16.1 13.8 L18.9 11.0 A4.2 4.2 0 0 0 13.0 5.1 L11.5 6.6 M13.8 10.2 A4.2 4.2 0 0 0 7.9 10.2 L5.1 13.0 A4.2 4.2 0 0 0 11.0 18.9 L12.5 17.4", width = 1.85f)
    val Picture = icon("Picture", stroke = "M5 4L19 4A2 2 0 0 1 21 6L21 18A2 2 0 0 1 19 20L5 20A2 2 0 0 1 3 18L3 6A2 2 0 0 1 5 4ZM3 16L8.5 11L13 15.5L15.5 13L21 18M15 8.5H15.1", width = 1.7f)
    // Tumpukan lapisan isometrik
    val Split = icon("Split", stroke = "M12 3.8 L20.5 8.1 L12 12.4 L3.5 8.1 Z M3.8 12.3 L12 16.4 L20.2 12.3 M3.8 16.3 L12 20.4 L20.2 16.3", fill = "M12 3.8 L20.5 8.1 L12 12.4 L3.5 8.1 Z", width = 1.75f)
    val FrameGrab = icon("FrameGrab", stroke = "M3 8L3 5A2 2 0 0 1 5 3L8 3M16 3L19 3A2 2 0 0 1 21 5L21 8M21 16L21 19A2 2 0 0 1 19 21L16 21M8 21L5 21A2 2 0 0 1 3 19L3 16M7 15L10 11.5L12.5 14L14.5 12L17 15ZM14.5 8.5A1 1 0 1 0 16.5 8.5A1 1 0 1 0 14.5 8.5Z", width = 1.8f)
    // Slowmo play solid + garis kecepatan
    val Slowmo = icon("Slowmo", stroke = "M4.0 12 A8.2 8.2 0 1 0 20.4 12 A8.2 8.2 0 1 0 4.0 12 Z M1.6 9.0 H3.6 M1.2 12.0 H3.1 M1.6 15.0 H3.6", fill = "M10.4 9.0 A0.7 0.7 0 0 1 11.46 8.4 L15.9 11.35 A0.7 0.7 0 0 1 15.9 12.55 L11.46 15.5 A0.7 0.7 0 0 1 10.4 14.9 Z", width = 1.75f)
    val QrScan = icon("QrScan", stroke = "M3 8V5A2 2 0 0 1 5 3H8M16 3H19A2 2 0 0 1 21 5V8M21 16V19A2 2 0 0 1 19 21H16M8 21H5A2 2 0 0 1 3 19V16M8 8H11V11H8ZM13 13H16V16H13ZM13 8H16M8 13V16H11", width = 1.6f)
    // Unduh / impor ke baki (lebih tegas & bersih)
    val ImportFile = icon("ImportFile", stroke = "M4.0 14.8 V18.0 A2.5 2.5 0 0 0 6.5 20.5 H17.5 A2.5 2.5 0 0 0 20.0 18.0 V14.8 M12.0 3.5 V14.2 M7.6 10.0 L12.0 14.4 L16.4 10.0", width = 1.85f)
    val ProjectImporter = icon("ProjectImporter", stroke = "M9 3V14M5.5 10.5L9 14L12.5 10.5M3 14V19A2 2 0 0 0 5 21H19A2 2 0 0 0 21 19V14M15.5 3H21V8.5H15.5ZM18.25 5.75H18.35", width = 1.7f)
    val ArrowDown = icon("ArrowDown", stroke = "M12 5L12 19M19 12L12 19L5 12", width = 1f)
    val Devices = icon("Devices", stroke = "M3.8 8.5L7.6 8.5A1.6 1.6 0 0 1 9.2 10.1L9.2 18.9A1.6 1.6 0 0 1 7.6 20.5L3.8 20.5A1.6 1.6 0 0 1 2.2 18.9L2.2 10.1A1.6 1.6 0 0 1 3.8 8.5ZM5.2 18L6.2 18" +
            "M13.6 10.6L20.2 10.6A1 1 0 0 1 21.2 11.6L21.2 15.8A1 1 0 0 1 20.2 16.8L13.6 16.8A1 1 0 0 1 12.6 15.8L12.6 11.6A1 1 0 0 1 13.6 10.6ZM11 19.6L22.8 19.6M5.6 5.6C8.4 2.6 13.6 2.4 16.6 5.8M17 3L16.7 6L13.7 5.7")
    val Wifi = icon("Wifi", stroke = "M2.5 9A14 14 0 0 1 21.5 9M5.5 12.3A9.6 9.6 0 0 1 18.5 12.3M8.6 15.6A5 5 0 0 1 15.4 15.6", fill = "M10.7 19A1.3 1.3 0 1 0 13.3 19A1.3 1.3 0 1 0 10.7 19Z", width = 1.7f)

    val Aspect = icon("Aspect", stroke = "M15 15L21 21M15 9L21 3M21 16L21 21L16 21M21 8L21 3L16 3M3 16L3 21L8 21M3 21L9 15M3 8L3 3L8 3M9 9L3 3")
    val Resolution = icon("Resolution", stroke = "M5 3L19 3A2 2 0 0 1 21 5L21 19A2 2 0 0 1 19 21L5 21A2 2 0 0 1 3 19L3 5A2 2 0 0 1 5 3ZM3 9L21 9M3 15L21 15M9 3L9 21M15 3L15 21")
    val Folder = icon("Folder", stroke = "M20 20A2 2 0 0 0 22 18L22 8A2 2 0 0 0 20 6L12.1 6A2 2 0 0 1 10.41 5.1L9.6 3.9A2 2 0 0 0 7.93 3L4 3A2 2 0 0 0 2 5L2 18A2 2 0 0 0 4 20Z")
    val FrameRate = icon("FrameRate", stroke = "M5 3L19 3A2 2 0 0 1 21 5L21 19A2 2 0 0 1 19 21L5 21A2 2 0 0 1 3 19L3 5A2 2 0 0 1 5 3ZM7 3L7 21M3 7.5L7 7.5M3 12L21 12M3 16.5L7 16.5M17 3L17 21M17 7.5" +
            "L21 7.5M17 16.5L21 16.5")

    val Select = icon("Select", stroke = "M22 14A8 8 0 0 1 14 22M18 11L18 10A2 2 0 0 0 16 8A2 2 0 0 0 14 10M14 10L14 9A2 2 0 0 0 12 7A2 2 0 0 0 10 9L10 10M10 9.5L10 4A2 2 0 0 0 8 2" +
            "A2 2 0 0 0 6 4L6 14M18 11A2 2 0 1 1 22 11L22 14A8 8 0 0 1 14 22L12 22C9.2 22 7.5 21.14 6.01 19.66L2.41 16.06A2 2 0 0 1 5.24 13.24L7 15")
    val Export = icon("Export", stroke = "M12 2L12 15M16 6L12 2L8 6M4 12L4 20A2 2 0 0 0 6 22L18 22A2 2 0 0 0 20 20L20 12")
    val Duplicate = icon("Duplicate", stroke = "M10 8L20 8A2 2 0 0 1 22 10L22 20A2 2 0 0 1 20 22L10 22A2 2 0 0 1 8 20L8 10A2 2 0 0 1 10 8ZM4 16C2.9 16 2 15.1 2 14L2 4C2 2.9 2.9 2 4 2L14 2" +
            "C15.1 2 16 2.9 16 4")
    val Delete = icon("Delete", stroke = "M10 11L10 17M14 11L14 17M19 6L19 20A2 2 0 0 1 17 22L7 22A2 2 0 0 1 5 20L5 6M3 6L21 6M8 6L8 4A2 2 0 0 1 10 2L14 2A2 2 0 0 1 16 4L16 6")

    val Pin = icon("Pin", stroke = "M12 17L12 22M5 17L19 17M9 3L15 3L14.2 10.5L17 14L17 17L7 17L7 14L9.8 10.5Z", width = 1.7f)

    val Replace = icon("Replace", stroke = "M16 3L20 7L16 11M20 7L4 7M8 21L4 17L8 13M4 17L20 17")
    val CropFill = icon("CropFill", stroke = "M5 5.5L19 5.5A2 2 0 0 1 21 7.5L21 16.5A2 2 0 0 1 19 18.5L5 18.5A2 2 0 0 1 3 16.5L3 7.5A2 2 0 0 1 5 5.5Z", fill = "M5 5.5L19 5.5A2 2 0 0 1 21 7.5L21 16.5A2 2 0 0 1 19 18.5L5 18.5A2 2 0 0 1 3 16.5L3 7.5A2 2 0 0 1 5 5.5Z")
    val CropFit = icon("CropFit", stroke = "M5 5.5L19 5.5A2 2 0 0 1 21 7.5L21 16.5A2 2 0 0 1 19 18.5L5 18.5A2 2 0 0 1 3 16.5L3 7.5A2 2 0 0 1 5 5.5Z", fill = "M9 9L15 9A1 1 0 0 1 16 10L16 14A1 1 0 0 1 15 15L9 15A1 1 0 0 1 8 14L8 10A1 1 0 0 1 9 9Z")
    val CropStretch = icon("CropStretch", stroke = "M5 5.5L19 5.5A2 2 0 0 1 21 7.5L21 16.5A2 2 0 0 1 19 18.5L5 18.5A2 2 0 0 1 3 16.5L3 7.5A2 2 0 0 1 5 5.5ZM15.72 9.52L18.2 12L15.72 14.48M5.8 12L18.2 12" +
            "M8.28 9.52L5.8 12L8.28 14.48")

    // Grid kartu sudut membulat lembut
    val Squares = icon("Squares", stroke = "M5.2 3.8 H9.0 A1.4 1.4 0 0 1 10.4 5.2 V9.0 A1.4 1.4 0 0 1 9.0 10.4 H5.2 A1.4 1.4 0 0 1 3.8 9.0 V5.2 A1.4 1.4 0 0 1 5.2 3.8 Z M15.0 3.8 H18.8 A1.4 1.4 0 0 1 20.2 5.2 V9.0 A1.4 1.4 0 0 1 18.8 10.4 H15.0 A1.4 1.4 0 0 1 13.6 9.0 V5.2 A1.4 1.4 0 0 1 15.0 3.8 Z M5.2 13.6 H9.0 A1.4 1.4 0 0 1 10.4 15.0 V18.8 A1.4 1.4 0 0 1 9.0 20.2 H5.2 A1.4 1.4 0 0 1 3.8 18.8 V15.0 A1.4 1.4 0 0 1 5.2 13.6 Z M15.0 13.6 H18.8 A1.4 1.4 0 0 1 20.2 15.0 V18.8 A1.4 1.4 0 0 1 18.8 20.2 H15.0 A1.4 1.4 0 0 1 13.6 18.8 V15.0 A1.4 1.4 0 0 1 15.0 13.6 Z", width = 1.75f)
    // Daftar baris sudut membulat
    val Rows = icon("Rows", stroke = "M4.8 4.4 H7.4 A1.0 1.0 0 0 1 8.4 5.4 V8.0 A1.0 1.0 0 0 1 7.4 9.0 H4.8 A1.0 1.0 0 0 1 3.8 8.0 V5.4 A1.0 1.0 0 0 1 4.8 4.4 Z M4.8 15.0 H7.4 A1.0 1.0 0 0 1 8.4 16.0 V18.6 A1.0 1.0 0 0 1 7.4 19.6 H4.8 A1.0 1.0 0 0 1 3.8 18.6 V16.0 A1.0 1.0 0 0 1 4.8 15.0 Z M12.0 6.7 H20.2 M12.0 17.3 H20.2", width = 1.8f, mirror = true)

    // Clapperboard studio + Play (ON, EvenOdd cutout)
    val ProjectsTab = icon("ProjectsTab", fill = "M5.2 3.2 H18.8 A2.7 2.7 0 0 1 21.5 5.9 V7.3 H2.5 V5.9 A2.7 2.7 0 0 1 5.2 3.2 Z M7.0 3.5 H9.4 L11.4 7.3 H9.0 Z M12.6 3.5 H15.0 L17.0 7.3 H14.6 Z M2.5 8.8 H21.5 V17.8 A2.7 2.7 0 0 1 18.8 20.5 H5.2 A2.7 2.7 0 0 1 2.5 17.8 Z M10.1 11.65 A0.8 0.8 0 0 1 11.32 10.97 L15.32 13.38 A0.8 0.8 0 0 1 15.32 14.74 L11.32 17.15 A0.8 0.8 0 0 1 10.1 16.47 Z", width = 1.8f)
    // Clapperboard studio + Play (OFF outline)
    val ProjectsTabOff = icon("ProjectsTabOff", stroke = "M5.2 3.5 H18.8 A2.7 2.7 0 0 1 21.5 6.2 V17.8 A2.7 2.7 0 0 1 18.8 20.5 H5.2 A2.7 2.7 0 0 1 2.5 17.8 V6.2 A2.7 2.7 0 0 1 5.2 3.5 Z M2.7 7.9 H21.3 M7.8 3.6 L9.9 7.8 M13.4 3.6 L15.5 7.8", fill = "M10.1 10.6 A0.75 0.75 0 0 1 11.24 9.96 L15.05 12.22 A0.75 0.75 0 0 1 15.05 13.52 L11.24 15.78 A0.75 0.75 0 0 1 10.1 15.14 Z", width = 1.8f)
    // Bento Studio Layout, kartu utama solid (ON)
    val TemplatesTabOn = icon("TemplatesTabOn", stroke = "M16.2 3.2 H19.0 A2.0 2.0 0 0 1 21.0 5.2 V9.1 A2.0 2.0 0 0 1 19.0 11.1 H16.2 A2.0 2.0 0 0 1 14.2 9.1 V5.2 A2.0 2.0 0 0 1 16.2 3.2 Z M16.2 13.9 H19.0 A2.0 2.0 0 0 1 21.0 15.9 V18.8 A2.0 2.0 0 0 1 19.0 20.8 H16.2 A2.0 2.0 0 0 1 14.2 18.8 V15.9 A2.0 2.0 0 0 1 16.2 13.9 Z", fill = "M5.0 3.2 H9.5 A2.0 2.0 0 0 1 11.5 5.2 V18.8 A2.0 2.0 0 0 1 9.5 20.8 H5.0 A2.0 2.0 0 0 1 3.0 18.8 V5.2 A2.0 2.0 0 0 1 5.0 3.2 Z", width = 1.8f)
    // Kunci studio + spark (OFF)
    val ToolsTab = icon("ToolsTab", stroke = "M14.3 6.9 A1.0 1.0 0 0 0 14.3 8.3 L15.7 9.7 A1.0 1.0 0 0 0 17.1 9.7 L20.1 6.7 C20.6 7.8 20.6 9.3 19.7 10.6 C18.5 12.2 16.4 12.8 14.6 12.2 L7.1 19.7 A2.0 2.0 0 0 1 4.3 16.9 L11.8 9.4 C11.2 7.6 11.8 5.5 13.4 4.3 C14.7 3.4 16.2 3.4 17.3 3.9 Z", fill = "M5.8 3.2 C5.92 4.4 6.3 4.78 7.5 4.9 C6.3 5.02 5.92 5.4 5.8 6.6 C5.68 5.4 5.3 5.02 4.1 4.9 C5.3 4.78 5.68 4.4 5.8 3.2 Z", width = 1.8f)
    // Creator hub + siluet kedua (OFF)
    val CommunityTab = icon("CommunityTab", stroke = "M9.4 11.6 A3.35 3.35 0 1 0 9.4 4.9 A3.35 3.35 0 1 0 9.4 11.6 Z M3.0 19.6 C3.0 16.25 5.75 14.2 9.4 14.2 C13.05 14.2 15.8 16.25 15.8 19.6 M15.4 12.6 A2.45 2.45 0 1 0 15.4 7.7 M17.2 14.8 C19.45 15.35 21.0 16.95 21.0 19.5", width = 1.8f)
    // Creator hub solid + companion + spark (ON)
    val CommunityTabOn = icon("CommunityTabOn", stroke = "M15.8 12.7 A2.2 2.2 0 1 0 15.6 8.3 M17.5 15.0 C19.55 15.55 21.0 17.0 21.0 19.3", fill = "M9.4 11.8 A3.55 3.55 0 1 0 9.4 4.7 A3.55 3.55 0 1 0 9.4 11.8 Z M2.6 19.4 C2.6 15.85 5.5 13.85 9.4 13.85 C13.3 13.85 16.2 15.85 16.2 19.4 A1.1 1.1 0 0 1 15.1 20.5 H3.7 A1.1 1.1 0 0 1 2.6 19.4 Z M19.6 2.5 C19.74 3.85 20.25 4.36 21.6 4.5 C20.25 4.64 19.74 5.15 19.6 6.5 C19.46 5.15 18.95 4.64 17.6 4.5 C18.95 4.36 19.46 3.85 19.6 2.5 Z", width = 1.8f)
    // Kunci studio + spark solid (ON)
    val ToolsTabOn = icon("ToolsTabOn", fill = "M14.3 6.9 A1.0 1.0 0 0 0 14.3 8.3 L15.7 9.7 A1.0 1.0 0 0 0 17.1 9.7 L20.1 6.7 C20.6 7.8 20.6 9.3 19.7 10.6 C18.5 12.2 16.4 12.8 14.6 12.2 L7.1 19.7 A2.0 2.0 0 0 1 4.3 16.9 L11.8 9.4 C11.2 7.6 11.8 5.5 13.4 4.3 C14.7 3.4 16.2 3.4 17.3 3.9 Z M5.8 3.2 C5.92 4.4 6.3 4.78 7.5 4.9 C6.3 5.02 5.92 5.4 5.8 6.6 C5.68 5.4 5.3 5.02 4.1 4.9 C5.3 4.78 5.68 4.4 5.8 3.2 Z", width = 1.8f)
    // 4 panah rapat simetris
    val Compress = icon("Compress", stroke = "M4.2 4.2 L9.5 9.5 M9.5 5.2 V9.5 H5.2 M19.8 19.8 L14.5 14.5 M14.5 18.8 V14.5 H18.8 M19.8 4.2 L14.5 9.5 M14.5 5.2 V9.5 H18.8 M4.2 19.8 L9.5 14.5 M9.5 18.8 V14.5 H5.2", width = 1.85f)
    // Not balok studio berbatang penuh
    val Audio = icon("Audio", stroke = "M9.2 17.5 V6.2 L19.8 4.0 V15.2 M9.2 17.5 A2.9 2.9 0 1 1 3.4 17.5 A2.9 2.9 0 1 1 9.2 17.5 Z M19.8 15.2 A2.9 2.9 0 1 1 14.0 15.2 A2.9 2.9 0 1 1 19.8 15.2 Z", fill = "M9.2 6.2 L19.8 4.0 V7.4 L9.2 9.6 Z", width = 1.8f)
    // Loop membulat halus dua arah
    val Gif = icon("Gif", stroke = "M16.5 3.6 L20.0 7.1 L16.5 10.6 M4.0 11.5 V9.5 A2.4 2.4 0 0 1 6.4 7.1 H19.8 M7.5 20.4 L4.0 16.9 L7.5 13.4 M20.0 12.5 V14.5 A2.4 2.4 0 0 1 17.6 16.9 H4.2", width = 1.85f)
    val ImageConvert = icon("ImageConvert", stroke = "M5 3L13 3A2 2 0 0 1 15 5L15 13A2 2 0 0 1 13 15L5 15A2 2 0 0 1 3 13L3 5A2 2 0 0 1 5 3ZM3 12L7 8.5L11 12L12.5 10.8L15 13" +
            "M10 6.6A0.6 0.6 0 1 0 11.2 6.6A0.6 0.6 0 1 0 10 6.6ZM19 9L19 17A2 2 0 0 1 17 19L10 19M16 12L19 9L22 12M13 16L10 19L13 22", width = 1.8f)
    // Dua jalur menyatu ke satu arah
    val Merge = icon("Merge", stroke = "M12 20.2 V12.8 C12 10.2 10.8 8.6 8.2 7.2 L5.0 5.4 M12 12.8 C12 10.2 13.2 8.6 15.8 7.2 L19.0 5.4 M9.0 17.2 L12 20.2 L15.0 17.2", width = 1.85f)
    // Gunting trim presisi seimbang
    val Trim = icon("Trim", stroke = "M6.5 9.2 A2.7 2.7 0 1 0 6.5 3.8 A2.7 2.7 0 1 0 6.5 9.2 Z M6.5 20.2 A2.7 2.7 0 1 0 6.5 14.8 A2.7 2.7 0 1 0 6.5 20.2 Z M8.6 8.3 L19.8 18.8 M8.6 15.7 L19.8 5.2", width = 1.85f)
    // Panah unduh tegas ke baki
    val Download = icon("Download", stroke = "M12 3.8 V14.8 M7.4 10.4 L12 15.0 L16.6 10.4 M4.2 16.2 V18.0 A2.4 2.4 0 0 0 6.6 20.4 H17.4 A2.4 2.4 0 0 0 19.8 18.0 V16.2", width = 1.9f)
    // Bento Studio Layout asimetris (OFF)
    val TemplatesTab = icon("TemplatesTab", stroke = "M5.0 3.2 H9.5 A2.0 2.0 0 0 1 11.5 5.2 V18.8 A2.0 2.0 0 0 1 9.5 20.8 H5.0 A2.0 2.0 0 0 1 3.0 18.8 V5.2 A2.0 2.0 0 0 1 5.0 3.2 Z M16.2 3.2 H19.0 A2.0 2.0 0 0 1 21.0 5.2 V9.1 A2.0 2.0 0 0 1 19.0 11.1 H16.2 A2.0 2.0 0 0 1 14.2 9.1 V5.2 A2.0 2.0 0 0 1 16.2 3.2 Z M16.2 13.9 H19.0 A2.0 2.0 0 0 1 21.0 15.9 V18.8 A2.0 2.0 0 0 1 19.0 20.8 H16.2 A2.0 2.0 0 0 1 14.2 18.8 V15.9 A2.0 2.0 0 0 1 16.2 13.9 Z", width = 1.8f)
}

private fun icon(name: String, stroke: String? = null, fill: String? = null, width: Float = 1.6f, mirror: Boolean = false): ImageVector =
    ImageVector.Builder(name, 24.dp, 24.dp, 24f, 24f, autoMirror = mirror).apply {
        if (fill != null) {
            addPath(addPathNodes(fill), pathFillType = PathFillType.EvenOdd, fill = SolidColor(Color.Black))
        }
        if (stroke != null) {
            addPath(
                addPathNodes(stroke), stroke = SolidColor(Color.Black), strokeLineWidth = width,
                strokeLineCap = StrokeCap.Round, strokeLineJoin = StrokeJoin.Round,
            )
        }
    }.build()

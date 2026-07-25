package com.example.data

import com.example.model.JoseonKing
import com.example.model.SillokArticle
import com.example.model.SillokCategory
import com.example.model.SillokLocation
import com.example.model.TimelinePreset

object SillokDataPresets {

    // --- Key Historical Locations (사건 관련 구글맵 장소 모음) ---
    val LOC_GYEONGBOKGUNG = SillokLocation(
        name = "경복궁 (景福宮)",
        latitude = 37.579617,
        longitude = 126.977041,
        description = "조선 왕조의 으뜸 궁궐. 세종대왕의 훈민정음 창제, 집현전, 경회루, 근정전 등 조선 역사의 중심지.",
        address = "서울특별시 종로구 사직로 161",
        regionName = "한양 (서울)"
    )

    val LOC_JIPHYEONJEON = SillokLocation(
        name = "경복궁 집현전 (集賢殿 / 수정전)",
        latitude = 37.579120,
        longitude = 126.975850,
        description = "세종대왕이 집현전 학사들과 훈민정음을 연구하고 집필했던 곳.",
        address = "서울특별시 종로구 사직로 161 (경복궁 내 수정전)",
        regionName = "한양 (서울)"
    )

    val LOC_CHANGDEOKGUNG = SillokLocation(
        name = "창덕궁 & 규장각 (昌德宮 / 奎章閣)",
        latitude = 37.579434,
        longitude = 126.991042,
        description = "정조대왕이 규장각을 설치하여 문예 부흥과 개혁 정치를 펼친 조선의 대표적 궁궐.",
        address = "서울특별시 종로구 율곡로 99",
        regionName = "한양 (서울)"
    )

    val LOC_HWASEONG = SillokLocation(
        name = "수원 화성 (水原 華城)",
        latitude = 37.285810,
        longitude = 127.014238,
        description = "정조대왕이 사도세자의 묘를 이장하며 축조한 개혁 신도시 및 군사 요새. 거중기 활용.",
        address = "경기도 수원시 팔달구 정조로 825",
        regionName = "수원 (경기)"
    )

    val LOC_HANSANDO = SillokLocation(
        name = "한산도 통제영 (閑山島)",
        latitude = 34.795020,
        longitude = 128.485030,
        description = "충무공 이순신 장군이 임진왜란 중 학익진 전법으로 대승을 거둔 한산도 대첩의 현장.",
        address = "경상남도 통영시 한산면 한산일주로",
        regionName = "통영/한산도"
    )

    val LOC_MYEONGNYANG = SillokLocation(
        name = "울돌목 / 명량 (鳴梁)",
        latitude = 34.564100,
        longitude = 126.305100,
        description = "13척의 판옥선으로 133척의 왜선을 기적적으로 전파한 명량대첩의 해협.",
        address = "전라남도 진도군 군내면 녹진리 / 해남군 문내면 학동리",
        regionName = "진도/해남"
    )

    val LOC_NAMHANSANSEONG = SillokLocation(
        name = "남한산성 (南漢山城)",
        latitude = 37.478620,
        longitude = 127.183140,
        description = "1636년 병자호란 당시 인조 임금이 삼전도의 굴욕 전까지 47일간 항전했던 수어청 산성.",
        address = "경기도 광주시 남한산성면 산성리",
        regionName = "광주 (경기)"
    )

    val LOC_JONGMYO = SillokLocation(
        name = "종묘 (宗廟)",
        latitude = 37.574680,
        longitude = 126.994020,
        description = "조선 역대 왕과 왕비의 신주를 모시고 제사를 지내던 왕실 최고의 사당.",
        address = "서울특별시 종로구 종로 157",
        regionName = "한양 (서울)"
    )

    val LOC_JEONJU_SILLOK = SillokLocation(
        name = "전주 경기전 사고 (全州 慶基殿 史庫)",
        latitude = 35.815230,
        longitude = 127.147740,
        description = "임진왜란 당시 유일하게 조선왕조실록 원본을 보존해낸 전주 사고.",
        address = "전북특별자치도 전주시 완산구 태조로 44",
        regionName = "전주 (전북)"
    )

    val LOC_ODAESAN_SILLOK = SillokLocation(
        name = "오대산 사고 (五臺山 史庫)",
        latitude = 37.785000,
        longitude = 128.583300,
        description = "조선 후기 조선왕조실록을 안전하게 보관했던 5대 사고 중 하나.",
        address = "강원특별자치도 평창군 진부면 오대산로",
        regionName = "평창 (강원)"
    )

    val LOC_DEOKSUGUNG = SillokLocation(
        name = "덕수궁 (德壽宮 / 경운궁)",
        latitude = 37.565810,
        longitude = 126.975120,
        description = "고종 황제가 대한제국을 선포하고 근대화를 도모했던 황궁.",
        address = "서울특별시 중구 세종대로 99",
        regionName = "한양 (서울)"
    )

    // --- 조선 27대 왕 전체 목록 ---
    val JOSEON_KINGS = listOf(
        JoseonKing(1, "태조", "太祖", "1392년 ~ 1398년", 1392, 1398, "조선 개국, 한양 도읍 제정, 경복궁 창건", "태조실록"),
        JoseonKing(2, "정종", "定宗", "1398년 ~ 1400년", 1398, 1400, "개경 재도읍, 사병 해파", "정종실록"),
        JoseonKing(3, "태종", "太宗", "1400년 ~ 1418년", 1400, 1418, "6조 직계제, 호패법 실시, 신문고 설치", "태종실록"),
        JoseonKing(4, "세종", "世宗", "1418년 ~ 1450년", 1418, 1450, "훈민정음 창제, 집현전 학술 연구, 4군 6진 개척, 측우기·자격루 발명", "세종실록"),
        JoseonKing(5, "문종", "文宗", "1450년 ~ 1452년", 1450, 1452, "동국병감 편찬, 측우기 연구 정비", "문종실록"),
        JoseonKing(6, "단종", "端宗", "1452년 ~ 1455년", 1452, 1455, "어린 나이 즉위, 계유정난으로 노산군 감봉", "단종실록"),
        JoseonKing(7, "세조", "世祖", "1455년 ~ 1468년", 1455, 1468, "직전법 실시, 경국대전 착수, 6조 직계제 부활", "세조실록"),
        JoseonKing(8, "예종", "叡宗", "1468년 ~ 1469년", 1468, 1469, "삼포 왜호 정비, 섭정 정치", "예종실록"),
        JoseonKing(9, "성종", "成宗", "1469년 ~ 1494년", 1469, 1494, "경국대전 완성 반포, 홍문관 설치, 림원 정비", "성종실록"),
        JoseonKing(10, "연산군", "燕山君", "1494년 ~ 1506년", 1494, 1506, "무오사화·갑자사화 발생, 중종반정으로 폐위", "연산군일기"),
        JoseonKing(11, "중종", "中宗", "1506년 ~ 1544년", 1506, 1544, "조광조 개혁 정치, 현량과 실시, 기묘사화", "중종실록"),
        JoseonKing(12, "인종", "仁宗", "1544년 ~ 1545년", 1544, 1545, "조광조 신원, 효심과 원만한 성품", "인종실록"),
        JoseonKing(13, "명종", "明宗", "1545년 ~ 1567년", 1545, 1567, "을사사화, 임꺽정의 난, 문정왕후 수렴청정", "명종실록"),
        JoseonKing(14, "선조", "宣祖", "1567년 ~ 1608년", 1567, 1608, "사림 등용, 임진왜란·정유재란 극복, 이순신·권율 등용", "선조실록"),
        JoseonKing(15, "광해군", "光海君", "1508년 ~ 1623년", 1608, 1623, "중립 외교(후금-명), 대동법 실시(경기), 동의보감 완성", "광해군일기"),
        JoseonKing(16, "인조", "仁祖", "1623년 ~ 1649년", 1623, 1649, "인조반정, 정묘호란·병자호란, 삼전도 정축하성", "인조실록"),
        JoseonKing(17, "효종", "孝宗", "1649년 ~ 1659년", 1649, 1659, "북벌론 추진, 어영청 확충, 나선정벌 군사 파병", "효종실록"),
        JoseonKing(18, "현종", "顯宗", "1659년 ~ 1674년", 1659, 1674, "기해예송·갑인예송 예송논쟁 발생, 대동법 확대", "현종실록"),
        JoseonKing(19, "숙종", "肅宗", "1674년 ~ 1720년", 1674, 1720, "환국 정치(경신·기사·갑술), 상평통보 전국 유통, 백두산정계비", "숙종실록"),
        JoseonKing(20, "경종", "景宗", "1720년 ~ 1724년", 1720, 1724, "신임사화 발생, 세제 연잉군 대리청정", "경종실록"),
        JoseonKing(21, "영조", "英祖", "1724년 ~ 1776년", 1724, 1776, "탕평책 추진, 균역법 시행, 속대전 편찬, 청계천 준설", "영조실록"),
        JoseonKing(22, "정조", "正祖", "1776년 ~ 1800년", 1776, 1800, "규장각 창설, 초계문신제, 수원화성 축조, 장용영 창설, 신해통공", "정조실록"),
        JoseonKing(23, "순조", "純祖", "1800년 ~ 1834년", 1800, 1834, "안동 김씨 세도정치 시작, 홍경래의 난 발생", "순조실록"),
        JoseonKing(24, "헌종", "憲宗", "1834년 ~ 1849년", 1834, 1849, "풍양 조씨 세도정치, 기해박해, 십학통편", "헌종실록"),
        JoseonKing(25, "철종", "哲宗", "1849년 ~ 1863년", 1849, 1863, "강화도 도령, 임술농민봉기, 삼정이정청 설치", "철종실록"),
        JoseonKing(26, "고종", "高宗", "1863년 ~ 1907년", 1863, 1907, "흥선대원군 섭정, 경복궁 재건, 개항, 갑오개혁, 대한제국 선포", "고종실록"),
        JoseonKing(27, "순종", "純宗", "1907년 ~ 1910년", 1907, 1910, "대한제국 마지막 황제, 국권 피탈", "순종실록")
    )

    // --- 주요 역사적 사건 연표 프리셋 ---
    val TIMELINE_PRESETS = listOf(
        TimelinePreset(
            year = 1392,
            king = "태조",
            title = "조선 개국 및 한양 도읍 지정",
            description = "태조 이성계가 조선을 창업하고 고려 수창궁에서 즉위한 뒤, 도읍을 한양으로 정하고 경복궁과 종묘, 사직을 건설함.",
            mainLocation = LOC_GYEONGBOKGUNG,
            queryKeyword = "한양"
        ),
        TimelinePreset(
            year = 1443,
            king = "세종",
            title = "훈민정음 28자 창제",
            description = "세종대왕이 친히 백성을 위하여 친히 언문 28자를 창제함. 집현전 학자들과 함께 혜각 연구 진행.",
            mainLocation = LOC_JIPHYEONJEON,
            queryKeyword = "훈민정음"
        ),
        TimelinePreset(
            year = 1446,
            king = "세종",
            title = "훈민정음 반포 (훈민정음해례본)",
            description = "집현전 응교 정인지 등이 해례본 서문을 작성하고 훈민정음을 공식적으로 세상에 완성하여 반포함.",
            mainLocation = LOC_JIPHYEONJEON,
            queryKeyword = "훈민정음"
        ),
        TimelinePreset(
            year = 1592,
            king = "선조",
            title = "임진왜란 발생 & 한산도 대첩",
            description = "왜군 20만 명이 침략하여 임진왜란이 발발하였으나, 충무공 이순신 장군이 한산도 앞바다에서 학익진으로 승리함.",
            mainLocation = LOC_HANSANDO,
            queryKeyword = "임진왜란"
        ),
        TimelinePreset(
            year = 1597,
            king = "선조",
            title = "명량대첩 (울돌목 해전)",
            description = "이순신 장군이 '사즉생 생즉사'의 정신으로 13척의 배로 133척의 일본 수군을 격파함.",
            mainLocation = LOC_MYEONGNYANG,
            queryKeyword = "이순신"
        ),
        TimelinePreset(
            year = 1636,
            king = "인조",
            title = "병자호란 및 남한산성 항전",
            description = "청나라 태종이 10만 대군으로 침공하여 인조 임금이 남한산성으로 피신하여 47일간 항전함.",
            mainLocation = LOC_NAMHANSANSEONG,
            queryKeyword = "병자호란"
        ),
        TimelinePreset(
            year = 1776,
            king = "정조",
            title = "규장각 창설 및 학문 개혁",
            description = "정조대왕이 즉위 직후 창덕궁에 규장각을 설치하고 서얼 출신 규장각 검서관을 등용하여 학풍을 쇄신함.",
            mainLocation = LOC_CHANGDEOKGUNG,
            queryKeyword = "규장각"
        ),
        TimelinePreset(
            year = 1796,
            king = "정조",
            title = "수원 화성 성역 완성",
            description = "정약용의 거중기와 동양 성곽 기술의 정수를 결합하여 2년 9개월 만에 완공한 첨단 계획도시.",
            mainLocation = LOC_HWASEONG,
            queryKeyword = "수원 화성"
        ),
        TimelinePreset(
            year = 1897,
            king = "고종",
            title = "대한제국 선포 및 환구단 제사",
            description = "고종 황제가 환구단에서 하늘에 제사를 올리고 대한제국 성립과 광무 개혁을 공식 선포함.",
            mainLocation = LOC_DEOKSUGUNG,
            queryKeyword = "대한제국"
        )
    )

    // --- 대표 실록 기사 내장 데이터베이스 (실시간 검색 및 고속 오프라인 폴백 지원) ---
    val SAMPLE_SILLOK_ARTICLES = listOf(
        SillokArticle(
            articleId = "kda_12512030_002",
            title = "세종실록 102권, 세종 25년 12월 30일 경술 2번째기사 / 훈민정음을 창제하다",
            king = "세종",
            kingReignYear = "세종 25년",
            gregorianYear = 1443,
            lunarDate = "12월 30일 경술",
            articleNumber = "2번째기사",
            excerpt = "이달에 임금이 친히 언문(諺文) 28자(字)를 지었는데, 그 글자가 초성·중성·종성으로 나누어 합친 연후에야 글자를 이루었다. 무릇 한자(漢字)와 우리말에 통하지 않는 것이 없다.",
            fullText = "이달에 임금이 친히 언문(諺文) 28자(字)를 지었는데, 그 글자가 초성(初聲)·중성(中聲)·종성(終聲)으로 나누어 합친 연후에야 글자를 이루었다. 무릇 한자(漢字)와 우리말에 통하지 않는 것이 없으며, 문자가 비록 간요(簡要)하나 전환(轉換)이 무궁하여 이를 훈민정음(訓民正音)이라 이름하였다.",
            originalHanjaText = "是月，上親製諺文二十八字，其字倣古篆，分爲初中終聲，合之然後成字。凡于文字及本國方言，皆得而通，字雖簡要，轉換無窮，是謂《訓民正音》。",
            url = "https://sillok.history.go.kr/id/kda_12512030_002",
            locations = listOf(LOC_JIPHYEONJEON, LOC_GYEONGBOKGUNG),
            categoryTags = listOf(SillokCategory.CULTURE, SillokCategory.SCIENCE)
        ),
        SillokArticle(
            articleId = "kda_12509029_001",
            title = "세종실록 113권, 세종 28년 9월 29일 갑오 1번째기사 / 훈민정음이 완성되다",
            king = "세종",
            kingReignYear = "세종 28년",
            gregorianYear = 1446,
            lunarDate = "9월 29일 갑오",
            articleNumber = "1번째기사",
            excerpt = "이달에 훈민정음(訓民正音)이 완성되었다. 어제(御製) 서문과 집현전 응교 정인지(鄭麟趾)의 해례 서문이 실리다.",
            fullText = "이달에 훈민정음(訓民正音)이 완성되었다. 어제(御製)에 이르길 '나랏말싸미 힉귁에 달라 문자와로 서로 사맛디 아니할쎄, 이런 전차로 어린 백성이 니르고져 홀 배 있어도 마침내 제 뜻을 시러 펼디 못할 놈이 하니라. 내 이를 어엿삐 여겨 새론 스물여덟 자를 맹가노니 사람마다 수비 익혀 날로 쑤메 뼠안케 하고저 할 따름이니라' 하였다.",
            originalHanjaText = "是月，《訓民正音》成。御製曰：‘國之語音，異乎中國，與文字不相流通...’",
            url = "https://sillok.history.go.kr/id/kda_12509029_001",
            locations = listOf(LOC_JIPHYEONJEON, LOC_GYEONGBOKGUNG),
            categoryTags = listOf(SillokCategory.CULTURE)
        ),
        SillokArticle(
            articleId = "kda_12802010_001",
            title = "세종실록 93권, 세종 23년 8월 18일 무인 1번째기사 / 측우기를 설치하여 우량을 측정하게 하다",
            king = "세종",
            kingReignYear = "세종 23년",
            gregorianYear = 1441,
            lunarDate = "8월 18일 무인",
            articleNumber = "1번째기사",
            excerpt = "서운관에 구리로 만든 주철 측우기(測雨器)를 제작하여 세우고, 각 도 각 고을에 유지를 내려 빗물의 깊이를 푼, 치 단위로 정밀하게 관측하여 보고하도록 하다.",
            fullText = "서운관(書雲觀)에 구리로 주조한 측우기를 설치하고 궁궐 및 각 도의 수령들로 하여금 비가 내릴 때마다 빗물이 고인 깊이를 척(尺)·촌(寸)·분(分)까지 측정하여 주상께 상소하도록 하였으니 과학 농정의 기틀이 마련되었다.",
            originalHanjaText = "鑄鐵爲測雨器，置於書雲觀，令京外諸官，量雨深淺以聞。",
            url = "https://sillok.history.go.kr/id/kda_12802010_001",
            locations = listOf(LOC_GYEONGBOKGUNG),
            categoryTags = listOf(SillokCategory.SCIENCE)
        ),
        SillokArticle(
            articleId = "kna_12504010_001",
            title = "선조실록 26권, 선조 25년 4월 13일 계묘 1번째기사 / 왜적이 부산포에 침입하다",
            king = "선조",
            kingReignYear = "선조 25년",
            gregorianYear = 1592,
            lunarDate = "4월 13일 계묘",
            articleNumber = "1번째기사",
            excerpt = "왜적이 대거 함대를 몰아 부산포에 침입하였다. 첨사 정발이 장렬히 전사하고 임진왜란이 시작되다.",
            fullText = "왜적의 배 수백 척이 동래 부산포 해안에 기습 도달하였다. 절충장군 부산첨사 정발이 수군을 이끌고 성을 사수하다가 적의 조총 총탄에 맞아 전사하니, 온 성이 함락되고 조정이 대단히 경악하였다.",
            originalHanjaText = "倭賊大至釜山浦，僉使鄭發戰死，城陷。",
            url = "https://sillok.history.go.kr/id/kna_12504010_001",
            locations = listOf(LOC_JEONJU_SILLOK, LOC_GYEONGBOKGUNG),
            categoryTags = listOf(SillokCategory.MILITARY)
        ),
        SillokArticle(
            articleId = "kna_12507008_002",
            title = "선조실록 28권, 선조 25년 7월 8일 정미 2번째기사 / 이순신이 한산도에서 왜선을 대파하다",
            king = "선조",
            kingReignYear = "선조 25년",
            gregorianYear = 1592,
            lunarDate = "7월 8일 정미",
            articleNumber = "2번째기사",
            excerpt = "전라좌수사 이순신과 전라우수사 이억기가 한산도 앞바다에서 왜적 함대 70여 척을 학익진으로 유인하여 59척을 격침 및 포획하는 대승을 거두다.",
            fullText = "전라좌도 수군절도사 이순신이 옥포, 당포 해전에 이어 한산도 해상에서 왜적의 흉봉을 무찌르고자 바다 넓은 곳으로 유인하여 거북선과 장대함으로 학익진을 형성하여 포격을 가하니, 적선 70여 척 중 59척을 수장시키고 적장 와키자카의 군대를 궤멸시켰다.",
            originalHanjaText = "水使李舜臣與李億祺，大破倭船於閑山島，斬獲無算。",
            url = "https://sillok.history.go.kr/id/kna_12507008_002",
            locations = listOf(LOC_HANSANDO),
            categoryTags = listOf(SillokCategory.MILITARY)
        ),
        SillokArticle(
            articleId = "kna_12709016_001",
            title = "선조실록 92권, 선조 30년 9월 16일 무미 1번째기사 / 이순신이 명량에서 13척의 배로 승전하다",
            king = "선조",
            kingReignYear = "선조 30년",
            gregorianYear = 1597,
            lunarDate = "9월 16일 무미",
            articleNumber = "1번째기사",
            excerpt = "통제사 이순신이 진도 울돌목 거친 물살을 이용하여 적선 133척의 진격을 가로막고 31척을 분쇄하여 전 조선 바다를 지켜내다.",
            fullText = "통제사 이순신이 삼도수군을 다시 추스르고 진도 명량 울돌목의 바닷물 역류 시각을 미리 파악하여, 거친 수로에서 적의 대함대를 일렬로 좁은 해협에 오게 만든 후 일제히 총통을 쏘아 적의 주력 함대를 전멸시켰다. 이로써 서해로 진격하려던 왜군의 작전이 완전히 무산되었다.",
            originalHanjaText = "統制使李舜臣以戰船十三隻，擊破賊船百餘隻於鳴梁，全南捷聞。",
            url = "https://sillok.history.go.kr/id/kna_12709016_001",
            locations = listOf(LOC_MYEONGNYANG),
            categoryTags = listOf(SillokCategory.MILITARY)
        ),
        SillokArticle(
            articleId = "kba_11412014_001",
            title = "인조실록 33권, 인조 14년 12월 14일 丙子 1번째기사 / 청나라 대군 침입으로 인조가 남한산성에 들어가다",
            king = "인조",
            kingReignYear = "인조 14년",
            gregorianYear = 1636,
            lunarDate = "12월 14일 병자",
            articleNumber = "1번째기사",
            excerpt = "청나라 칸 용골대와 대군이 압록강을 건너 기습 한양으로 육박하매, 상이 세자와 백관을 거느리고 밤을 타 남한산성으로 피신하다.",
            fullText = "청나라 대군이 선발대를 급파하여 한양 진입 길목을 차단함에 따라 강화도로 가는 길이 막히자, 임금이 세자 및 백관들을 거느리고 남한산성에 안착하여 수성 장졸들을 격려하고 사기를 북돋우다.",
            originalHanjaText = "清兵突至京師，上入南漢山城，籠城自守。",
            url = "https://sillok.history.go.kr/id/kba_11412014_001",
            locations = listOf(LOC_NAMHANSANSEONG),
            categoryTags = listOf(SillokCategory.MILITARY, SillokCategory.FOREIGN)
        ),
        SillokArticle(
            articleId = "kwa_10003010_001",
            title = "정조실록 1권, 정조 즉위년 3월 10일 신사 1번째기사 / 과인은 사도세자의 아들이다 하교하다",
            king = "정조",
            kingReignYear = "정조 즉위년",
            gregorianYear = 1776,
            lunarDate = "3월 10일 신사",
            articleNumber = "1번째기사",
            excerpt = "정조 임금이 숭정전에 나와 문무백관을 조회하며 백관들에게 '아! 과인은 사도세자의 아들이다'라고 선언하여 조야를 엄숙하게 하다.",
            fullText = "상이 숭정전에 나와 하교하기를 '아! 과인은 사도세자의 아들이다. 선왕께서 추숭하는 도리를 정하셨으나 혈육의 애통함은 감출 수 없다. 효장세자의 후사로서 계통을 잇지만 내 마음의 본뜻은 변함이 없느니라' 하였다.",
            originalHanjaText = "上御崇政殿，頒敎曰：‘嗚呼！寡人思悼世子之子也...’",
            url = "https://sillok.history.go.kr/id/kwa_10003010_001",
            locations = listOf(LOC_CHANGDEOKGUNG, LOC_GYEONGBOKGUNG),
            categoryTags = listOf(SillokCategory.ROYAL, SillokCategory.POLITICS)
        ),
        SillokArticle(
            articleId = "kwa_10009025_001",
            title = "정조실록 1권, 정조 즉위년 9월 25일 癸丑 1번째기사 / 창덕궁에 규장각을 설치하다",
            king = "정조",
            kingReignYear = "정조 즉위년",
            gregorianYear = 1776,
            lunarDate = "9월 25일 계축",
            articleNumber = "1번째기사",
            excerpt = "창덕궁 북원에 규장각(奎章閣)을 완성하고 제학, 직제학, 검서관을 두어 왕실 도서를 보관하고 국가 정책과 문예 연구의 중심지로 삼다.",
            fullText = "규장각을 창덕궁 영화당 북쪽에 신축 건립하고, 유득공, 이덕무, 박제가, 서이수 등 서얼 출신의 뛰어난 인재들을 검서관으로 발탁 등용하여 참신한 문체 정반과 국가 학문 발전에 크게 이바지하도록 하였다.",
            originalHanjaText = "建奎章閣於昌德宮，選拔奎章閣檢書官，圖書備蓄，文風大振。",
            url = "https://sillok.history.go.kr/id/kwa_10009025_001",
            locations = listOf(LOC_CHANGDEOKGUNG),
            categoryTags = listOf(SillokCategory.CULTURE, SillokCategory.POLITICS)
        ),
        SillokArticle(
            articleId = "kwa_12009010_001",
            title = "정조실록 45권, 정조 20년 9월 10일 신미 1번째기사 / 수원 화성 성역이 마침내 완공되다",
            king = "정조",
            kingReignYear = "정조 20년",
            gregorianYear = 1796,
            lunarDate = "9월 10일 신미",
            articleNumber = "1번째기사",
            excerpt = "수원 화성의 모든 성벽과 4대문, 공심돈, 방화수류정이 완공되매 임금이 낙성연을 베풀고 노고를 치하하다.",
            fullText = "채제공이 총괄하고 정약용이 거중기와 녹로 등 과학 기구를 창안하여 시공한 수원 성곽 건설이 착공 2년 9개월 만에 성대히 끝났다. 성곽의 둘레가 5.7km에 달하며 동서양의 뛰어난 방어 건축 기법이 망라되었다.",
            originalHanjaText = "華城城役告成，上大悅，賜落成宴於華城行宮。",
            url = "https://sillok.history.go.kr/id/kwa_12009010_001",
            locations = listOf(LOC_HWASEONG),
            categoryTags = listOf(SillokCategory.SCIENCE, SillokCategory.POLITICS)
        ),
        SillokArticle(
            articleId = "kza_10101015_001",
            title = "태조실록 1권, 태조 1년 10월 15일 신미 1번째기사 / 새 도읍지를 한양으로 정하다",
            king = "태조",
            kingReignYear = "태조 1년",
            gregorianYear = 1392,
            lunarDate = "10월 15일 신미",
            articleNumber = "1번째기사",
            excerpt = "도평의사사에서 한양(漢陽)이 한반도의 중심이며 산수가 유려하고 교통이 편리하므로 새 도읍으로 적합함을 상소하여 승인받다.",
            fullText = "태조 이성계가 무학대사와 정도전 등의 의견을 종합하여 백악산 아래 배산임수의 명당인 한양을 조선의 새 수도로 확정하고, 궁궐 및 사직과 종묘 건설 착공을 승인하였다.",
            originalHanjaText = "定都於漢陽，命建宗廟社稷宮闕。",
            url = "https://sillok.history.go.kr/id/kza_10101015_001",
            locations = listOf(LOC_GYEONGBOKGUNG, LOC_JONGMYO),
            categoryTags = listOf(SillokCategory.POLITICS)
        )
    )
}

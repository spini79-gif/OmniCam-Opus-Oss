package local.jiege.ui

/** Photographic and darkroom reference entries for [FilmLookScreen] info dialogs and film fortune cards. */
internal object FilmGuide {

    internal data class StockGuide(
        val id: String,
        val name: String,
        val badge: String,
        val color: String,
        val tone: String,
        val scene: String,
    ) {
        fun toEntry(): InfoGuideEntry = InfoGuideEntry(
            title = name,
            badge = badge,
            sections = listOf(
                "Barwy" to color,
                "Tonalność" to tone,
                "Zastosowanie" to scene,
            ),
        )
    }

    val stocks: List<StockGuide> = listOf(
        StockGuide(
            id = "portra400",
            name = "Kodak Portra 400",
            badge = "Kodak · Negatyw barwny C-41 · ISO 400",
            color = "Średnie szarości pozostają czyste i neutralne, jasna skóra zyskuje miękki brzoskwiniowy odcień, a ciemna zachowuje naturalność bez szarości. Niebo ma lekko cyjanowy ton, zieleń jest przygaszona bez sztucznej jaskrawości; cienie są chłodnoniebieskie, a światła lekko różowocieple.",
            tone = "Zrównoważony, łagodny kontrast z naturalnie otwartymi cieniami i bardzo szeroką tolerancją na prześwietlenie. Forsowanie +1/+2 EV rozjaśnia światła, pogłębia cienie i skupia nasycenie.",
            scene = "Portrety w świetle zastanym, reportaż ślubny oraz sceny pod światło wymagające połączenia ładnej skóry i detali w światłach.",
        ),
        StockGuide(
            id = "ektar100",
            name = "Kodak Ektar 100",
            badge = "Kodak · Negatyw barwny C-41 · ISO 100",
            color = "Wysokie nasycenie i czysta separacja barw w całym zakresie tonalnym; czerwienie, pomarańcze i głębokie odcienie skóry są bardzo pełne. Niebo wpada w głęboki błękit z nutą cyjanu, cienie są chłodne, a światła zachowują ciepły akcent.",
            tone = "Jeden z najbardziej kontrastowych negatywów barwnych, z głęboką czernią i szybkim wygaszaniem świateł. Nawet dwie działki poniżej średniej szarości zachowuje wyraźną barwę.",
            scene = "Słoneczne krajobrazy, nowoczesna architektura, martwa natura i barwne sceny uliczne; przy jasnej skórze unikaj ostrego, ciepłego słońca.",
        ),
        StockGuide(
            id = "gold200",
            name = "Kodak Gold 200",
            badge = "Kodak · Negatyw barwny C-41 · ISO 200",
            color = "Neutralna szarość, charakterystyczne bursztynowo-złote światła i lekko chłodne, cyjanowe cienie utrzymujące przejrzystość. Obfite żółcie, czerwienie i pomarańcze ocieplają skórę, a niebo ma pogodny błękit.",
            tone = "Średnio wysoki kontrast i bogate nasycenie tonów pośrednich bez zatykania cieni; światła znoszą prześwietlenie nieco lepiej niż w Ektarze 100.",
            scene = "Popołudniowe słońce, portrety o zachodzie i ciepłe zdjęcia z podróży o klasycznym słonecznym klimacie.",
        ),
        StockGuide(
            id = "ultramax400",
            name = "Kodak UltraMax 400",
            badge = "Kodak · Negatyw barwny C-41 · ISO 400",
            color = "Wyraźnie wyższe nasycenie niż w Portrze 400, szczególnie żywe błękity i zielenie. Cienie są lekko chłodne, a światła mają delikatny ciepły nalot, co wzmacnia kontrast barwny.",
            tone = "Nieco łagodniejszy kontrast w tonach pośrednich niż w Goldzie 200, z wcześniejszym otwarciem cieni ułatwiającym pracę w słabszym świetle.",
            scene = "Pochmurna ulica, codzienne migawki i zdjęcia w zmiennym świetle dziennym oraz wnętrzach.",
        ),
        StockGuide(
            id = "kodacolor100",
            name = "Kodak Kodacolor 100",
            badge = "Kodak · Negatyw barwny C-41 · ISO 100",
            color = "Klasyczny ciepły charakter amatorskiego negatywu: lekko chłodne cienie, czysta szarość i ciepło-żółte światła. Naturalnie ocieplona skóra i żywe, lekko cyjanowe niebo.",
            tone = "Tradycyjna krzywa o średnim kontraście, pewnych cieniach i łagodnym przejściu w światłach.",
            scene = "Słoneczne zdjęcia rodzinne, ulica i codzienne kadry w ciepłym świetle dziennym.",
        ),
        StockGuide(
            id = "pro400h",
            name = "Fujifilm PRO 400H",
            badge = "Fujifilm · Negatyw 4-warstwowy C-41 · ISO 400",
            color = "Dzięki czwartej warstwie uczulonej na cyjan cienie są chłodne i zwiewne, szarość czysta, a światła subtelnie różane. Zieleń wpada w chłodny cyjan, a jasna skóra jest lekka i miękka.",
            tone = "Łagodny kontrast i szybkie wygaszanie nasycenia w światłach; przy prześwietleniu jasne partie miękko bieleją.",
            scene = "Delikatne portrety w świetle dziennym, pochmurna pogoda, jasne martwe natury i lekki reportaż.",
        ),
        StockGuide(
            id = "pro160ns",
            name = "Fujifilm PRO 160NS",
            badge = "Fujifilm · Negatyw 4-warstwowy C-41 · ISO 160",
            color = "Chłodne cyjanowe cienie i wyraźniejszy niż w PRO 400H różany ton w światłach, przy zachowaniu pełniejszego nasycenia i zdrowego koloru skóry.",
            tone = "Otwarta, gładka tonalność z dobrze czytelnymi cieniami i subtelnym przejściem na skórze oraz tkaninach.",
            scene = "Portrety przy oknie, miękkie faktury architektury i jasne kadry z naturalnym kolorem cery.",
        ),
        StockGuide(
            id = "superia200",
            name = "Fujifilm Superia 200",
            badge = "Fujifilm · Negatyw 4-warstwowy C-41 · ISO 200",
            color = "Wysokie nasycenie tonów pośrednich, wyraźne błękity, zielenie i magenty oraz lekko rozjaśniona, ciepła skóra. Chłodne cienie kontrastują z lekko żółtawymi światłami.",
            tone = "Dość wysoki kontrast jak na negatyw codzienny, z głębokimi cieniami i zwartymi światłami.",
            scene = "Słoneczna ulica, parkowa zieleń i barwne wyjazdy.",
        ),
        StockGuide(
            id = "superia400",
            name = "Fujifilm Superia X-TRA 400",
            badge = "Fujifilm · Negatyw 4-warstwowy C-41 · ISO 400",
            color = "Świetnie radzi sobie w mieszanym świetle: czyste błękity i zielenie, lekko różowe światła i delikatnie chłodne cienie zachowujące barwę obiektów.",
            tone = "Nieco łagodniejszy kontrast niż w Superii 200, stabilna czerń i dobra tolerancja na błędy naświetlania.",
            scene = "Deszczowa ulica, mieszane światło sztuczne we wnętrzach i niebieska godzina.",
        ),
        StockGuide(
            id = "c200",
            name = "Fujifilm C200",
            badge = "Fujifilm · Negatyw 4-warstwowy C-41 · ISO 200",
            color = "Pogodny błękit nieba, nasycone czerwienie i pomarańcze oraz lekko ciepła skóra; na dopasowanym papierze cienie są lekko cyjanowo-zielone, a światła różowo-żółte.",
            tone = "Kontrast i nasycenie pomiędzy Superią 400 a 200, z nieco jaśniejszymi cieniami.",
            scene = "Słoneczne spacery, roślinność i żywe codzienne zdjęcia.",
        ),
        StockGuide(
            id = "reala100",
            name = "Fujifilm Reala 100",
            badge = "Fujifilm · Negatyw 4-warstwowy C-41 · ISO 100",
            color = "Wierne, a zarazem przyjemne oddanie barw: neutralna skóra z lekkim rumieńcem, nasycone niebo i czyste zielenie. Chłodne cienie i lekko złocistoróżowe światła.",
            tone = "Wyrazisty kontrast na papierze dopasowanym; w trybie odniesienia cyfrowego przejścia stają się bardzo miękkie.",
            scene = "Portrety plenerowe w słońcu, kwiaty i wnętrza z mieszanym światłem dziennym.",
        ),
        StockGuide(
            id = "reala500d",
            name = "Fujifilm ETERNA Reala 500D",
            badge = "Fujifilm · Negatyw filmowy ECN-2 · ISO 500",
            color = "Z kopią Eterna-CP daje chłodne, cyjanowo-zielone cienie i łagodne bursztynowo-różowe światła przy stonowanej, filmowej skórze.",
            tone = "Szeroka rozpiętość tonalna filmu kinowego, zwarte tony średnie i bardzo długie, miękkie światła.",
            scene = "Dzienne ujęcia filmowe, kadry pod światło w cieniu drzew i nastrojowe portrety.",
        ),
        StockGuide(
            id = "verita200d",
            name = "Fotonation VERITA 200D",
            badge = "Fotonation · Negatyw filmowy dzienny ECN-2 · ISO 200",
            color = "Oliwkowe cienie, lekko chłodna szarość i fioletowoniebieskie światła. Żywe niebo, chłodna zieleń i delikatnie przygaszona skóra.",
            tone = "Najłagodniejszy kontrast wśród zwykłych negatywów barwnych, bez gwałtownego odcinania czerni i bieli.",
            scene = "Nastrojowe portrety w pochmurny dzień i miękkie eksperymenty barwne.",
        ),
        StockGuide(
            id = "lomocolor100",
            name = "Lomography Color Negative 100",
            badge = "Lomography · Negatyw barwny C-41 · ISO 100",
            color = "Stonowane nasycenie i ciepłe przesunięcie w stronę pomarańczu, nadające zdjęciom miękki charakter dawnych odbitek barwnych.",
            tone = "Średni kontrast z szybkim rozbielaniem i spadkiem nasycenia w prześwietlonych partiach.",
            scene = "Nostalgiczne ujęcia dzienne, stare szyldy i spokojne martwe natury.",
        ),
        StockGuide(
            id = "phoenix200",
            name = "Harman Phoenix 200",
            badge = "Harman · Eksperymentalny negatyw C-41 · ISO 200",
            color = "Brak klasycznej pomarańczowej maski daje nietypową paletę: ciemne fioletowawe cienie, mocne czerwienie i błękity oraz wyraźną wrażliwość na ekspozycję.",
            tone = "Wysoki, eksperymentalny kontrast z szybkim spadkiem w cieniach i jasnymi światłami.",
            scene = "Mocne słońce, kontrastowa architektura i odważna ulica (przy portretach pilnuj pomiaru światła).",
        ),
        StockGuide(
            id = "cinestill400d",
            name = "CineStill 400D",
            badge = "CineStill · Negatyw filmowy dzienny C-41 · ISO 400",
            color = "Czysta szarość, lekko fioletowe cienie i subtelny chłodny akcent w światłach; ciepła, jasna skóra i głęboki błękit.",
            tone = "Niższy kontrast niż w większości negatywów C-41, otwarte cienie i długie, łagodne światła.",
            scene = "Codzienna ulica i światło zmierzchu z filmową rozpiętością w procesie C-41.",
        ),
        StockGuide(
            id = "cinestill800t",
            name = "CineStill 800T",
            badge = "CineStill · Negatyw filmowy żarowy C-41 · ISO 800",
            color = "Oparty na emulsji 500T; na standardowym papierze zachowuje umiarkowane nasycenie, chłodne cienie i przygaszoną zieleń.",
            tone = "Miękki kontrast i otwarte cienie; obsługuje wywoływanie nominalne oraz forsowanie +1/+2 EV.",
            scene = "Nocne ulice, neony i mieszane oświetlenie sztuczne; filmowy chłód uzyskasz wybierając kopię kinową.",
        ),
        StockGuide(
            id = "vision500t",
            name = "Kodak Vision3 500T",
            badge = "Kodak · Negatyw filmowy żarowy ECN-2 · ISO 500",
            color = "Z kopią kinową 2383 daje chłodny, niebieskofioletowy ton ekranowy, głębokie cienie i wyraźny rozdział ciepłych oraz zimnych barw.",
            tone = "Kinowa gęstość: głęboka czerń, stabilna szarość i ogromny zapas w światłach; forsowanie od -1 do +2 EV.",
            scene = "Nocne sceny w świetle sztucznym, chłodne miasto i sceny o dużym kontraście.",
        ),
        StockGuide(
            id = "vision250d",
            name = "Kodak Vision3 250D",
            badge = "Kodak · Negatyw filmowy dzienny ECN-2 · ISO 250",
            color = "Z kopią 2383 zachowuje chłodny kinowy charakter, ale oddaje więcej zieleni i żółci w tonach średnich oraz naturalną skórę.",
            tone = "Bardzo szeroka dynamika, płynny kontrast i duży zapas w światłach (-1 do +2 EV).",
            scene = "Dzienne ujęcia plenerowe, drogi, architektura pod światło i portrety w cieniu.",
        ),
        StockGuide(
            id = "eterna500",
            name = "Fujifilm Eterna 500",
            badge = "Fujifilm · Negatyw filmowy ECN-2 · ISO 500",
            color = "Z kopią Eterna-CP tworzy charakterystyczne cyjanowo-zielone cienie, stonowane nasycenie i łagodnie ocieplone światła.",
            tone = "Spokojny, niski kontrast z bardzo łagodnym wygaszaniem jasnych partii.",
            scene = "Pochmurne sceny fabularne, spokojne portrety i reportaż w słabym świetle.",
        ),
        StockGuide(
            id = "eternavivid500",
            name = "Fujifilm Eterna Vivid 500",
            badge = "Fujifilm · Negatyw filmowy ECN-2 · ISO 500",
            color = "Wyraźnie wyższe nasycenie zieleni, błękitu, żółci i czerwieni niż w Eternie 500, z lekko złocistymi światłami.",
            tone = "Głębsza czerń i żywszy kontrast przy zachowaniu płynnych świateł filmu kinowego.",
            scene = "Dynamiczne sceny o zmierzchu, miasto nocą i kadry wymagające mocniejszego koloru.",
        ),
        StockGuide(
            id = "aerocolor2460",
            name = "Kodak Aerocolor IV 2460",
            badge = "Kodak · Negatyw lotniczy bez maski · ISO 100",
            color = "Głęboki kobaltowy błękit nieba, chłodna zieleń, pełne czerwienie i czysta skóra bez zażółcenia.",
            tone = "Domyślnie łagodniejszy kontrast niż w Portrze 400; obsługuje forsowanie aż do +4 EV.",
            scene = "Architektura na tle błękitnego nieba, woda i mocne forsowanie pod twardy kontrast.",
        ),
        StockGuide(
            id = "provia100f",
            name = "Fujifilm Provia 100F",
            badge = "Fujifilm · Slajd barwny E-6 · ISO 100",
            color = "Wzorzec neutralnego slajdu: czyste szarości, minimalnie chłodne cienie, przejrzyste błękity i jasna, lekko ciepła skóra.",
            tone = "Wyraźny kontrast pozytywu i głęboka czerń; światła przechodzą w biel ok. 2,5 EV powyżej szarości.",
            scene = "Krajobraz, architektura, produkt i wierne odwzorowanie barw na slajdzie.",
        ),
        StockGuide(
            id = "velvia50",
            name = "Fujifilm Velvia 50",
            badge = "Fujifilm · Wysokonasycony slajd E-6 · ISO 50",
            color = "Bardzo wysokie nasycenie nawet w głębokich cieniach, intensywne zielenie, błękity i bursztynowe światła.",
            tone = "Głęboka czerń i szybkie odcięcie świateł tworzą mocny efekt wizualny przy zachowaniu przejść w szarościach.",
            scene = "Lasy, wschody i zachody słońca, jesień — wymaga starannej ochrony świateł.",
        ),
        StockGuide(
            id = "astia100f",
            name = "Fujifilm Astia 100F",
            badge = "Fujifilm · Miękki slajd E-6 · ISO 100",
            color = "Najdelikatniejsze nasycenie wśród slajdów Fuji, wygładzona czerwień i czysta, jasnoróżowa skóra.",
            tone = "Najłagodniejszy kontrast i najszersze światła w rodzinie slajdów E-6.",
            scene = "Portrety w miękkim świetle dziennym, kwiaty i subtelne kadry pozytywowe.",
        ),
        StockGuide(
            id = "f64d",
            name = "Fujifilm F-64D",
            badge = "Fujifilm · Negatyw filmowy dzienny ECN-2 · ISO 64",
            color = "Cyjanowo-zielone cienie i delikatne brzoskwiniowo-złote światła, z żywszą zielenią niż w Eternie 500.",
            tone = "Długa, miękka krzywa filmowa i wysoka odporność świateł.",
            scene = "Portrety w słońcu, ogrody i klasyczne kino dzienne.",
        ),
        StockGuide(
            id = "ektachromee100",
            name = "Kodak Ektachrome E100",
            badge = "Kodak · Współczesny slajd E-6 · ISO 100",
            color = "Lekko chłodne cienie, czysta szarość i złociste wysokie światła przy żywych błękitach i zieleniach.",
            tone = "Głęboka czerń i rześki kontrast z dobrym utrzymaniem koloru w jasnych partiach.",
            scene = "Słoneczne krajobrazy, woda, błękitne niebo i moda w plenerze.",
        ),
        StockGuide(
            id = "kodachrome25",
            name = "Kodak Kodachrome 25",
            badge = "Kodak · Slajd K-14 · ISO 25",
            color = "Klasyczna barwa K-14: głębokie błękity, ceglaste czerwienie, chłodne cienie i lekko miedziana skóra.",
            tone = "Twardy, zwarty kontrast i głęboka czerń dające gęsty, plastyczny obraz.",
            scene = "Mocne słońce, nadmorska architektura i wyrazisty reportaż.",
        ),
        StockGuide(
            id = "kodachrome64",
            name = "Kodak Kodachrome 64",
            badge = "Kodak · Slajd K-14 · ISO 64",
            color = "Złociste światła, oliwkowa zieleń i głębokie czerwienie w klimacie reportaży z XX wieku.",
            tone = "Wyrazisty kontrast i nieco luźniejsza czerń niż w wersji 25.",
            scene = "Ulica, ceglana architektura, jesień i popołudniowy dokument.",
        ),
        StockGuide(
            id = "kodachrome200",
            name = "Kodak Kodachrome 200",
            badge = "Kodak · Szybki slajd K-14 · ISO 200",
            color = "Chłodniejsze cienie i światła, wyraźnie spokojniejsze nasycenie z akcentem na głębokie błękity.",
            tone = "Łagodniejszy kontrast i późniejsze odcięcie świateł niż w wersjach 25 i 64.",
            scene = "Pochmurna lub deszczowa ulica i reportaż w słabszym świetle.",
        ),
        StockGuide(
            id = "agfachrome50",
            name = "Agfachrome RSX II 50",
            badge = "Agfa · Wolny slajd E-6 · ISO 50",
            color = "Chłodne szaroniebieskie cienie i różowawe światła przy rześkich błękitach i zieleniach.",
            tone = "Twardszy kontrast w tonach średnich niż w Provii 100F i Velvii 50.",
            scene = "Klasyczna architektura w słońcu, ogrody i martwa natura.",
        ),
        StockGuide(
            id = "agfachrome100",
            name = "Agfachrome RSX II 100",
            badge = "Agfa · Uniwersalny slajd E-6 · ISO 100",
            color = "Wyraźny różany ton w światłach, chłodne cienie i wysokie nasycenie tonów pośrednich.",
            tone = "Najostrzejszy kontrast środkowy i szybkie wygaszanie świateł w tej serii.",
            scene = "Jasny krajobraz, kwiaty i kolorowa architektura.",
        ),
        StockGuide(
            id = "agfachrome200",
            name = "Agfachrome RSX II 200",
            badge = "Agfa · Szybki slajd E-6 · ISO 200",
            color = "Zielonkawoniebieskie cienie, ciepłe światła i miękka oliwkowa zieleń.",
            tone = "Najłagodniejszy kontrast i najbardziej otwarte cienie wśród slajdów.",
            scene = "Pochmurne ulice, cień lasu i miękkie portrety.",
        ),
        StockGuide(
            id = "lomochromemetropolis",
            name = "LomoChrome Metropolis",
            badge = "Lomography · Niskonasycony negatyw C-41 · ISO 100–400",
            color = "Mocno wyciszone kolory, chłodne szarości i przygaszona czerwień oraz oliwkowa zieleń w klimacie wybielania.",
            tone = "Spłaszczony kontrast z podniesionymi cieniami i przygaszonymi światłami.",
            scene = "Betonowa architektura, deszczowe wiadukty i minimalistyczna ulica.",
        ),
        StockGuide(
            id = "lomochromepurple",
            name = "LomoChrome Purple",
            badge = "Lomography · Negatyw z przesunięciem barw C-41 · ISO 100–400",
            color = "Zamienia zieleń roślin w fiolet i magentę, żółć w ciemną magentę, a błękit nieba w szmaragdowy cyjan.",
            tone = "Średni kontrast z lekkim wyciszeniem nasycenia w skrajnych partiach.",
            scene = "Eksperymenty barwne w parkach, lasach i wśród żółtych kwiatów.",
        ),
        StockGuide(
            id = "lomochrometurquoise",
            name = "LomoChrome Turquoise",
            badge = "Lomography · Negatyw z odwróceniem ciepło/zimno C-41 · ISO 100–400",
            color = "Odwraca oś ciepło–zimno: pomarańcze i skóra stają się chłodnoniebieskie, a niebo bursztynowo-pomarańczowe.",
            tone = "Miękki, niski kontrast z podniesioną czernią i łagodnymi światłami.",
            scene = "Słoneczne wybrzeże, metalowa architektura i eksperymentalny portret.",
        ),
        StockGuide(
            id = "acros100",
            name = "Fujifilm Neopan Acros 100 II",
            badge = "Fujifilm · Drobnoziarnisty negatyw cz.-b. · ISO 100",
            color = "Uczulenie ortopanchromatyczne rozjaśnia zieleń, wygładza skórę i naturalnie przyciemnia błękitne niebo bez filtrów.",
            tone = "Wyjątkowo drobne ziarno, czysta czerń i bardzo płynne przejście do jasnych tonów.",
            scene = "Faktury architektury, precyzyjna martwa natura i gładka fotografia czarno-biała.",
        ),
        StockGuide(
            id = "trix400",
            name = "Kodak Tri-X 400",
            badge = "Kodak · Klasyczny reporterski negatyw cz.-b. · ISO 400",
            color = "Klasyczna czułość panchromatyczna dobrze oddzielająca skórę i ciepłe tony od chłodnego tła.",
            tone = "Charakterystyczna krzywa S i wyraziste ziarno; przy forsowaniu +2/+3 EV zyskuje surową reporterską siłę.",
            scene = "Ulica, reportaż, koncerty i dramatyczne światło zastane.",
        ),
        StockGuide(
            id = "tmax100",
            name = "Kodak T-MAX 100",
            badge = "Kodak · Negatyw cz.-b. T-Grain · ISO 100",
            color = "Równomierna, neutralna zamiana barw na odcienie szarości zgodna z jasnością motywów.",
            tone = "Bardzo drobne ziarno, wysoka rozdzielczość i niemal liniowa rozpiętość tonalna.",
            scene = "Portret studyjny, detal, nowoczesna architektura i krajobraz do dużych powiększeń.",
        ),
        StockGuide(
            id = "doublex5222",
            name = "Kodak Double-X 5222",
            badge = "Kodak · Kinowy negatyw cz.-b. 35 mm · EI 250",
            color = "Łagodne oddanie skóry w świetle żarowym i głębokie, spokojne cienie dopasowane do narracji filmowej.",
            tone = "Długa dynamika od bazy po światła, żywe klasyczne ziarno i szeroki zakres forsowania (-2 do +3 EV).",
            scene = "Filmowa ulica, wyraziste portrety i nastrojowe wnętrza.",
        ),
        StockGuide(
            id = "hp5plus400",
            name = "Ilford HP5 Plus 400",
            badge = "Ilford · Elastyczny negatyw cz.-b. · ISO 400",
            color = "Miękkie, neutralne przejścia szarości przyjazne dla skóry i rozproszonego światła pochmurnego dnia.",
            tone = "Jedna z największych tolerancji naświetlania wśród filmów cz.-b.; dobrze znosi forsowanie +1/+2 EV.",
            scene = "Codzienny reportaż, podróże i zmienny kontrast oświetlenia.",
        ),
        StockGuide(
            id = "fp4plus125",
            name = "Ilford FP4 Plus 125",
            badge = "Ilford · Średnioczuły negatyw cz.-b. · ISO 125",
            color = "Klasyczna równowaga panchromatyczna łącząca czytelne niebo z naturalną szarością skóry.",
            tone = "Zwarte, szlachetne ziarno i wysoka odporność świateł; świetny od EI 50 do EI 200.",
            scene = "Portret w świetle dziennym, spokojny krajobraz i klasyczna architektura.",
        ),
        StockGuide(
            id = "delta3200",
            name = "Ilford Delta 3200",
            badge = "Ilford · Wysokoczuły negatyw cz.-b. · EI 3200",
            color = "Zachowuje czytelny rozdział jasności nawet w bardzo słabym i mieszanym świetle nocnym.",
            tone = "Wyraźne, duże ziarno i miękki, elastyczny kontrast stworzony do ciemnych scen.",
            scene = "Nocne ulice, koncerty, ciemne kawiarnie i świadoma ziarnista estetyka.",
        ),
        StockGuide(
            id = "instaxmini",
            name = "Fujifilm Instax Mini",
            badge = "Fujifilm · Papier natychmiastowy",
            color = "Neutralna szarość, rozjaśniona i ocieplona skóra oraz przyciemnione błękity i zielenie.",
            tone = "Kontrastowy pozytyw natychmiastowy z miękkim przejściem w biel.",
            scene = "Spotkania, ciepłe wnętrza i spontaniczne pamiątki.",
        ),
    )
    private val stocksById = stocks.associateBy { it.id }

    fun film(filmId: String, fallbackTitle: String): InfoGuideEntry? =
        stocksById[filmId]?.toEntry() ?: fallbackTitle.takeIf { it.isNotBlank() }?.let {
            InfoGuideEntry(title = it, sections = listOf("" to "Charakterystyka fizyczna emulsji i barw wywoływania."))
        }

    fun finishOption(
        finishId: String,
        resolvedLabel: String,
        isPositiveFilm: Boolean,
        isReflectionFilm: Boolean,
    ): InfoGuideEntry? = when (finishId) {
        "match" -> when {
            isReflectionFilm -> InfoGuideEntry(
                title = "Domyślne wykończenie ($resolvedLabel)",
                badge = "Oryginalny papier natychmiastowy",
                sections = listOf(
                    "" to "Papier zawiera w sobie chemię wywołującą i białą warstwę odbijającą, tworząc gotowy pozytyw bez dodatkowego powiększania.",
                ),
            )
            isPositiveFilm -> InfoGuideEntry(
                title = "Domyślne wykończenie ($resolvedLabel)",
                badge = "Podgląd slajdu pozytywowego",
                sections = listOf(
                    "" to "Slajdy E-6 / K-14 po wywołaniu od razu tworzą przejrzysty pozytyw o czystej bieli i pełnych cieniach. Aby uzyskać wygląd odbitki, wybierz poniżej Ilfochrome.",
                ),
            )
            else -> InfoGuideEntry(
                title = "Domyślne wykończenie ($resolvedLabel)",
                badge = "Dopasowane medium odbitkowe",
                sections = listOf(
                    "" to "Negatyw barwny ma pomarańczową maskę i odwrócone gęstości; dopiero dopasowany papier RA-4 lub kopia kinowa przywraca docelową czerń, kontrast i balans barw.",
                ),
            )
        }
        "digital" -> InfoGuideEntry(
            title = "Odniesienie cyfrowe",
            badge = "Bez papieru · bezpośrednia inwersja gęstości",
            sections = listOf(
                "Charakterystyka" to "Omija ograniczenia kontrastu papieru i bezpośrednio odwzorowuje gęstość warstw filmu: zwykle daje łagodniejszy kontrast, jaśniejsze cienie i szersze światła.",
                "Zastosowanie" to "Dobre do zachowania maksimum detali w cieniach i światłach oraz do porównywania charakteru samych filmów.",
            ),
        )
        "edge" -> InfoGuideEntry(
            title = "Kodak Ektacolor Edge",
            badge = "Klasyczny papier barwny RA-4",
            sections = listOf(
                "" to "Standardowy papier RA-4 Kodaka: neutralne tony pośrednie, lekko chłodne cienie, płynne światła i ciepła skóra. Łagodniejszy niż Endura i pełniejszy niż Crystal.",
            ),
        )
        "crystal" -> InfoGuideEntry(
            title = "Fujifilm Crystal Archive",
            badge = "Łagodny papier RA-4 Fuji",
            sections = listOf(
                "" to "Najłagodniejszy i najbardziej stonowany z trzech papierów RA-4. Przesuwa niebo w chłodny cyjan, daje czystą skórę i lekko różowe światła.",
            ),
        )
        "endura" -> InfoGuideEntry(
            title = "Kodak Endura Premier",
            badge = "Kontrastowy papier profesjonalny RA-4",
            sections = listOf(
                "" to "Najwyższy kontrast, najgłębsza czerń i najmocniejsze nasycenie tonów pośrednich w grupie RA-4. Ociepla skórę w stronę złocistego pomarańczu.",
            ),
        )
        "v2383" -> InfoGuideEntry(
            title = "Kodak Vision 2383",
            badge = "Kopia kinowa (lampa ksenonowa)",
            sections = listOf(
                "" to "Klasyczna kopia projekcyjna: obniżona średnia szarość daje duży zapas w światłach, głęboką czerń i chłodny niebieskofioletowy ton ekranowy.",
            ),
        )
        "v2393" -> InfoGuideEntry(
            title = "Kodak Vision Premier 2393",
            badge = "Kopia kinowa o głębokiej czerni",
            sections = listOf(
                "" to "Głębsza czerń niż w 2383 oraz wyższe nasycenie czerwieni i błękitów w tonach średnich i cieniach.",
            ),
        )
        "eterna" -> InfoGuideEntry(
            title = "Fujifilm Eterna-CP 3513DI",
            badge = "Łagodna kopia kinowa Fuji",
            sections = listOf(
                "" to "Miększy kontrast i delikatniejszy chłód niż w kopiach Kodaka, z cyjanowo-zielonymi cieniami i lekko złocistymi światłami.",
            ),
        )
        "exr" -> InfoGuideEntry(
            title = "Kodak Eastman EXR 5386",
            badge = "Kopia kinowa z lat 90.",
            sections = listOf(
                "" to "Najciemniejsza średnia szarość i najłagodniejszy kontrast wśród kopii kinowych, z wyraźnym fioletowoniebieskim chłodem.",
            ),
        )
        "eterna3521" -> InfoGuideEntry(
            title = "Fujifilm Eterna-CP 3521XD",
            badge = "Chłodna kopia kinowa Fuji o głębokiej czerni",
            sections = listOf(
                "" to "Zachowuje płynny kontrast Fuji, ale pogłębia czerń i przesuwa światła w chłodny błękit zamiast ciepłego złota.",
            ),
        )
        "agfa" -> InfoGuideEntry(
            title = "Agfa CP30",
            badge = "Europejska kopia kinowa",
            sections = listOf(
                "" to "Kontrast zbliżony do Vision 2383, lecz bardziej powściągliwy kolor: lekko cyjanowe szarości, głębokie niebieskie cienie i długie światła.",
            ),
        )
        "negative" -> InfoGuideEntry(
            title = "Podgląd negatywu",
            badge = "Z pomarańczową maską · prosto ze stołu podświetlanego",
            sections = listOf(
                "" to "Pokazuje wywołany negatyw bez odwracania: jasność i barwy są w negatywie, z widoczną pomarańczową maską procesów C-41 / ECN-2.",
            ),
        )
        "ilfo_cps" -> InfoGuideEntry(
            title = "Ilfochrome wysoki kontrast (CPS)",
            badge = "Kontrastowy papier pozytywowy Cibachrome",
            sections = listOf(
                "" to "Bezpośrednia odbitka ze slajdu o stromym kontraście i nasyconych czerwieniach, żółciach oraz pomarańczach.",
            ),
        )
        "ilfo_clm" -> InfoGuideEntry(
            title = "Ilfochrome standard (CLM)",
            badge = "Łagodny papier pozytywowy Cibachrome",
            sections = listOf(
                "" to "Spokojniejszy kontrast i nasycenie niż w CPS, z większą ilością detali w cieniach i łagodnymi światłami.",
            ),
        )
        else -> null
    }

    fun pushSummary(pushId: String, isPositiveFilm: Boolean): String = when (pushId) {
        "standard" -> "Wywoływanie nominalne według czułości filmu"
        "minus1" -> if (isPositiveFilm) {
            "Mocno otwiera światła, ale łatwo je prześwietlić"
        } else {
            "Łagodniejszy kontrast i większy zapas w światłach"
        }
        "plus1" -> if (isPositiveFilm) {
            "Stabilna szarość i cienie, łagodniej domknięte światła"
        } else {
            "Głębsze cienie, jaśniejsze światła i wyższe nasycenie"
        }
        "plus2" -> if (isPositiveFilm) {
            "Nieliniowe forsowanie o 2 EV: przebieg zależy od konkretnej emulsji"
        } else {
            "Jeszcze głębsze cienie i twardsze światła przy mocnym kontraście"
        }
        "plus4" -> "Ekstremalne forsowanie filmu lotniczego: twardy kontrast i gęsty kolor"
        "minus2" -> "Mocne niedowołanie -2 EV: wyraźnie zmiękcza kontrast i chroni światła"
        "minus1_3" -> "Delikatne wywoływanie EI 50 o niskim kontraście"
        "plus0_7" -> "Lekkie forsowanie EI 200: nieco jaśniejsze tony średnie i żywszy kontrast"
        "plus3" -> "Ekstremalne forsowanie +3 EV: głęboka czerń, twarde światła i wyraźne ziarno"
        else -> ""
    }

    fun pushOption(
        pushId: String,
        resolvedLabel: String,
        filmId: String,
        isPositiveFilm: Boolean,
    ): InfoGuideEntry? {
        val stockNote: Pair<String, String>? = when {
            filmId.startsWith("agfachrome") && pushId == "minus1" ->
                "Cecha krzywej tego filmu" to "Niedowołanie o 1 EV w Agfachrome mocno otwiera górną część krzywej; obraz jest bardzo jasny, dlatego w słońcu warto obniżyć korektę ekspozycji."
            filmId.startsWith("agfachrome") && pushId == "plus2" ->
                "Cecha krzywej tego filmu" to "W tym filmie +2 EV lekko unosi światła i tony średnie względem +1 EV oraz nieznacznie rozjaśnia najgłębsze cienie."
            filmId == "provia100f" && pushId == "plus2" ->
                "Cecha krzywej tego filmu" to "Provia 100F przy +2 EV mocniej tłumi światła niż przy +1 EV, zawężając dynamikę i lekko podnosząc najciemniejsze cienie."
            filmId == "astia100f" && pushId == "plus2" ->
                "Cecha krzywej tego filmu" to "Astia 100F przy +1 EV lekko przygasza światła, a przy +2 EV nieznacznie odbija tony średnie i światła z miększą czernią."
            (filmId == "velvia50" || filmId == "ektachromee100") && pushId == "plus1" ->
                "Zakres forsowania" to "Ze względu na wysoki kontrast i wąską tolerancję ten slajd przewiduje forsowanie do +1 EV."
            filmId == "aerocolor2460" && pushId == "plus2" ->
                "Cecha krzywej tego filmu" to "Aerocolor 2460 to kontrastowy film lotniczy — już przy +2 EV tony średnie i światła stają się bardzo wyraziste."
            filmId == "aerocolor2460" && pushId == "plus4" ->
                "Cecha krzywej tego filmu" to "Przejście z +2 na +4 EV dodatkowo zagęszcza światła i wprowadza mocne przesunięcia barwne między warstwami."
            !isPositiveFilm && pushId == "minus1" ->
                "Zakres filmów" to "Pomierzone krzywe -1 EV dostępne są dla negatywów filmowych (Vision3 / Eterna / F64D) i wybranych emulsji kinowych."
            else -> null
        }

        val entry = when (pushId) {
            "standard" -> InfoGuideEntry(
                title = resolvedLabel,
                badge = if (isPositiveFilm) "Slajd E-6 · wywoływanie nominalne" else "Negatyw · wywoływanie nominalne",
                sections = listOf(
                    "Wygląd obrazu" to "Standardowy czas wywoływania dla nominalnej czułości filmu, zachowujący fabryczny kontrast i równowagę barwną.",
                    "Punkt odniesienia" to "Wszystkie stopnie forsowania i niedowołania są wyrównane względem średniej szarości 18%, więc zmieniają kształt krzywej, a nie ogólną jasność.",
                ),
            )
            "minus1" -> if (isPositiveFilm) InfoGuideEntry(
                title = resolvedLabel,
                badge = "Slajd E-6 · niedowołanie (-1 EV)",
                sections = listOf(
                    "Wygląd obrazu" to "Krótsze pierwsze wywoływanie czarno-białe zostawia więcej halogenków srebra do odwrócenia w jasny pozytyw: światła stają się znacznie jaśniejsze.",
                    "Zastosowanie" to "Płaskie światło pochmurnego dnia lub jasna stylistyka high-key; w ostrym słońcu zmniejsz ekspozycję.",
                ),
            ) else InfoGuideEntry(
                title = resolvedLabel,
                badge = "Negatyw · niedowołanie (-1 EV)",
                sections = listOf(
                    "Wygląd obrazu" to "Krótsze wywoływanie barwne łagodzi kontrast w tonach średnich i światłach oraz lekko wycisza nasycenie.",
                    "Zastosowanie" to "Ostre południowe słońce i sceny o bardzo dużej rozpiętości jasności.",
                ),
            )
            "plus1" -> if (isPositiveFilm) InfoGuideEntry(
                title = resolvedLabel,
                badge = "Slajd E-6 · forsowanie (+1 EV)",
                sections = listOf(
                    "Wygląd obrazu" to "Średnia szarość i cienie pozostają stabilne, a najwyższe światła łagodniej się domykają i trudniej je przepalić.",
                    "Charakterystyka" to "Dłuższe pierwsze wywoływanie lekko obniża maksymalną jasność pozytywu i delikatnie zmienia relacje barwne między warstwami.",
                ),
            ) else InfoGuideEntry(
                title = resolvedLabel,
                badge = "Negatyw · forsowanie (+1 EV)",
                sections = listOf(
                    "Wygląd obrazu" to "Pogłębia cienie, rozjaśnia tony średnie i światła oraz wyraźnie wzmacnia kontrast i nasycenie barw.",
                    "Charakterystyka" to "Trzy warstwy emulsji przyspieszają nierównomiernie, tworząc charakterystyczne dla danego filmu przesunięcie ciepło–zimno.",
                ),
            )
            "plus2" -> if (isPositiveFilm) InfoGuideEntry(
                title = resolvedLabel,
                badge = "Slajd E-6 · mocne forsowanie (+2 EV)",
                sections = listOf(
                    "Wygląd obrazu" to "Długie pierwsze wywoływanie działa nieliniowo: maksymalna czerń bywa nieco jaśniejsza, a różnice barwne między warstwami wyraźniejsze.",
                    "Wskazówka" to "Traktuj ten tryb jako osobny charakter tonalny dopasowany do konkretnego slajdu.",
                ),
            ) else InfoGuideEntry(
                title = resolvedLabel,
                badge = "Negatyw · mocne forsowanie (+2 EV)",
                sections = listOf(
                    "Wygląd obrazu" to "Kontrast i nasycenie rosną dalej względem +1 EV, z głębszymi cieniami i twardszymi światłami.",
                    "Wskazówka" to "Świetne do nocnych neonów i gęstych, kontrastowych kadrów.",
                ),
            )
            "minus2" -> InfoGuideEntry(
                title = resolvedLabel,
                badge = "Negatyw · głębokie niedowołanie (-2 EV)",
                sections = listOf(
                    "Wygląd obrazu" to "Znacznie skrócone wywoływanie mocno zmiękcza kontrast i daje duży zapas w jasnych partiach obrazu.",
                ),
            )
            "minus1_3" -> InfoGuideEntry(
                title = resolvedLabel,
                badge = "FP4 Plus EI 50 (-1⅓ EV)",
                sections = listOf(
                    "Wygląd obrazu" to "Odpowiada warunkom wywoływania Ilford dla EI 50: obniża kontrast i wygładza przejścia w światłach.",
                ),
            )
            "plus0_7" -> InfoGuideEntry(
                title = resolvedLabel,
                badge = "FP4 Plus EI 200 (+⅔ EV)",
                sections = listOf(
                    "Wygląd obrazu" to "Odpowiada warunkom wywoływania Ilford dla EI 200: lekko podnosi kontrast bez mocnego powiększania ziarna.",
                ),
            )
            "plus3" -> InfoGuideEntry(
                title = resolvedLabel,
                badge = "Ekstremalne forsowanie (+3 EV)",
                sections = listOf(
                    "Wygląd obrazu" to "Twardy, dramatyczny kontrast: głębokie cienie, szybko rosnące światła i wyraźniejsze ziarno.",
                ),
            )
            "plus4" -> InfoGuideEntry(
                title = resolvedLabel,
                badge = "Ekstremalne forsowanie (+4 EV · film lotniczy)",
                sections = listOf(
                    "Wygląd obrazu" to "Dostępne tylko dla wyjątkowo odpornych emulsji lotniczych: ściska tony średnie i jasne w bardzo mocny kontrast i gęste barwy.",
                ),
            )
            else -> null
        } ?: return null

        return if (stockNote != null) {
            entry.copy(sections = entry.sections + stockNote)
        } else {
            entry
        }
    }

    fun choiceGroup(choiceKey: String): InfoGuideEntry? = when (choiceKey) {
        "master_look_push" -> InfoGuideEntry(
            title = "Wywoływanie",
            badge = "Kontrola czasu wywoływania (Push / Pull)",
            sections = listOf(
                "" to "Zmienia kontrast, głębokość cieni i nasycenie przy zachowaniu stałej jasności średniej szarości. W odróżnieniu od zwykłego suwaka kontrastu porusza też równowagę barwną świateł i cieni.",
            ),
        )
        "master_look_filter" -> InfoGuideEntry(
            title = "Filtr obiektywowy",
            badge = "Optyczne filtrowanie widma (kompensacja TTL)",
            sections = listOf(
                "" to "Filtruje widmo światła jeszcze przed warstwami emulsji filmu i automatycznie kompensuje stratę światła (Filter Factor) według pomiaru TTL. W fotografii czarno-białej zmienia jasność nieba, zieleni i skóry zgodnie z zasadą przepuszczania barwy własnej i tłumienia dopełniającej.",
            ),
        )
        "master_look_finish" -> InfoGuideEntry(
            title = "Wykończenie",
            badge = "Medium odbitkowe lub projekcyjne",
            sections = listOf(
                "" to "Film określa podstawową barwę i ziarno, a wykończenie decyduje o głębi czerni, kontraście i chłodzie lub cieple świateł i cieni (papier RA-4, kopia kinowa, odniesienie cyfrowe albo podgląd negatywu).",
            ),
        )
        "master_look_style" -> InfoGuideEntry(
            title = "Styl odniesienia cyfrowego",
            badge = "Kalibracja bez papieru",
            sections = listOf(
                "" to "Dostępne dla negatywów barwnych w trybie odniesienia cyfrowego: pozwala wybrać między płaską krzywą zachowującą pełną rozpiętość filmu a standardowym kontrastem ciemniowym z regulacją twardości papieru.",
            ),
        )
        "master_look_grade" -> InfoGuideEntry(
            title = "Twardość papieru",
            badge = "Gradacja kontrastu odbitki (Grade)",
            sections = listOf(
                "" to "Przy stałej jasności motywu rozszerza lub zwęża rozpiętość między cieniami a światłami (odniesienie: papier standardowy nr 2). Miększy papier ratuje trudne światło pod słońce, a twardszy ożywia płaskie, pochmurne kadry.",
            ),
        )
        "master_look_light" -> InfoGuideEntry(
            title = "Światło podglądu",
            badge = "Barwa odbitki w różnym oświetleniu",
            sections = listOf(
                "" to "Symuluje oglądanie gotowej odbitki przy oknie, na stole podświetlanym lub pod ciepłą żarówką: biel papieru pozostaje neutralna, ale zmienia się względna jasność i żywość poszczególnych barwników.",
            ),
        )
        "master_look_flash" -> InfoGuideEntry(
            title = "Naświetlanie wstępne papieru",
            badge = "Słabe pre-naświetlenie (Pre-flash)",
            sections = listOf(
                "" to "Łagodzi ostre przejścia na skraju skali tonalnej: na papierach barwnych i kopiach kinowych wydobywa delikatne światła bez poszarzania czerni, a na papierach pozytywowych otwiera głębokie cienie.",
            ),
        )
        else -> null
    }

    fun spatialOverview(): InfoGuideEntry = InfoGuideEntry(
        title = "Ziarno i halacja",
        badge = "Ziarno srebra, rozproszenie w podłożu i skala formatu",
        sections = listOf(
            "" to "Łączy fizyczną symulację ziarna filmu, czerwonawej halacji wokół silnych źródeł światła, wielkości klatki (formatu) oraz kompensacji prześwietlonych źródeł światła.",
        ),
    )

    fun param(paramKey: String): InfoGuideEntry? = when (paramKey) {
        "master_film_age" -> InfoGuideEntry(
            title = "Wiek filmu (przeterminowanie)",
            badge = "Zadymienie termiczne emulsji (0–40 lat)",
            sections = listOf(
                "" to "Symuluje naturalne starzenie się filmu przy zachowaniu jasności głównego motywu: wraz z liczbą lat w cieniach narasta chłodna mgiełka bazowa, a kontrast i nasycenie łagodnieją.",
            ),
        )
        "master_film_preflash" -> InfoGuideEntry(
            title = "Naświetlanie wstępne negatywu",
            badge = "Równomierne pre-naświetlenie przed zdjęciem (0–25%)",
            sections = listOf(
                "" to "Podnosi najgłębsze cienie i łagodzi wysoki kontrast, praktycznie nie zmieniając jasności nieba ani skóry.",
            ),
        )
        "master_film_bleach" -> InfoGuideEntry(
            title = "Pominięcie wybielania (Bleach Bypass)",
            badge = "Pozostawienie srebra w emulsji (0–100%)",
            sections = listOf(
                "" to "Obniża nasycenie i mocno podnosi kontrast, pozostawiając w obrazie chłodny, metaliczno-srebrny charakter.",
            ),
        )
        "master_film_dir" -> InfoGuideEntry(
            title = "Separacja barw (sprzęgacze DIR)",
            badge = "Hamowanie międzywarstwowe (0–200%)",
            sections = listOf(
                "" to "Bez zmiany jasności reguluje czystość i rozdzielenie sąsiednich barw. 100% odpowiada charakterystyce fabrycznej filmu.",
            ),
        )
        "master_film_head_y" -> InfoGuideEntry(
            title = "Temperatura odbitki (filtr Y)",
            badge = "Korekcja żółtym filtrem powiększalnika (-10 do +10)",
            sections = listOf(
                "" to "Reguluje oś żółć–niebieski na etapie odbitki przy zachowaniu czystej bieli papieru.",
            ),
        )
        "master_film_light_r" -> InfoGuideEntry(
            title = "Światło kopiarki R (Printer Light R)",
            badge = "Kanał czerwony kopiarki filmowej (1–50, baza 25)",
            sections = listOf(
                "" to "Każdy krok to 0,025 log ekspozycji (12 kroków = 1 EV). Wyższa wartość kieruje kopię w chłodny cyjan, niższa w ciepłą czerwień.",
            ),
        )
        "master_film_light_g" -> InfoGuideEntry(
            title = "Światło kopiarki G (Printer Light G)",
            badge = "Kanał zielony kopiarki filmowej (1–50, baza 25)",
            sections = listOf(
                "" to "Reguluje oś zieleń–magenta na kopii kinowej (baza 25). Wyższa wartość dodaje magenty, niższa zieleni.",
            ),
        )
        "master_film_light_b" -> InfoGuideEntry(
            title = "Światło kopiarki B (Printer Light B)",
            badge = "Kanał niebieski kopiarki filmowej (1–50, baza 25)",
            sections = listOf(
                "" to "Reguluje oś niebieski–żółty na kopii kinowej (baza 25). Wyższa wartość ociepla kopię w stronę złota, niższa ją ochładza.",
            ),
        )
        "master_film_head_m" -> InfoGuideEntry(
            title = "Odcień odbitki (filtr M)",
            badge = "Korekcja filtrem magentowym powiększalnika (-10 do +10)",
            sections = listOf(
                "" to "Wyrównuje balans między zielenią a magentą, ułatwiając korekcję świetlówek i naturalnego odcienia skóry.",
            ),
        )
        "master_film_shadow" -> InfoGuideEntry(
            title = "Ochrona detali w cieniach (Dodging)",
            badge = "Miejscowe osłabienie naświetlania cieni (0–100%)",
            sections = listOf(
                "" to "Rozjaśnia ciemne partie poniżej średniej szarości bez rozbielania najgłębszej czerni i bez ruszania świateł.",
            ),
        )
        "master_film_highlight" -> InfoGuideEntry(
            title = "Ochrona detali w światłach (Burning)",
            badge = "Miejscowe doświetlenie świateł (0–100%)",
            sections = listOf(
                "" to "Przywraca fakturę i kolor w bardzo jasnych partiach obrazu bez zmiany cieni i tonów pośrednich.",
            ),
        )
        else -> null
    }
}
internal data class FortuneEntry(
    val title: String,
    val subtitle: String,
    val story: String,
    val mood: String,
)

internal val CAMERA_FORTUNES: List<FortuneEntry> = listOf(
    FortuneEntry(
        title = "Hasselblad X2D 100C",
        subtitle = "Hasselblad · Średnioformatowy bezlusterkowiec 44×33",
        story = "Poprzednik X1D zachwycał formą, ale wolniejszy autofokus i brak stabilizacji czyniły z niego aparat głównie do studia. W X2D Hasselblad zmieścił 100-megapikselową matrycę BSI CMOS 44×33, 16-bitową głębię koloru, 15 stopni dynamiki, 5-osiową stabilizację o skuteczności 7 EV oraz wbudowany dysk SSD 1 TB w aluminiowym korpusie poniżej 900 gramów. Bez trybu wideo, za to z czytelnym ekranem górnym, migawką centralną w obiektywach XCD i profilem HNCS pozwala swobodnie fotografować z ręki na ulicy.",
        mood = "Weź go do ręki i w ciszy zbieraj czyste światło.",
    ),
    FortuneEntry(
        title = "Hasselblad 500C/M",
        subtitle = "Hasselblad · Mechaniczny średni format 6×6",
        story = "Od 1970 roku ikona średniego formatu bez ani jednej płytki drukowanej. Korpus, obiektywy Carl Zeiss, wizjer i kaseta na film łączą się mechanicznie jak precyzyjne klocki — ta konstrukcja towarzyszyła misjom Apollo na Księżyc. Spojrzenie w dół na matówkę kominka z odwróconym kwadratem 6×6 naturalnie zwalnia oddech przed każdym naciśnięciem spustu.",
        mood = "Spójrz w dół na matówkę, a zgiełk sam cofnie się o pół kroku.",
    ),
    FortuneEntry(
        title = "Hasselblad XPan",
        subtitle = "Hasselblad · Panoramiczny dalmierz 24×65 mm",
        story = "Wspólne dzieło Hasselblada i Fujifilm. Jednym pokrętłem przełącza się między klasyczną klatką 24×36 mm a szerokim kadrem 24×65 mm nawet w środku tej samej rolki filmu. Zamiast przycinać górę i dół obrazu, realnie otwiera horyzont z obiektywem 45 mm f/4 bez zniekształceń ultraszerokiego kąta.",
        mood = "Horyzont i skrzyżowanie o zmierzchu same opowiedzą historię.",
    ),
    FortuneEntry(
        title = "Hasselblad 907X & CFV 100C",
        subtitle = "Hasselblad · Modułowy korpus ze ścianką cyfrową",
        story = "Nowoczesna ścianka cyfrowa 100 MP z autofokusem fazowym, stabilizacją i dyskiem 1 TB połączona z modułową tradycją serii 500 z 1948 roku. Ściankę CFV 100C można odpiąć i założyć także na klasyczne korpusy 500C/M lub SWC, a odchylany ekran ułatwia swobodną rozmowę z fotografowaną osobą.",
        mood = "Konstrukcja łącząca siedem dekad, by spojrzenie pozostało równe.",
    ),
    FortuneEntry(
        title = "Hasselblad 903SWC",
        subtitle = "Hasselblad · Szerokokątny korpus z Biogonem 38 mm",
        story = "Aby w pełni wykorzystać symetryczny obiektyw Carl Zeiss Biogon 38 mm f/4.5, usunięto komorę lustra, dzięki czemu tylna soczewka znajduje się tuż przy płaszczyźnie filmu. Na klatce 6×6 daje niemal zerową dystorsję beczkowatą, a kadrowanie odbywa się przez celownik optyczny z poziomicą i skalą głębi ostrości.",
        mood = "Nie trzeba patrzeć na punkt ostrości — wystarczy podejść bliżej.",
    ),
    FortuneEntry(
        title = "Ricoh GR1v",
        subtitle = "Ricoh · Kieszonkowy aparat uliczny 28 mm na film",
        story = "Magnezowy korpus grubości paczki papierosów kryje ostry od pełnego otworu obiektyw 28 mm f/2.8 z subtelną winietą. Wersja GR1v z 2001 roku dodała ręczne ustawianie ISO, pewniejszą elektronikę i kultowy tryb Snap ze stałą odległością ostrzenia do błyskawicznej fotografii ulicznej.",
        mood = "Najlepszy aparat to ten, który zawsze mieści się w kieszeni.",
    ),
    FortuneEntry(
        title = "Ricoh GR Digital IV",
        subtitle = "Ricoh · Kompakt z matrycą CCD 1/1,7 cala",
        story = "Zamiast ścigać się na wielkość matrycy, Ricoh połączył 10-megapikselową matrycę CCD ze stabilizacją i hybrydowym autofokusem, tworząc legendarny tryb wysokokontrastowej czerni i bieli. Zamiast wygładzać cienie, zachowuje surowy charakter ziarnistego filmu srebrowego.",
        mood = "Uliczny charakter jak węgiel na papierze fotograficznym.",
    ),
    FortuneEntry(
        title = "Ricoh GR III",
        subtitle = "Ricoh · Kieszonkowy aparat APS-C 28 mm",
        story = "Matryca APS-C 24 MP, 3-osiowa stabilizacja, wbudowany filtr ND i świetny obiektyw 28 mm f/2.8 zamknięte w mniejszym niż wcześniej korpusie do obsługi jedną ręką. Start w 0,8 sekundy i dyskretna matowa obudowa czynią z niego codzienne narzędzie do łapania światła.",
        mood = "Idź swoją drogą i po prostu chowaj światło do kieszeni.",
    ),
    FortuneEntry(
        title = "Ricoh GR IIIx",
        subtitle = "Ricoh · Kieszonkowy aparat APS-C 40 mm",
        story = "Pierwszy raz w historii serii GR klasyczne 28 mm zastąpił ekwiwalent 40 mm f/2.8. Węższy kąt widzenia naturalnie porządkuje kadr i odcina zbędny chaos tła, świetnie sprawdzając się w półzbliżeniach, detalach i spokojnych scenach ulicznych.",
        mood = "Ani za blisko, ani za daleko — dokładnie jedno uważne spojrzenie.",
    ),
    FortuneEntry(
        title = "Ricoh GR21",
        subtitle = "Ricoh · Ultraszerokokątny kompakt 21 mm na film",
        story = "Obiektyw 21 mm f/3.5 zamknięty w składanym kieszonkowym aparacie ważącym nieco ponad dwieście gramów. Ogromna głębia ostrości pozwala fotografować z bliska w tłumie i między wysokimi budynkami z ogromną dynamiką pierwszego planu.",
        mood = "Najmniejsze ciało, najszersze spojrzenie na scenę.",
    ),
    FortuneEntry(
        title = "OPPO Find X",
        subtitle = "Find · Wysuwany peryskop i pełny ekran bez wycięć",
        story = "W 2018 roku, gdy rynek zdominowały wcięcia w ekranie, Find X ukrył oba aparaty i czujniki 3D w cicho wysuwanym mechanizmie peryskopowym. Na co dzień pozostawał czystą taflą ekranu i gładkiego szkła bez wystających wysp.",
        mood = "Wszystko, co zbędne, znika, dopóki nie jest potrzebne.",
    ),
    FortuneEntry(
        title = "OPPO Find X2 Pro",
        subtitle = "Find · Dopracowane trzy aparaty i ekran 120 Hz",
        story = "Zamiast efektownych sztuczek postawił na solidne fundamenty: ekran 120 Hz QHD+ 10-bit oraz równy zestaw trzech użytecznych ogniskowych z matrycą IMX689, szerokim kątem IMX586 i peryskopem 5×.",
        mood = "Bez zbędnych ozdobników — każdy obiektyw i każda klatka robią swoje.",
    ),
    FortuneEntry(
        title = "OPPO Find X3",
        subtitle = "Find · Jednolita szklana wyspa i mikroskop",
        story = "Formowana na gorąco jednolita tafla szkła płynnie unosi się wokół wyspy aparatów. Dwie równorzędne matryce IMX766 w głównym i ultraszerokim kącie uzupełnił obiektyw mikroskopowy o powiększeniu 60×.",
        mood = "Zbliż wzrok na kilka milimetrów, a codzienność zmieni się w nowy świat.",
    ),
    FortuneEntry(
        title = "OPPO Find X5 Pro",
        subtitle = "Find · Początek współpracy z Hasselbladem",
        story = "Pierwszy model OPPO z kalibracją barwną Hasselblad Natural Colour Solution i układem MariSilicon X. Ceramiczna obudowa skrywała podwójny zestaw IMX766 stawiający na spokojniejszy, mniej przeostrzony obraz.",
        mood = "Wieczór, w którym fotografia mobilna nauczyła się umiaru.",
    ),
    FortuneEntry(
        title = "OPPO Find X6 Pro",
        subtitle = "Find · Trzy główne matryce bez słabszych ogniskowych",
        story = "Obok 1-calowego aparatu głównego umieścił duże matryce IMX890 1/1,56 cala zarówno w ultraszerokim kącie, jak i w peryskopowym teleobiektywie 3×, dzięki czemu teleobiektyw wreszcie pewnie radził sobie po zmroku.",
        mood = "O zmierzchu wreszcie można bez wahania sięgnąć po teleobiektyw.",
    ),
    FortuneEntry(
        title = "OPPO Find X7 Ultra",
        subtitle = "Find · Podwójny peryskop i cztery główne aparaty",
        story = "Pierwszy układ dwóch peryskopowych teleobiektywów (3× i 6×) obok 1-calowej matrycy LYT-900, zachowujący spójną barwę i tonalność na wszystkich ogniskowych.",
        mood = "Blisko i daleko opowiedziane jednym językiem — zostaje tylko kadr.",
    ),
    FortuneEntry(
        title = "OPPO Find X8 Ultra",
        subtitle = "Find · Wielostrefowy czujnik barw i nocny portret",
        story = "Wprowadził dedykowany czujnik temperatury barwowej rozdzielający światło otoczenia od odcienia skóry pod neonami i latarniami, w smuklejszej obudowie z płaskim ekranem i fizycznym przyciskiem spustu.",
        mood = "Nawet w gąszczu nocnych świateł skóra pozostaje czysta.",
    ),
    FortuneEntry(
        title = "OPPO Find X9 Ultra",
        subtitle = "Find · Podwójne 200 MP i peryskop 10×",
        story = "Zakres ogniskowych od 14 mm do 230 mm z dwiema matrycami 200 MP i optycznym teleobiektywem 10× w jednej smukłej obudowie ze spójną kolorystyką Hasselblada i trybem XPAN.",
        mood = "Od detalu tuż przed oczami po dziesięciokrotne oddalenie w jednej kieszeni.",
    ),
    FortuneEntry(
        title = "OPPO Find X10 Pro Max",
        subtitle = "Find · Trzy matryce 200 MP w całym zakresie ogniskowych",
        story = "Główny, ultraszerokokątny i peryskopowy aparat otrzymały równorzędne duże matryce 200 MP, znosząc różnicę szczegółowości przy zmianie ogniskowej i oferując spójny zapis wideo 8K LOG.",
        mood = "Trzy obiektywy na jednej linii startu — zmiana ogniskowej nie zmienia charakteru.",
    ),
    FortuneEntry(
        title = "OPPO Find X10 Ultra",
        subtitle = "Find · Ambitny prototyp, który pozostał legendą",
        story = "Projekt testowany na etapie prototypu z matrycą LOFIC 200 MP i podwójnym peryskopem z natywnym 10×, zatrzymany przed premierą z powodu zmian rynkowych. Część jego rozwiązań trafiła później do kolejnych modeli.",
        mood = "Niektóre pomysły wyprzedzają swój czas, zanim trafią do produkcji.",
    ),
    FortuneEntry(
        title = "Kodak Portra 400",
        subtitle = "Kodak · Miękki odcień skóry i światło dzienne",
        story = "Klasyk profesjonalnych negatywów. Zamiast krzykliwego nasycenia daje ogromną tolerancję w światłach i ciepłą, naturalną skórę nawet przy mocnym świetle pod słońce.",
        mood = "Zostaw słońce i portret w najbardziej wyrozumiałych rękach.",
    ),
    FortuneEntry(
        title = "Kodak Ektar 100",
        subtitle = "Kodak · Nasycenie slajdu na negatywie",
        story = "Niezwykle drobne ziarno, głębokie czerwienie i żółcie oraz zwarty kontrast sprawiają, że architektura, drogi i słoneczne krajobrazy nabierają czystej gęstości.",
        mood = "Im więcej słońca, tym świeższe i czystsze barwy.",
    ),
    FortuneEntry(
        title = "Kodak Gold 200",
        subtitle = "Kodak · Złote popołudnie lat dziewięćdziesiątych",
        story = "Obecny w niemal każdym rodzinnym albumie. Naturalnie dodaje miodowo-bursztynowego ciepła światłom, zamieniając zwykłe popołudnie w nostalgiczne wspomnienie.",
        mood = "Jedno kliknięcie i znów jest czwarta trzydzieści w drodze do domu.",
    ),
    FortuneEntry(
        title = "Kodak UltraMax 400",
        subtitle = "Kodak · Żywy negatyw uliczny ISO 400",
        story = "Stworzony do pochmurnych dni, wnętrz i zmierzchu. Wyraźniejsze ziarno i żywe błękity oraz żółcie pomagają złapać spontaniczne chwile bez czekania na idealne słońce.",
        mood = "Nie czekaj na pogodę — weź aparat i wyjdź z domu.",
    ),
    FortuneEntry(
        title = "Kodak Kodacolor 100",
        subtitle = "Kodak · Uczciwa barwa codzienności",
        story = "Jeden z fundamentów popularnej fotografii barwnej. Spokojne, wierne przejścia tonalne bez przesady świetnie oddają zwykłe miejsca i codzienny rytm dnia.",
        mood = "Bez upiększeń — dzień ma dokładnie taki kolor, jaki miał naprawdę.",
    ),
    FortuneEntry(
        title = "Fujifilm PRO 400H",
        subtitle = "Fujifilm · Powietrzny cyjan czwartej warstwy",
        story = "Ceniony film ślubny i portretowy. Czwarta warstwa uczulona na cyjan utrzymuje czystą skórę w mieszanym świetle i otula cienie oraz zieleń delikatnym chłodem.",
        mood = "Lekki zapach zieleni w powietrzu i miękkie, jasne światła.",
    ),
    FortuneEntry(
        title = "Fujifilm PRO 160NS",
        subtitle = "Fujifilm · Powściągliwy portret w chłodnym tonie",
        story = "Drobniutkie ziarno, spokojny kontrast i czysta, jasna cera bez nadmiaru nasycenia sprawiają, że uwaga od razu skupia się na fotografowanej osobie.",
        mood = "Im spokojniejszy kolor, tym lepiej znosi próbę czasu.",
    ),
    FortuneEntry(
        title = "Fujifilm Superia 200",
        subtitle = "Fujifilm · Letnia lekkość i świeże barwy",
        story = "Dla wielu pierwszy film Fujifilm. Rześkie światła i lekko chłodne cienie nadają codziennym spacerom lekki, młodzieńczy rytm.",
        mood = "Jak pierwszy chłodny łyk lemoniady w upalne popołudnie.",
    ),
    FortuneEntry(
        title = "Fujifilm Superia X-TRA 400",
        subtitle = "Fujifilm · Uniwersalny film na cień i neony",
        story = "Świetnie łączy chłodną przejrzystość błękitów i zieleni z wystarczającą czułością do wieczornych ulic i pochmurnych dni.",
        mood = "Pochmurny dzień nie gaśnie, a nocne lampy zachowują czystość.",
    ),
    FortuneEntry(
        title = "Fujifilm C200",
        subtitle = "Fujifilm · Przejrzysty klasyk na co dzień",
        story = "Prosty, szczery film o czystych światłach i delikatnie chłodnych cieniach, który w słoneczny dzień odwdzięcza się świeżym, lekkim obrazem.",
        mood = "Prosty i szczery — fotografuje się nim bez żadnej presji.",
    ),
    FortuneEntry(
        title = "Fujifilm Reala 100",
        subtitle = "Fujifilm · Wzorzec czterowarstwowej wierności",
        story = "Pierwszy film małoobrazkowy z czwartą warstwą barwną z 1989 roku. Drobne ziarno i naturalne rozróżnienie zieleni oraz fioletów nawet przy trudnym oświetleniu.",
        mood = "To, co widzi oko, spokojnie zostaje na klatce.",
    ),
    FortuneEntry(
        title = "Fujifilm ETERNA Reala 500D",
        subtitle = "Fujifilm · Kinowa emulsja na światło dzienne",
        story = "Łączy charakter barwny Reali z długą, miękką rozpiętością filmu kinowego zbalansowanego pod światło dzienne.",
        mood = "Zwykłe przejście przez pasy wygląda jak otwarcie filmu.",
    ),
    FortuneEntry(
        title = "Fotonation VERITA 200D",
        subtitle = "Fotonation · Miękki film dzienny o spokojnym tonie",
        story = "Łagodny kontrast i ciepłe brązy w cieniach sprawiają, że popołudniowe światło na skórze i tkaninach układa się wyjątkowo miękko.",
        mood = "Odrobina spokojnego ciepła dodana do zwykłego popołudnia.",
    ),
    FortuneEntry(
        title = "Lomography Color Negative 100",
        subtitle = "Lomo · Żywe barwy jak dawna pocztówka",
        story = "Nie udaje laboratoryjnej neutralności — daje mocne czerwienie, żółcie i błękity pełne życia nad morzem, na jarmarku i w pełnym słońcu.",
        mood = "Świat naprawdę potrafi być tak intensywnie kolorowy.",
    ),
    FortuneEntry(
        title = "Harman Phoenix 200",
        subtitle = "Harman · Współczesny, niepokorny negatyw barwny",
        story = "Opracowany od podstaw nowy film barwny bez warstwy przeciwodblaskowej: mocny kontrast, wyraziste ziarno i ciepła poświata wokół jasnych źródeł.",
        mood = "Film wciąż żyje — powstają zupełnie nowe receptury.",
    ),
    FortuneEntry(
        title = "CineStill 400D",
        subtitle = "CineStill · Dzienny film kinowy z delikatną halacją",
        story = "Szeroka dynamika filmu kinowego i naturalna skóra połączone z subtelną czerwonawą poświatą wokół lamp o zmierzchu.",
        mood = "Od południa aż po pierwsze światła miasta na jednej rolce.",
    ),
    FortuneEntry(
        title = "CineStill 800T",
        subtitle = "CineStill · Czerwona poświata nocnych neonów",
        story = "Film żarowy pozbawiony warstwy remjet zamienia latarnie, światła hamowania i witryny w świetliste aureole na tle chłodnych cieni.",
        mood = "Wyjdź po zmroku i zbierz światła miasta na jednej klatce.",
    ),
    FortuneEntry(
        title = "Kodak Vision3 500T",
        subtitle = "Kodak · Król nocnych zdjęć kinowych",
        story = "Stworzony do światła 3200 K. Zachowuje ogromny zapas w światłach i głębokie cienie w nocy, a w dzień wprowadza chłodny filmowy błękit.",
        mood = "Nawet w głębokiej nocy światła i cienie zostają na swoim miejscu.",
    ),
    FortuneEntry(
        title = "Kodak Vision3 250D",
        subtitle = "Kodak · Kinowa rozpiętość na jasny dzień",
        story = "Zbalansowany pod światło dzienne 5500 K, z drobniejszym ziarnem niż 500T i ogromną dynamiką radzącą sobie z ostrym słońcem.",
        mood = "W pełnym słońcu obraz zachowuje spokój filmu dokumentalnego.",
    ),
    FortuneEntry(
        title = "Fujifilm Eterna 500",
        subtitle = "Fujifilm · Spokojna szarość kina japońskiego",
        story = "Łagodniejsze niż w filmach Kodaka przejścia w cieniach i światłach, lekko chłodna zieleń w ciemnych partiach i naturalna skóra.",
        mood = "Ścisz emocje o pół tonu i pozwól mówić światłu.",
    ),
    FortuneEntry(
        title = "Fujifilm Eterna Vivid 500",
        subtitle = "Fujifilm · Głębszy kontrast i żywsza barwa kinowa",
        story = "Zachowuje kinową płynność Eterny, ale pogłębia czerń i wzmacnia czystość barw w scenach wieczornych i teatralnych.",
        mood = "Kinowa miękkość połączona z odważnym kolorem.",
    ),
    FortuneEntry(
        title = "Kodak Aerocolor IV 2460",
        subtitle = "Kodak · Przejrzystość filmu lotniczego",
        story = "Film bez pomarańczowej maski zaprojektowany do zdjęć z powietrza. Daje drobne ziarno, wysoką ostrość i krystaliczne błękity oraz czerwienie.",
        mood = "Spójrz na miasto z przejrzystością fotografii lotniczej.",
    ),
    FortuneEntry(
        title = "Fujifilm Provia 100F",
        subtitle = "Fujifilm · Neutralny punkt odniesienia wśród slajdów",
        story = "Niezwykle drobne ziarno i wierna, rześka reprodukcja barw sprawiają, że na stole podświetlanym każdy detal wygląda jak żywy.",
        mood = "Gdy zapala się stół podświetlany, wszystko staje się klarowne.",
    ),
    FortuneEntry(
        title = "Fujifilm Velvia 50",
        subtitle = "Fujifilm · Nasycone góry i morza na slajdzie",
        story = "Wymaga precyzyjnego pomiaru światła, ale odwdzięcza się niezwykłą głębią zachodów słońca, lasów i błękitów zmierzchu.",
        mood = "Zostaw ją na dziesięć minut przed wschodem słońca.",
    ),
    FortuneEntry(
        title = "Fujifilm Astia 100F",
        subtitle = "Fujifilm · Jedwabisty slajd portretowy",
        story = "Łagodniejszy kontrast i jeszcze drobniejsze ziarno niż w Provii pozwalają zachować przejrzystość slajdu przy miękkim oddaniu skóry.",
        mood = "Przejrzystość pozytywu z delikatnością negatywu.",
    ),
    FortuneEntry(
        title = "Fujifilm F-64D",
        subtitle = "Fujifilm · Drobnoziarnisty klasyk kina dziennego",
        story = "Niska czułość ISO 64 daje czysty, spokojny rysunek i lekko klasyczną gęstość barw do niespiesznego fotografowania w słońcu.",
        mood = "Ustaw ostrość bez pośpiechu — dobre światło lubi niską czułość.",
    ),
    FortuneEntry(
        title = "Kodak Ektachrome E100",
        subtitle = "Kodak · Chłodna, ostra precyzja współczesnego slajdu",
        story = "Czyste podłoże, drobne ziarno i rześka, lekko chłodna tonacja świetnie podkreślają śnieg, wodę i nowoczesną architekturę.",
        mood = "Jak rześki powiew zimowego powietrza pod czystym niebem.",
    ),
    FortuneEntry(
        title = "Kodak Kodachrome 25",
        subtitle = "Kodak · Legendarna ostrość procesu K-14",
        story = "Historyczny slajd o czułości ISO 25, słynący z wyjątkowej rozdzielczości, trwałości barw i głębokich czerwieni oraz zieleni.",
        mood = "Cud dawnej chemii — każda klatka jak strona z archiwum.",
    ),
    FortuneEntry(
        title = "Kodak Kodachrome 64",
        subtitle = "Kodak · Barwa wielkiego reportażu",
        story = "Gęsta, malarska tonalność z głębokimi cieniami i nasyconymi ciepłymi barwami, która ukształtowała pamięć wizualną XX wieku.",
        mood = "Czas zabiera laboratoria, ale nie spojrzenia zapisane na klatce.",
    ),
    FortuneEntry(
        title = "Kodak Kodachrome 200",
        subtitle = "Kodak · Surowa energia szybkiego slajdu K-14",
        story = "Wyraźniejsze ziarno i mocniejszy charakter stworzone do pochmurnych ulic i dynamicznych scen reporterskich.",
        mood = "Ziarno nie przeszkadza, gdy udaje się złapać właściwy ułamek sekundy.",
    ),
    FortuneEntry(
        title = "Agfachrome RSX II 50",
        subtitle = "Agfa · Chłodna europejska precyzja",
        story = "Drobne ziarno, spokojny kontrast oraz charakterystyczne stalowe szarości, głębokie błękity i ciepłe brązy do kamiennej architektury.",
        mood = "Odrzuć zbędny blask i zostaw spokojną geometrię.",
    ),
    FortuneEntry(
        title = "Agfachrome RSX II 100",
        subtitle = "Agfa · Wyważony slajd kontynentalny",
        story = "Wygodna czułość ISO 100, pewne tony pośrednie i dyskretne ciepło sprawdzają się równie dobrze na ulicy i w portrecie.",
        mood = "Nie krzyczy, a pewnie trzyma konstrukcję całego kadru.",
    ),
    FortuneEntry(
        title = "Agfachrome RSX II 200",
        subtitle = "Agfa · Szybki slajd na zmienną pogodę",
        story = "Nieco wyraźniejsze ziarno i łagodniejszy kontrast wnoszą poetycki chłód w pochmurne dni i światło przy oknie.",
        mood = "Dodatkowa działka czasu, by nawet w chmury sięgnąć po slajd.",
    ),
    FortuneEntry(
        title = "LomoChrome Metropolis",
        subtitle = "Lomo · Wyciszona miejska szarość",
        story = "Mocno obniżone nasycenie i wyrazisty kontrast nadają betonowi i stali chłodny, filmowy ton, z którego wybijają się tylko czerwienie i żółcie.",
        mood = "Wycisz zgiełk barw, a opowieść sama wyjdzie na pierwszy plan.",
    ),
    FortuneEntry(
        title = "LomoChrome Purple",
        subtitle = "Lomo · Fioletowe ogrody inspirowane podczerwienią",
        story = "Zamienia zieleń liści i traw w odcienie od liliowego po głęboki fiolet, starając się zachować naturalność skóry i nieba.",
        mood = "Gdy nie masz ochoty na dosłowne kolory, załóż tę rolkę.",
    ),
    FortuneEntry(
        title = "LomoChrome Turquoise",
        subtitle = "Lomo · Odwrócony świat błękitu i bursztynu",
        story = "Przesuwa ciepłe czerwienie i pomarańcze w stronę kobaltu i turkusu, a błękit nieba zamienia w złoty bursztyn w zwykłym procesie C-41.",
        mood = "Od czasu do czasu warto zamienić ciepłe z zimnym.",
    ),
    FortuneEntry(
        title = "Fujifilm Instax Mini",
        subtitle = "Fujifilm · Natychmiastowa odbitka w dłoni",
        story = "Nie ma negatywu do powielania — każda odbitka jest jedynym egzemplarzem, który wyłania się na oczach w trzy minuty.",
        mood = "Najlepsze zdjęcie to to, które od razu oddajesz drugiej osobie.",
    ),
    FortuneEntry(
        title = "Kodak Tri-X 400",
        subtitle = "Kodak · Srebrowa dusza ulicy i reportażu",
        story = "Od ponad pół wieku współtworzy historię fotografii czarno-białej dzięki wyrazistemu ziarnu, mocnym tonom pośrednim i świetnej podatności na forsowanie.",
        mood = "Im twardsze światło, tym więcej charakteru ma srebro.",
    ),
    FortuneEntry(
        title = "Ilford HP5 Plus",
        subtitle = "Ilford · Wyrozumiała szarość pochmurnego dnia",
        story = "Długa, płynna skala szarości i ogromna tolerancja naświetlania sprawiają, że deszczowe chodniki, kamień i wełniane płaszcze zyskują spokojną głębię.",
        mood = "Na spacer pod chmurami trudno o spokojniejszego towarzysza.",
    ),
    FortuneEntry(
        title = "Kodak Double-X 5222",
        subtitle = "Kodak · Klasyczna czerń i biel wielkiego ekranu",
        story = "Znany z niezliczonych filmów kinowych. Zamiast ostrej czerni i bieli oferuje jedwabistą skalę szarości dla reflektorów, metalu i półcieni na twarzy.",
        mood = "Nie trzeba dialogów — sama skala szarości opowiada scenę.",
    ),
)

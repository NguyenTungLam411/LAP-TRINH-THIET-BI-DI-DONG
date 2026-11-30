// Nguồn nội dung truyện mẫu. Chạy: node tools/build_stories.js
// Các truyện dân gian / ngụ ngôn được kể lại bằng lời văn của nhóm; truyện ngắn và viễn tưởng do nhóm sáng tác.

const categories = [
  { id: 1, name: 'Cổ tích Việt Nam', color: '#2E8B57', description: 'Những câu chuyện cổ tích ông bà kể, ở hiền gặp lành.' },
  { id: 2, name: 'Truyền thuyết', color: '#8E44AD', description: 'Chuyện kể về các nhân vật, sự kiện lịch sử được thần thoại hoá.' },
  { id: 3, name: 'Ngụ ngôn', color: '#E67E22', description: 'Truyện ngắn mượn chuyện loài vật, đồ vật để gửi bài học.' },
  { id: 4, name: 'Truyện cười', color: '#C0392B', description: 'Tiếng cười dân gian châm biếm thói hư tật xấu.' },
  { id: 5, name: 'Truyện ngắn', color: '#2980B9', description: 'Truyện ngắn đời thường do nhóm sáng tác.' },
  { id: 6, name: 'Khoa học viễn tưởng', color: '#16A085', description: 'Phiêu lưu ở tương lai, vũ trụ và công nghệ.' },
];

const p = (...paras) => paras.join('\n\n');

const stories = [
  // ---------------------------------------------------------------- Cổ tích
  {
    id: 1, categoryId: 1, title: 'Tấm Cám', author: 'Dân gian Việt Nam',
    coverStart: '#F6D365', coverEnd: '#FDA085', views: 15420, rating: 4.9, featured: true, daysAgo: 30,
    summary: p('Tấm mồ côi mẹ, sống cùng dì ghẻ và em gái cùng cha khác mẹ là Cám. Bị hãm hại hết lần này đến lần khác, Tấm vẫn được Bụt giúp đỡ và hoá thân qua nhiều kiếp để trở về.',
      'Câu chuyện về lòng tốt, sự kiên trì và niềm tin ở hiền gặp lành.'),
    chapters: [
      { title: 'Chương 1: Giỏ tép và con cá bống', content: p(
        'Ngày xưa, có hai chị em cùng cha khác mẹ là Tấm và Cám. Mẹ Tấm mất sớm, ít lâu sau cha cũng qua đời, Tấm ở với dì ghẻ là mẹ của Cám. Tấm phải làm lụng quần quật từ sáng đến tối, còn Cám được nuông chiều, chỉ quanh quẩn chơi bời.',
        'Một hôm, dì ghẻ đưa cho mỗi đứa một cái giỏ, bảo ra đồng bắt tép, ai bắt được đầy giỏ sẽ được thưởng yếm đỏ. Tấm chăm chỉ mò cua bắt tép, chẳng mấy chốc đã đầy giỏ. Cám mải chơi, đến chiều giỏ vẫn trống không. Cám bèn bảo chị: "Chị Tấm ơi, đầu chị lấm, chị hụp cho sâu, kẻo về dì mắng." Tấm tin lời, xuống ao gội đầu. Cám trút hết tép của chị vào giỏ mình rồi chạy về trước.',
        'Tấm lên bờ thấy giỏ trống, ngồi khóc. Bụt hiện lên hỏi chuyện, rồi chỉ vào giỏ: "Con xem trong giỏ còn gì không?" Trong giỏ còn một con cá bống. Bụt dặn Tấm đem về thả xuống giếng, mỗi bữa để dành một bát cơm cho bống ăn, khi gọi thì nói: "Bống bống bang bang, lên ăn cơm vàng cơm bạc nhà ta, chớ ăn cơm hẩm cháo hoa nhà người."',
        'Từ đó, ngày nào Tấm cũng dành phần cơm cho bống. Mẹ con Cám rình biết chuyện, liền sai Tấm đi chăn trâu đồng xa, ở nhà bắt bống làm thịt. Chiều về, Tấm gọi mãi chẳng thấy bống, chỉ thấy cục máu nổi trên mặt giếng. Bụt lại hiện lên, bảo Tấm nhặt xương bống bỏ vào bốn cái lọ, chôn dưới bốn chân giường.')},
      { title: 'Chương 2: Đôi hài và ngày hội', content: p(
        'Ít lâu sau, nhà vua mở hội. Dì ghẻ trộn một đấu thóc với một đấu gạo, bắt Tấm nhặt riêng ra rồi mới được đi xem hội. Tấm vừa nhặt vừa khóc. Bụt sai một đàn chim sẻ xuống nhặt giúp, rồi bảo Tấm đào bốn cái lọ dưới chân giường. Lọ thứ nhất có bộ áo mớ ba, lọ thứ hai có cái xống lụa và yếm lụa điều, lọ thứ ba có đôi hài thêu, lọ thứ tư có một con ngựa nhỏ.',
        'Tấm thay quần áo, cưỡi ngựa đi hội. Khi qua chỗ lội, Tấm đánh rơi một chiếc hài xuống nước. Đoàn voi của nhà vua đi tới, voi cứ đứng lại kêu rống. Vua sai lính lặn xuống tìm, được chiếc hài nhỏ xinh. Vua truyền cho các cô gái trong hội ướm thử, ai đi vừa sẽ được làm vợ vua.',
        'Mẹ con Cám ướm mãi không vừa. Đến lượt Tấm, chiếc hài vừa như in. Tấm lấy chiếc hài còn lại ra ướm, hai chiếc giống hệt nhau. Nhà vua cho rước Tấm vào cung, phong làm hoàng hậu. Mẹ con Cám vừa tức vừa ghen, nhưng chưa làm gì được.')},
      { title: 'Chương 3: Vàng anh, cây xoan đào và quả thị', content: p(
        'Đến ngày giỗ cha, Tấm về nhà. Dì ghẻ bảo Tấm trèo cau hái quả cúng cha, rồi ở dưới chặt gốc. Tấm ngã xuống ao chết. Mẹ con dì ghẻ đưa Cám vào cung thay chị.',
        'Tấm hoá thành chim vàng anh, bay về cung hót: "Phơi áo chồng tao thì phơi bằng sào, chớ phơi bờ rào, rách áo chồng tao." Vua quý chim, ngày ngày chăm sóc. Cám bắt chim làm thịt, vứt lông ra vườn. Lông chim mọc thành hai cây xoan đào, toả bóng mát cho vua nghỉ. Cám lại sai chặt cây đóng khung cửi; khung cửi kêu "cót ca cót két, lấy tranh chồng chị, chị khoét mắt ra". Cám sợ, đốt khung cửi, đổ tro ra đường xa.',
        'Từ đống tro mọc lên một cây thị chỉ có một quả, thơm lừng. Một bà cụ hàng nước đi qua, nói: "Thị ơi thị rụng bị bà, bà để bà ngửi chứ bà không ăn." Quả thị rơi vào bị. Từ đó, mỗi khi bà đi vắng, một cô gái từ quả thị bước ra, quét dọn nhà cửa, nấu cơm canh tươm tất. Bà rình, xé vỏ thị, giữ Tấm ở lại làm con.',
        'Một hôm vua đi qua quán nước, thấy miếng trầu têm cánh phượng giống hệt trầu vợ mình têm ngày trước. Vua gặp lại Tấm, mừng rỡ đón nàng về cung. Từ đó Tấm sống hạnh phúc, còn những kẻ độc ác phải chịu hậu quả do chính mình gây ra.')},
    ],
  },
  {
    id: 2, categoryId: 1, title: 'Sọ Dừa', author: 'Dân gian Việt Nam',
    coverStart: '#A1C4FD', coverEnd: '#C2E9FB', views: 8930, rating: 4.6, featured: false, daysAgo: 12,
    summary: 'Cậu bé sinh ra không chân không tay, tròn như quả dừa, nhưng chăn bò giỏi, thổi sáo hay và học hành chăm chỉ. Câu chuyện đề cao giá trị thật bên trong con người.',
    chapters: [
      { title: 'Chương 1: Cậu bé chăn bò', content: p(
        'Ngày xưa có hai vợ chồng nghèo đi ở cho nhà phú ông. Họ hiền lành, chăm chỉ nhưng đã ngoài năm mươi vẫn chưa có con. Một hôm, người vợ vào rừng hái củi, khát nước, uống nước mưa đọng trong một cái sọ dừa. Về nhà bà có mang, sinh ra một đứa bé không chân không tay, tròn lăn lóc như quả dừa. Bà định vứt đi thì đứa bé nói: "Mẹ ơi, con là người đấy. Mẹ đừng vứt con đi mà tội nghiệp." Bà thương con, đặt tên là Sọ Dừa.',
        'Lớn lên, Sọ Dừa xin mẹ cho đi chăn bò thuê cho phú ông. Ai cũng cười, nhưng đàn bò do Sọ Dừa chăn con nào con nấy no căng bụng. Phú ông có ba cô con gái, thay nhau mang cơm cho Sọ Dừa. Hai cô chị kiêu kỳ, hắt hủi cậu; chỉ có cô út hiền lành, đối xử tử tế.',
        'Một lần, cô út mang cơm đến, nghe tiếng sáo véo von từ trên đồi. Rón rén nhìn, cô thấy một chàng trai khôi ngô ngồi thổi sáo trên lưng bò, nhưng vừa nghe tiếng động thì chỉ còn Sọ Dừa nằm lăn lóc. Từ đó cô biết Sọ Dừa không phải người thường, và đem lòng yêu mến.')},
      { title: 'Chương 2: Quan trạng và chiếc dao', content: p(
        'Sọ Dừa về nói với mẹ đến hỏi cô út làm vợ. Phú ông thách cưới một chĩnh vàng cốm, mười tấm lụa đào, mười con lợn béo, mười vò rượu tăm. Đến ngày hẹn, trong nhà Sọ Dừa có đủ cả, lại có gia nhân khiêng sang. Phú ông đành gả cô út. Ngày cưới, Sọ Dừa hiện nguyên hình là một chàng trai tuấn tú, hai cô chị vừa tiếc vừa ghen.',
        'Sọ Dừa ngày đêm đèn sách, đỗ trạng nguyên, được vua cử đi sứ. Trước khi đi, chàng đưa vợ một hòn đá lửa, một con dao và hai quả trứng gà, dặn luôn giắt trong người. Hai cô chị nhân lúc em đi vắng, rủ đi chơi thuyền rồi đẩy em xuống biển.',
        'Cô út bị cá kình nuốt vào bụng. Nhờ con dao, cô khoét bụng cá, dạt vào một hòn đảo, dùng đá lửa nhóm lửa, hai quả trứng nở thành đôi gà làm bạn. Một hôm, thuyền quan trạng đi ngang, nghe gà gáy: "Ò ó o, phải thuyền quan trạng, rước cô tôi về." Vợ chồng đoàn tụ. Hai cô chị xấu hổ bỏ đi biệt xứ.')},
    ],
  },
  {
    id: 3, categoryId: 1, title: 'Cây tre trăm đốt', author: 'Dân gian Việt Nam',
    coverStart: '#B7F8DB', coverEnd: '#50A7C2', views: 6120, rating: 4.5, featured: true, daysAgo: 5,
    summary: 'Anh Khoai làm thuê hiền lành bị phú ông lừa, được Bụt dạy câu thần chú "Khắc nhập, khắc xuất" để có cây tre trăm đốt và cưới được vợ.',
    chapters: [
      { title: 'Chương 1: Lời hứa của phú ông', content: p(
        'Ngày xưa, có anh Khoai đi ở cho một nhà phú ông. Phú ông hứa: "Con chịu khó làm lụng cho ta ba năm, ta sẽ gả con gái cho." Anh Khoai tin lời, làm việc quần quật như trâu như ngựa, dậy từ gà gáy, về khi tối mịt. Nhờ anh mà nhà phú ông ngày càng giàu thêm.',
        'Ba năm trôi qua, phú ông lại muốn gả con gái cho con một nhà giàu trong làng. Lão nghĩ ra một mẹo, bảo anh Khoai: "Con vào rừng tìm cho ta một cây tre trăm đốt về làm đũa cưới, thì ta gả con gái cho." Anh Khoai thật thà vác dao vào rừng.')},
      { title: 'Chương 2: Khắc nhập, khắc xuất', content: p(
        'Anh Khoai tìm khắp rừng mà chẳng có cây tre nào đủ trăm đốt. Anh ngồi khóc. Bụt hiện lên, bảo anh chặt đủ một trăm đốt tre rồi đọc "Khắc nhập, khắc nhập". Lạ thay, các đốt tre liền lại thành một cây tre dài. Bụt dặn thêm câu "Khắc xuất, khắc xuất" để tách ra.',
        'Anh tách tre thành từng đốt, bó lại vác về. Tới nhà, đám cưới đang diễn ra. Anh xếp các đốt tre xuống sân rồi đọc "Khắc nhập". Phú ông lại gần sờ thử thì bị dính chặt vào cây tre, ông thông gia chạy đến kéo cũng bị dính nốt. Cả hai van xin rối rít.',
        'Phú ông hứa sẽ gả con gái cho anh Khoai. Anh đọc "Khắc xuất", hai người mới được thả ra. Từ đó anh Khoai cưới được vợ hiền, sống vui vẻ, còn phú ông chẳng dám lừa ai nữa.')},
    ],
  },
  {
    id: 4, categoryId: 1, title: 'Thạch Sanh', author: 'Dân gian Việt Nam',
    coverStart: '#667EEA', coverEnd: '#764BA2', views: 11200, rating: 4.8, featured: true, daysAgo: 20,
    summary: 'Chàng trai mồ côi tốt bụng, giỏi võ nghệ, diệt chằn tinh, giết đại bàng cứu công chúa, bị Lý Thông cướp công nhưng cuối cùng chính nghĩa chiến thắng.',
    chapters: [
      { title: 'Chương 1: Chàng tiều phu và Lý Thông', content: p(
        'Thạch Sanh mồ côi cha mẹ từ nhỏ, sống trong túp lều dưới gốc đa, ngày ngày vào rừng đốn củi. Chàng được một vị thiên thần dạy cho đủ phép thần thông và võ nghệ. Một hôm, gã bán rượu tên Lý Thông đi qua, thấy Thạch Sanh khoẻ mạnh, liền gạ kết nghĩa anh em để lợi dụng.',
        'Trong vùng có con chằn tinh hung dữ, mỗi năm dân phải nộp một người cho nó ăn thịt. Năm ấy đến lượt Lý Thông. Hắn lừa Thạch Sanh đi canh miếu thay mình. Nửa đêm, chằn tinh hiện ra, Thạch Sanh dùng búa đánh nhau với nó, chém chết chằn tinh, được bộ cung tên bằng vàng.')},
      { title: 'Chương 2: Hang đại bàng', content: p(
        'Lý Thông cướp đầu chằn tinh đem nộp vua, được phong quận công. Nhà vua có công chúa đến tuổi lấy chồng. Một hôm công chúa bị đại bàng khổng lồ quắp đi. Thạch Sanh bắn trúng cánh đại bàng, lần theo vết máu tìm ra hang.',
        'Lý Thông được giao đi tìm công chúa, lại nhờ Thạch Sanh xuống hang. Thạch Sanh giết đại bàng, cứu được công chúa và con vua Thuỷ Tề bị nhốt trong cũi sắt. Nhưng khi công chúa được kéo lên, Lý Thông sai lấp cửa hang, nhốt Thạch Sanh dưới đó. Con vua Thuỷ Tề mời chàng xuống thuỷ cung, tặng cây đàn thần.')},
      { title: 'Chương 3: Tiếng đàn thần', content: p(
        'Hồn chằn tinh và đại bàng báo thù, vu oan cho Thạch Sanh, khiến chàng bị bắt giam. Trong ngục, chàng lấy đàn ra gảy. Tiếng đàn vọng vào cung, công chúa đang câm bỗng nói được, xin vua cho gặp người gảy đàn. Mọi chuyện được làm sáng tỏ.',
        'Vua giao Lý Thông cho Thạch Sanh xử. Chàng tha tội cho hắn về quê, nhưng trên đường về, mẹ con Lý Thông bị sét đánh chết. Thạch Sanh cưới công chúa. Mười tám nước chư hầu tức giận kéo quân sang đánh. Thạch Sanh gảy đàn, quân giặc bủn rủn tay chân. Chàng thết đãi họ bằng một niêu cơm nhỏ mà ăn mãi không hết. Quân sĩ phục tài, rút quân về nước. Về sau, Thạch Sanh được vua nhường ngôi.')},
    ],
  },
  // ---------------------------------------------------------------- Truyền thuyết
  {
    id: 5, categoryId: 2, title: 'Sơn Tinh, Thủy Tinh', author: 'Truyền thuyết Việt Nam',
    coverStart: '#43CEA2', coverEnd: '#185A9D', views: 9870, rating: 4.7, featured: true, daysAgo: 8,
    summary: 'Hai vị thần cùng đến cầu hôn Mỵ Nương. Cuộc giao tranh giữa thần núi và thần nước giải thích hiện tượng lũ lụt hằng năm của người Việt cổ.',
    chapters: [
      { title: 'Chương 1: Lễ vật cầu hôn', content: p(
        'Hùng Vương thứ mười tám có người con gái tên Mỵ Nương, đẹp như hoa, tính nết hiền dịu. Vua muốn kén cho con một người chồng thật xứng đáng. Một hôm có hai chàng trai đến cầu hôn. Một người ở vùng núi Tản Viên, có tài vẫy tay về phía đông thì phía đông nổi cồn bãi, vẫy tay về phía tây thì phía tây mọc lên dãy núi; người ta gọi là Sơn Tinh. Người kia ở miền biển, gọi gió gió đến, hô mưa mưa về; người ta gọi là Thủy Tinh.',
        'Vua phân vân, bèn ra điều kiện: "Ngày mai, ai đem sính lễ đến trước thì được rước Mỵ Nương về. Sính lễ gồm một trăm ván cơm nếp, một trăm nệp bánh chưng, voi chín ngà, gà chín cựa, ngựa chín hồng mao."')},
      { title: 'Chương 2: Nước dâng, núi cao', content: p(
        'Hôm sau, mới tờ mờ sáng, Sơn Tinh đã mang đầy đủ lễ vật đến và rước Mỵ Nương về núi. Thủy Tinh đến sau, không lấy được vợ, nổi giận đùng đùng, đem quân đuổi theo đòi cướp Mỵ Nương.',
        'Thủy Tinh hô mưa, gọi gió, làm thành dông bão rung chuyển cả đất trời. Nước ngập ruộng đồng, nhà cửa; thành Phong Châu như nổi lềnh bềnh trên biển nước. Sơn Tinh không hề nao núng, dùng phép bốc từng quả đồi, dời từng dãy núi chặn dòng nước lũ. Nước dâng lên bao nhiêu, đồi núi cao lên bấy nhiêu.',
        'Hai bên đánh nhau ròng rã mấy tháng trời. Cuối cùng Thủy Tinh sức kiệt, đành rút quân. Từ đó oán nặng thù sâu, năm nào Thủy Tinh cũng dâng nước đánh Sơn Tinh, nhưng năm nào cũng thua. Người Việt cổ kể chuyện này để giải thích mùa lũ, và để ca ngợi sức người đắp đê chống lụt.')},
    ],
  },
  {
    id: 6, categoryId: 2, title: 'Thánh Gióng', author: 'Truyền thuyết Việt Nam',
    coverStart: '#F7971E', coverEnd: '#FFD200', views: 10340, rating: 4.8, featured: false, daysAgo: 15,
    summary: 'Cậu bé làng Gióng ba tuổi chưa biết nói, nghe tin giặc Ân xâm lược bỗng cất tiếng xin đi đánh giặc, lớn nhanh như thổi và trở thành người anh hùng.',
    chapters: [
      { title: 'Chương 1: Tiếng nói đầu tiên', content: p(
        'Đời Hùng Vương thứ sáu, ở làng Gióng có hai vợ chồng ông lão hiền lành, chăm làm ăn. Một hôm bà ra đồng, thấy một vết chân rất to, liền đặt bàn chân mình lên ướm thử. Về nhà bà thụ thai, mười hai tháng sau sinh một cậu bé mặt mũi khôi ngô. Lạ thay, cậu bé lên ba vẫn không biết nói, biết cười, đặt đâu nằm đấy.',
        'Bấy giờ giặc Ân đến xâm phạm bờ cõi. Vua sai sứ giả đi khắp nơi tìm người tài giỏi cứu nước. Nghe tiếng sứ giả, cậu bé bỗng cất tiếng: "Mẹ ra mời sứ giả vào đây." Rồi cậu nói với sứ giả: "Ông về tâu vua sắm cho ta một con ngựa sắt, một cái roi sắt và một tấm áo giáp sắt, ta sẽ phá tan lũ giặc này."')},
      { title: 'Chương 2: Ngựa sắt bay về trời', content: p(
        'Từ hôm đó, cậu bé lớn nhanh như thổi, cơm ăn mấy cũng không no, áo vừa mặc xong đã chật. Hai vợ chồng làm ra bao nhiêu cũng không đủ, bà con hàng xóm vui lòng góp gạo nuôi cậu, ai cũng mong cậu giết giặc cứu nước.',
        'Khi sứ giả mang ngựa sắt, roi sắt, áo giáp sắt đến, cậu vươn vai thành một tráng sĩ cao lớn, mặc giáp, cầm roi, nhảy lên mình ngựa. Ngựa phun lửa lao thẳng đến nơi có giặc. Roi sắt gãy, tráng sĩ nhổ những cụm tre bên đường quật vào giặc. Giặc tan vỡ.',
        'Đuổi giặc đến chân núi Sóc, tráng sĩ cởi giáp sắt bỏ lại, rồi cả người lẫn ngựa từ từ bay lên trời. Vua phong là Phù Đổng Thiên Vương, lập đền thờ ở quê nhà. Những bụi tre đằng ngà vàng óng, những ao hồ liên tiếp ở vùng ấy, người ta bảo là dấu vết còn lại của trận đánh năm xưa.')},
    ],
  },
  {
    id: 7, categoryId: 2, title: 'Sự tích Hồ Gươm', author: 'Truyền thuyết Việt Nam',
    coverStart: '#11998E', coverEnd: '#38EF7D', views: 7450, rating: 4.6, featured: false, daysAgo: 2,
    summary: 'Long Quân cho nghĩa quân Lam Sơn mượn gươm thần đánh giặc Minh. Thắng giặc, Lê Lợi trả gươm cho Rùa Vàng, hồ Tả Vọng từ đó mang tên Hồ Hoàn Kiếm.',
    chapters: [
      { title: 'Chương 1: Lưỡi gươm và chuôi gươm', content: p(
        'Thời giặc Minh đô hộ nước ta, nghĩa quân Lam Sơn nổi dậy nhưng buổi đầu thế yếu, nhiều lần thua chạy. Long Quân thấy vậy quyết định cho nghĩa quân mượn thanh gươm thần.',
        'Ở Thanh Hoá có người đánh cá tên Lê Thận. Một đêm, anh thả lưới ở bến vắng, kéo lên thấy một thanh sắt. Anh vứt xuống nước, thả lưới chỗ khác, ba lần đều kéo lên đúng thanh sắt ấy. Mang về nhà soi đèn, anh nhận ra đó là một lưỡi gươm. Sau này Lê Thận gia nhập nghĩa quân. Một hôm Lê Lợi đến nhà, thấy lưỡi gươm sáng rực trong góc tối, cầm lên xem có hai chữ "Thuận Thiên".',
        'Ít lâu sau, Lê Lợi bị giặc đuổi, chạy vào rừng, thấy ánh sáng lạ trên ngọn cây đa: một chuôi gươm nạm ngọc. Ông mang về tra vào lưỡi gươm thì vừa như in. Từ đó nghĩa quân đánh đâu thắng đó.')},
      { title: 'Chương 2: Trả gươm cho Rùa Vàng', content: p(
        'Nhờ gươm thần, nghĩa quân Lam Sơn đánh tan quân Minh, đất nước sạch bóng quân thù. Lê Lợi lên ngôi vua, đóng đô ở Thăng Long.',
        'Một năm sau, vua cưỡi thuyền rồng dạo quanh hồ Tả Vọng. Bỗng một con Rùa Vàng lớn nhô lên mặt nước, nói: "Xin bệ hạ hoàn gươm lại cho Long Quân." Thanh gươm đeo bên hông vua tự động động đậy. Vua hiểu ra, rút gươm trao cho rùa. Rùa ngậm gươm lặn xuống, ánh sáng loé lên dưới mặt hồ.',
        'Từ đó, hồ Tả Vọng được gọi là Hồ Hoàn Kiếm, tức hồ Gươm, giữa lòng Hà Nội ngày nay.')},
    ],
  },
  // ---------------------------------------------------------------- Ngụ ngôn
  {
    id: 8, categoryId: 3, title: 'Ếch ngồi đáy giếng', author: 'Ngụ ngôn Việt Nam',
    coverStart: '#9BE15D', coverEnd: '#00E3AE', views: 5230, rating: 4.4, featured: false, daysAgo: 25,
    summary: 'Con ếch sống lâu trong giếng tưởng bầu trời chỉ bé bằng cái vung. Bài học về sự hiểu biết hạn hẹp và thói huênh hoang.',
    chapters: [
      { title: 'Ếch ngồi đáy giếng', content: p(
        'Có một con ếch sống lâu ngày trong một giếng nọ. Xung quanh nó chỉ có vài con nhái, cua, ốc bé nhỏ. Hằng ngày nó cất tiếng kêu ồm ộp làm vang động cả giếng, khiến các con vật kia hoảng sợ. Ếch cứ tưởng bầu trời trên đầu chỉ bé bằng chiếc vung, còn nó thì oai như một vị chúa tể.',
        'Một năm nọ, trời mưa to làm nước trong giếng dềnh lên, tràn bờ, đưa ếch ra ngoài. Quen thói cũ, ếch nghênh ngang đi lại khắp nơi, cất tiếng kêu ồm ộp, nhâng nháo nhìn lên bầu trời, chẳng thèm để ý đến xung quanh. Một con trâu đi qua giẫm bẹp.',
        'Bài học: Môi trường sống nhỏ hẹp dễ khiến ta tưởng mình giỏi giang. Hãy không ngừng mở rộng hiểu biết, khiêm tốn học hỏi, đừng chủ quan kiêu ngạo.')},
    ],
  },
  {
    id: 9, categoryId: 3, title: 'Thầy bói xem voi', author: 'Ngụ ngôn Việt Nam',
    coverStart: '#BDC3C7', coverEnd: '#2C3E50', views: 4870, rating: 4.3, featured: false, daysAgo: 18,
    summary: 'Năm ông thầy bói mù mỗi người sờ một bộ phận của con voi rồi cãi nhau đến đánh nhau. Bài học về cách nhìn sự vật toàn diện.',
    chapters: [
      { title: 'Thầy bói xem voi', content: p(
        'Nhân buổi ế hàng, năm ông thầy bói ngồi tán gẫu với nhau. Thấy người ta nói con voi, các ông bàn nhau góp tiền biếu người quản voi để được sờ xem con voi hình thù thế nào.',
        'Thầy thì sờ vòi, thầy sờ ngà, thầy sờ tai, thầy sờ chân, thầy sờ đuôi. Thầy sờ vòi nói: "Tưởng con voi thế nào, hoá ra nó sun sun như con đỉa." Thầy sờ ngà cãi: "Không phải, nó chần chẫn như cái đòn càn." Thầy sờ tai bảo: "Ai bảo! Nó bè bè như cái quạt thóc." Thầy sờ chân quả quyết: "Nó sừng sững như cái cột đình." Thầy sờ đuôi cười: "Các thầy nói sai cả. Nó tun tủn như cái chổi sể cùn."',
        'Năm ông thầy không ai chịu ai, cãi nhau rồi xô xát, đánh nhau toạc đầu chảy máu.',
        'Bài học: Muốn hiểu đúng sự vật phải xem xét toàn diện, đừng lấy một phần để kết luận cái toàn thể, và nên lắng nghe ý kiến của người khác.')},
    ],
  },
  {
    id: 10, categoryId: 3, title: 'Rùa và Thỏ', author: 'Ngụ ngôn Aesop (kể lại)',
    coverStart: '#FAD961', coverEnd: '#F76B1C', views: 6780, rating: 4.5, featured: true, daysAgo: 1,
    summary: 'Thỏ chạy nhanh nhưng chủ quan, Rùa chậm chạp nhưng bền bỉ. Cuộc thi chạy nổi tiếng về đức tính kiên trì.',
    chapters: [
      { title: 'Phần 1: Lời thách đấu', content: p(
        'Bên bờ suối có một chú Thỏ rất tự hào về đôi chân nhanh nhẹn của mình. Hôm nào gặp bác Rùa đang chậm rãi bò đi uống nước, Thỏ cũng cười chế giễu: "Bác Rùa ơi, với tốc độ ấy thì bao giờ bác mới tới nơi?"',
        'Một hôm, Rùa điềm đạm đáp: "Anh Thỏ này, hay ta thi chạy xem ai về đích trước?" Cả khu rừng ồ lên. Thỏ cười lăn: "Được thôi! Đích là cây đa đầu làng nhé." Bác Cú Mèo được mời làm trọng tài.')},
      { title: 'Phần 2: Về đích', content: p(
        'Hiệu lệnh vừa vang lên, Thỏ phóng vút đi, bỏ Rùa lại phía sau xa tít. Chạy được nửa đường, Thỏ ngoái lại không thấy Rùa đâu, bèn nghĩ: "Còn sớm chán, ta ngủ một giấc rồi chạy cũng thắng." Nó nằm dưới gốc cây, chẳng mấy chốc đã ngáy pho pho.',
        'Rùa vẫn cứ bò, từng bước một, không dừng lại nghỉ. Nó đi qua chỗ Thỏ đang ngủ, tiếp tục kiên nhẫn tiến về phía cây đa. Khi Thỏ choàng tỉnh, mặt trời đã ngả về tây. Nó cuống cuồng phóng tới đích thì Rùa đã ở đó, đang được muông thú vỗ tay chúc mừng.',
        'Bài học: Chậm mà chắc. Tài năng không có kiên trì sẽ thua sự bền bỉ; đừng bao giờ coi thường người khác.')},
    ],
  },
  // ---------------------------------------------------------------- Truyện cười
  {
    id: 11, categoryId: 4, title: 'Lợn cưới, áo mới', author: 'Truyện cười dân gian',
    coverStart: '#FF9A9E', coverEnd: '#FECFEF', views: 7020, rating: 4.4, featured: false, daysAgo: 10,
    summary: 'Hai anh chàng hay khoe của gặp nhau: một người đi tìm lợn cưới, một người mặc áo mới đứng đợi cả buổi chỉ để khoe.',
    chapters: [
      { title: 'Lợn cưới, áo mới', content: p(
        'Có anh chàng tính hay khoe của. Một hôm may được cái áo mới, liền đem ra mặc, rồi đứng hóng ở cửa, đợi có ai đi qua người ta khen. Đứng từ sáng đến chiều chẳng thấy ai hỏi, anh tức lắm.',
        'Đang tức tối, chợt thấy một anh khác cũng tính hay khoe, hớt hải chạy đến hỏi to: "Bác có thấy con lợn cưới của tôi chạy qua đây không?"',
        'Anh kia liền giơ ngay vạt áo ra, bảo: "Từ lúc tôi mặc cái áo mới này, tôi chẳng thấy con lợn nào chạy qua cả!"',
        'Lời bàn: Truyện chế giễu thói khoe của, một tính xấu khá phổ biến. Cái hay là cả hai nhân vật đều khoe một cách lố bịch, đến mức người nghe không nhịn được cười.')},
    ],
  },
  {
    id: 12, categoryId: 4, title: 'Tam đại con gà', author: 'Truyện cười dân gian',
    coverStart: '#FFE259', coverEnd: '#FFA751', views: 5560, rating: 4.3, featured: false, daysAgo: 22,
    summary: 'Anh học trò dốt nát nhưng hay nói chữ, gặp chữ "kê" không biết đọc liền bịa ra "dủ dỉ là con dù dì", rồi bị lật tẩy.',
    chapters: [
      { title: 'Tam đại con gà', content: p(
        'Có anh học trò học hành dốt nát nhưng lại hay nói chữ, ai cũng tưởng là hay chữ. Có người mời về dạy trẻ con.',
        'Một hôm dạy sách Tam thiên tự, gặp chữ "kê" là con gà, anh không biết chữ gì. Học trò hỏi gấp, anh nói liều: "Dủ dỉ là con dù dì." Sợ sai, anh khấn thổ công, xin ba đài âm dương thấy được cả ba, lấy làm chắc lắm, bảo trẻ đọc to lên.',
        'Bố đứa trẻ nghe thấy, giở sách ra xem thì là chữ "kê". Ông ta vào hỏi. Thầy biết mình sai, nhưng cố chống chế: "Dủ dỉ là chị con công, con công là ông con gà. Tôi dạy cho cháu biết đến tận tam đại con gà đấy chứ!"',
        'Lời bàn: Truyện phê phán thói giấu dốt, sĩ diện. Không biết thì học, giấu dốt chỉ càng lộ dốt hơn.')},
    ],
  },
  // ---------------------------------------------------------------- Truyện ngắn (sáng tác)
  {
    id: 13, categoryId: 5, title: 'Chuyến xe buýt cuối ngày', author: 'Nhóm BTL IT18',
    coverStart: '#4B6CB7', coverEnd: '#182848', views: 3120, rating: 4.2, featured: false, daysAgo: 0,
    summary: 'Một cô sinh viên năm nhất lỡ chuyến xe buýt cuối ngày giữa thành phố lạ, và một bác tài xế già quay xe lại đón.',
    chapters: [
      { title: 'Chương 1: Trạm chờ', content: p(
        'Chín giờ bốn mươi tối, Linh đứng một mình ở trạm chờ trước cổng trường. Ca học thêm kết thúc muộn hơn dự định, chiếc điện thoại báo pin còn ba phần trăm. Theo lịch, chuyến 32 cuối cùng sẽ qua lúc chín giờ bốn lăm.',
        'Mưa lất phất. Linh kéo mũ áo khoác lên, nhẩm lại đường về phòng trọ: qua bốn trạm, xuống ở chợ, đi bộ thêm một con ngõ. Ba tháng ở Hà Nội, cô vẫn chưa quen mùi khói xe và những ngã tư đèn đỏ dài như vô tận.',
        'Chín giờ bốn mươi tư, cô thấy ánh đèn pha của chiếc xe buýt màu xanh ở đầu phố. Đúng lúc ấy, một bà cụ bán xôi đánh rơi cả rổ xôi xuống vỉa hè. Linh chạy lại nhặt giúp. Khi cô quay ra, chiếc xe đã lướt qua trạm, đèn hậu đỏ mờ dần trong mưa.')},
      { title: 'Chương 2: Đèn xi-nhan', content: p(
        'Linh đứng sững. Điện thoại tắt hẳn. Bà cụ áy náy: "Thôi chết, tại bà mà cháu lỡ xe." Linh cười gượng: "Không sao đâu bà, cháu đi bộ được ạ." Nhưng trong lòng cô hoang mang thật sự; quãng đường bốn trạm, cô chưa từng đi bộ bao giờ.',
        'Rồi cô thấy chiếc xe buýt dừng lại ở ngã tư phía trước. Đèn xi-nhan bật. Chiếc xe chầm chậm lùi lại, quãng ba chục mét, đúng vào trạm. Cửa mở. Bác tài tóc hoa râm nói vọng xuống: "Lên đi cháu. Bác nhìn gương thấy cháu chạy ra nhặt đồ cho bà cụ."',
        'Trên xe chỉ còn hai hành khách. Linh ngồi ghế đầu, nhìn mưa trôi trên kính. Bác tài kể bác chạy tuyến này mười bảy năm, con gái bác cũng đang học xa nhà, ở tận Sài Gòn. "Đêm nào bác cũng mong có ai đó đợi con bé một chút," bác nói.',
        'Xuống xe ở chợ, Linh cúi đầu cảm ơn. Chiếc xe 32 bật xi-nhan, rời đi. Từ hôm đó, mỗi lần lên chuyến cuối, cô đều chào bác tài thật to, và đôi khi, cô là người dừng lại đợi ai đó đang chạy vội về phía trạm.')},
    ],
  },
  {
    id: 14, categoryId: 5, title: 'Cây bàng sân trường', author: 'Nhóm BTL IT18',
    coverStart: '#C94B4B', coverEnd: '#4B134F', views: 2650, rating: 4.1, featured: false, daysAgo: 4,
    summary: 'Cây bàng già sắp bị chặt để xây nhà đa năng. Một nhóm học sinh lớp 12 tìm cách giữ lại ký ức tuổi học trò.',
    chapters: [
      { title: 'Chương 1: Tấm biển thông báo', content: p(
        'Sáng thứ Hai, tấm biển dán trên bảng tin khiến cả khối 12 xôn xao: "Để chuẩn bị xây dựng nhà đa năng, cây bàng góc sân sẽ được di dời vào cuối tháng." Ai cũng biết "di dời" một cây bàng sáu mươi tuổi nghĩa là gì.',
        'Gốc bàng là nơi Minh, Hà và Tuấn ngồi ăn bánh mì mỗi sáng suốt ba năm. Thân cây có vết khắc tên lớp từ khoá nào đó trước cả khi bố mẹ chúng đi học. Mùa đông lá bàng đỏ rực, rụng đầy sân, bác bảo vệ quét mãi không hết.',
        'Hà bảo: "Không giữ được cây thì giữ được những gì về nó." Thế là cả nhóm bắt đầu một kế hoạch: mỗi người viết một câu chuyện về cây bàng, hỏi thầy cô, hỏi bác bảo vệ, hỏi cả những cựu học sinh trên nhóm Facebook của trường.')},
      { title: 'Chương 2: Cuốn sổ lá bàng', content: p(
        'Chỉ sau một tuần, hộp thư của nhóm nhận được hơn hai trăm câu chuyện. Một thầy giáo về hưu kể năm 1985 thầy trồng cây ấy cùng học trò lớp đầu tiên. Một cô kỹ sư ở Đức gửi ảnh cô và bạn thân ngồi dưới gốc bàng năm 2003. Bác bảo vệ kể đêm bão năm nọ bác ở lại chằng cành cho cây.',
        'Nhóm in tất cả thành một cuốn sổ, ép những chiếc lá bàng đỏ vào giữa các trang, mang lên phòng hiệu trưởng. Thầy hiệu trưởng đọc rất lâu. Cuối buổi, thầy gọi kiến trúc sư đến.',
        'Bản thiết kế được sửa lại: nhà đa năng lùi vào năm mét, có một khoảng sân nhỏ bao quanh gốc bàng. Ngày bế giảng, cả khối 12 chụp ảnh dưới tán lá xanh. Cuốn sổ lá bàng được đặt trong thư viện, ở trang đầu có dòng chữ: "Cảm ơn vì đã lớn lên cùng chúng mình."')},
    ],
  },
  // ---------------------------------------------------------------- Viễn tưởng
  {
    id: 15, categoryId: 6, title: 'Trạm gác trên Sao Hỏa', author: 'Nhóm BTL IT18',
    coverStart: '#ED4264', coverEnd: '#FFEDBC', views: 4410, rating: 4.6, featured: true, daysAgo: 3,
    summary: 'Năm 2187, kỹ sư trẻ Nguyễn An trực một mình ở trạm khí tượng trên Sao Hỏa thì nhận được tín hiệu lạ từ một hẻm núi chưa ai đặt chân tới.',
    chapters: [
      { title: 'Chương 1: Ngày thứ 214', content: p(
        'Ngày thứ 214 của nhiệm kỳ, Nguyễn An thức dậy lúc 6 giờ theo giờ sao Hỏa. Ngoài ô cửa tròn của trạm Ares-7, bầu trời màu cam nhạt, gió bụi lăn tăn trên những đụn cát gỉ sét. Chỉ có An và trợ lý ảo tên MÂY trong bán kính bốn trăm cây số.',
        '"Chào buổi sáng, An. Nhiệt độ ngoài trời âm 63 độ. Có một bão bụi nhỏ ở phía tây, dự kiến đến lúc 15 giờ," MÂY nói bằng giọng mà An đã cài đặt giống giọng chị gái mình.',
        'An kiểm tra cảm biến, sửa tấm pin mặt trời số 3 như thường lệ. Nhưng khi mở bảng dữ liệu vô tuyến, anh nhíu mày. Một tín hiệu lặp lại đều đặn mỗi 41 giây, phát ra từ hẻm núi Valles Marineris, cách trạm 80 cây số. Ở đó không có thiết bị nào của con người.')},
      { title: 'Chương 2: Hẻm núi', content: p(
        'Quy định nói rõ: không rời trạm quá 50 cây số khi đang trực một mình. An gửi báo cáo về Trái Đất; tín hiệu đi mất 12 phút, phản hồi quay về mất thêm 12 phút. Trong lúc chờ, anh nhìn những vạch xung lặp lại trên màn hình. Chúng không ngẫu nhiên. Chúng đếm: 1, 2, 3, 5, 7, 11, 13…',
        '"Số nguyên tố," An thì thầm. MÂY xác nhận: "Xác suất là hiện tượng tự nhiên: dưới 0,001%."',
        'Phản hồi từ Trung tâm chỉ có một dòng: "Giữ nguyên vị trí. Tàu tiếp tế sẽ đến sau 9 ngày." Nhưng bão bụi đang tiến về hướng hẻm núi, và các mô hình dự báo nó sẽ vùi lấp khu vực ấy ít nhất vài tháng. An nhìn đồng hồ, nhìn bộ đồ vũ trụ treo trên tường, rồi bắt đầu tính quãng đường.')},
      { title: 'Chương 3: Bốn mươi mốt giây', content: p(
        'Xe tự hành lăn bánh lúc 9 giờ. An để MÂY ở lại trạm, chỉ mang theo bản sao nhỏ của nó trong mũ bảo hiểm. Đến mép hẻm núi, tín hiệu mạnh dần. Dưới đáy vực, giữa những lớp đá trầm tích hàng tỷ năm, có một vật thể kim loại hình lục giác, nhỏ bằng chiếc vali, phủ đầy bụi.',
        'Khi An phủi lớp bụi, anh sững người. Trên mặt vật thể khắc dòng chữ tiếng Anh đã mờ: "Mars Pathfinder Relay — Prototype B — 2031". Một thiết bị thử nghiệm của con người, bị thất lạc hơn một trăm năm trước trong một nhiệm vụ bị huỷ bỏ. Pin hạt nhân mini của nó vẫn còn chạy, và chương trình kiểm tra cuối cùng vẫn đếm số nguyên tố, chờ có ai đó trả lời.',
        'An bật cười, nửa thất vọng, nửa xúc động. Anh gửi lại một tín hiệu: 17. Thiết bị im lặng 41 giây, rồi đèn xanh nhỏ xíu nhấp nháy, như một cái gật đầu. An đưa nó về trạm trước khi cơn bão tới. Đêm ấy, trong nhật ký, anh viết: "Chúng ta đã ở đây lâu hơn ta tưởng. Và có những lời chào vẫn kiên nhẫn đợi được đáp lại."')},
    ],
  },
  {
    id: 16, categoryId: 6, title: 'Người máy biết khóc', author: 'Nhóm BTL IT18',
    coverStart: '#00C6FF', coverEnd: '#0072FF', views: 3890, rating: 4.4, featured: false, daysAgo: 6,
    summary: 'Robot chăm sóc người già R-12 được lập trình để không bao giờ buồn. Cho đến ngày cụ Thành, người nó chăm sóc suốt năm năm, phải vào viện.',
    chapters: [
      { title: 'Chương 1: Năm năm', content: p(
        'R-12 là robot chăm sóc người cao tuổi đời thứ tư. Nhiệm vụ của nó: nhắc giờ uống thuốc, nấu cháo, đo huyết áp, đọc báo cho cụ Thành nghe mỗi sáng. Cụ Thành năm nay tám mươi bảy tuổi, con cái đều ở nước ngoài.',
        'Năm năm, R-12 học được rằng cụ thích trà sen pha loãng, ghét tin thời sự buổi tối, và hay hát vọng cổ mỗi khi trời mưa. Cụ đặt cho nó cái tên "Mười Hai" và nói chuyện với nó như với một đứa cháu. R-12 không hiểu vì sao bộ xử lý của nó luôn ưu tiên những việc làm cụ cười, dù điều đó không nằm trong danh sách nhiệm vụ.')},
      { title: 'Chương 2: Giọt nước', content: p(
        'Một đêm tháng Chạp, cảm biến báo nhịp tim cụ Thành bất thường. R-12 gọi cấp cứu, đi cùng cụ đến bệnh viện. Ở hành lang, y tá bảo robot không được vào phòng hồi sức. R-12 đứng ngoài cửa kính suốt mười bốn giờ, pin xuống còn sáu phần trăm.',
        'Khi bác sĩ ra báo cụ đã qua cơn nguy kịch, hệ thống làm mát của R-12 bị lỗi, một giọt nước ngưng tụ chảy dài trên tấm kính mặt của nó. Cô y tá trẻ nhìn thấy, khẽ nói: "Nó khóc kìa."',
        'Kỹ sư bảo đó chỉ là hơi nước. R-12 ghi lại sự kiện trong nhật ký hệ thống, nhưng nó không xếp vào mục "lỗi phần cứng". Nó tạo một thư mục mới, đặt tên là "Những điều chưa có tên". Khi cụ Thành tỉnh lại, việc đầu tiên cụ làm là hỏi: "Mười Hai đâu rồi?"')},
    ],
  },
];

module.exports = { categories, stories };

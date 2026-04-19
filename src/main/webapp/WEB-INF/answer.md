Nguyên nhân chính không phải do bug code, mà do hiểu sai cơ chế của HTTP.

Mỗi lần người dùng gửi request (/add-to-cart, /checkout), server tạo ra một đối tượng mới của HttpServletRequest.
Nếu bạn lưu giỏ hàng trong request  thì nó chỉ sống trong request hiện tại
Khi redirect sang /checkout, một request mới được tạo → cart biến mất  

=>Dùng sai nơi lưu trữ 
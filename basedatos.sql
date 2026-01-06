CREATE DATABASE if not exists mibase;
--
USE mibase;
--
CREATE TABLE IF NOT EXISTS fabricantes (
idfabricante int auto_increment primary key,
nombre varchar(50) not null,
direccion varchar(150) not null,
cif  varchar(30)  not null,
pais varchar(50));
--
CREATE TABLE IF NOT EXISTS proveedores (
idproveedor int auto_increment primary key,
nombre varchar(50)  not null,
email varchar(100) not null,
telefono varchar(9),
tipoproveedor varchar(50),
web varchar(500));
--
CREATE TABLE IF NOT EXISTS accesores (
idaccesore int auto_increment primary key,
nombre varchar(50) not null,
isbn varchar(40) not null UNIQUE,
idproveedor int not null,
cantidad int not null,
idfabricante int not null,
genero varchar(30),
precio float not null,
fechalanzamiento date);
--
alter table accesores
add foreign key (idproveedor) references proveedores(idproveedor),
add foreign key (idfabricante) references fabricantes(idfabricante);
--
delimiter ||

create function existeIsbn(f_isbn varchar(40))
returns bit
READS SQL DATA
begin
	declare i int;
	set i=0;
	while (i<(select max(idaccesore) from accesores)) do
		if ((select isbn from accesores 
		     where idaccesore=(i+1)) like f_isbn) 
		then return 1;
		end if;
		set i=i+1;
	end while;
	return 0;
end; ||

delimiter ;

--
delimiter ||
create function existeNombreProveedor (f_name varchar(50))
returns bit
READS SQL DATA
begin
	declare i int;
	set i=0;
	while (i<(select max(idproveedor) from proveedores)) do
	if ((select proveedor from proveedores 
	     where idproveedor = (i+1)) like f_name) 
	then return 1;
	end if;
	set i=i+1;
	end while;
	return 0;
end; ||
delimiter ;
--
delimiter ||
create function existeNombreFabricante (f_name varchar(50))
returns bit
READS SQL DATA
begin
	declare i int;
	set i=0;
	while (i<(select max(idfabricante) from fabricantes)) do
	if ((select concat(nombre) from fabricantes
		where idfabricante = (i+1)) like f_name)
	then return 1;
	end if;
	set i=i+1;
	end while;
	return 0;
end; ||
delimiter ;



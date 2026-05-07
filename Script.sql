create database SistemaiFarmaceutico;

create table Medicamento(
	id serial primary key,
	nome varchar(30) not null,
	lote varchar(255) not null,
	validade date not null,
	variacao varchar(220) not null,
	condicao varchar(220) not null,
	preco numeric (5,2)
);

create table Historico(
	id serial primary key,
	vendedor varchar(60),
	data_hora timestamp not null,
	Medicamento_id int, foreign key (Medicamento_id) references Medicamento(id)
	);

create table Alerta(
	id serial primary key,
	tipo varchar(40),
	Medicamento_id int, foreign key (Medicamento_id) references Medicamento(id)
	);
	

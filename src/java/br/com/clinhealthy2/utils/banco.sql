create table modalidade ( --tabela simples
    id serial primary key,
    nomeModalidade varchar(50) not null unique
);

insert into modalidade (nomeModalidade) values
('Natação'), ('Hidroginástica'), ('Pilates'), ('Fisioterapia'), ('Hidroterapia');

create table cliente ( --tabela simples
    id serial primary key,
    nomeCliente varchar(200) not null,
    dataNasc date not null,
    cpf varchar(11) not null unique,
    telefone varchar(20) not null
);

create table plano( --1:N com modalidade, pois uma modalidade pode ter varios planos, e um plano pertence a uma modalidade
    id serial primary key,
    descricao text not null,
    vezesSemana integer,
    preco numeric (10,2) not null, 
    modalidade_id integer not null references modalidade(id)
);

insert into plano (descricao, vezesSemana, preco, modalidade_id) values
('1x na semana', 1, 130.00, 1), -- natação 1x na semana
('2x na semana', 2, 160.00, 1), -- natação 2x na semana
('3x na semana', 3, 180.00, 1), -- natação 3x na semana
('1x na semana', 1, 130.00, 2), -- hidroginastica 1x na semana
('2x na semana', 2, 160.00, 2), -- hidroginastica 2x na semana
('3x na semana', 3, 180.00, 2), -- hidroginastica 3x na semana
('1x na semana', 1, 110.00, 3), -- pilates 1x semana
('2x na semana', 2, 200.00, 3), -- pilates 2x semana
('Por sessão', null, 100.00, 4), -- fisioterapia
('Por sessão', null, 70.00, 5); -- hidroterapia

create table cliente_plano ( -- N:N entre Cliente e Plano, pois um cliente pode ter vários planos e um plano pode ter vários clientes
    cliente_id integer not null references cliente(id), --fk para cliente
    plano_id integer not null references plano(id), --fk para plano
    primary key (cliente_id, plano_id)
);

create table turma( -- 1:N com modalidade, pois uma modalidade pode ter várias turmas,e uma turma pertence a uma modalidade
    id serial primary key,
    diaSemana integer not null,
    horario time not null,
    modalidade_id integer not null references modalidade(id)
);

create table presenca ( --1:N com Cliente e 1:N com Turma, pois um cliente tem várias presenças, uma turma tem várias presença
    id serial primary key,
    cliente_id integer not null references cliente(id),
    turma_id integer not null references turma(id),
    dataPresenca date not null,
    presente boolean not null default true
);

create table estoque (
    id serial primary key,
    nomeItem varchar(100) not null,
    descricao text,
    quantidade integer not null
);

create table pagamento (
    id serial primary key,
    cliente_id integer not null references cliente(id),
    valor numeric(10,2) not null,
    dataPagamento date not null default current_date,
    formaPagamento varchar(10) not null,
    plano_id integer references plano(id)
);
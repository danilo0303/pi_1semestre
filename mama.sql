CREATE DATABASE IF NOT EXISTS quimicando
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE quimicando;

CREATE TABLE IF NOT EXISTS perguntas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    pergunta TEXT NOT NULL,
    opcao_a VARCHAR(255) NOT NULL,
    opcao_b VARCHAR(255) NOT NULL,
    opcao_c VARCHAR(255) NOT NULL,
    opcao_d VARCHAR(255) NOT NULL,
    resposta_correta CHAR(1) NOT NULL,
    dificuldade VARCHAR(20) NOT NULL,
    imagem LONGBLOB
);

DELETE FROM perguntas;
ALTER TABLE perguntas AUTO_INCREMENT = 1;
-- Garante que não haverá erros caso queira rodar o script mais de uma vez (opcional)
-- DELETE FROM perguntas; 

INSERT INTO perguntas (pergunta, opcao_a, opcao_b, opcao_c, opcao_d, resposta_correta, dificuldade) VALUES
-- ============================================================================
-- QUESTÕES FÁCEIS (25 Perguntas)
-- ============================================================================
('Qual é o símbolo químico da água?', 'H2O', 'CO2', 'NaCl', 'O2', 'A', 'Fácil'),
('Qual gás nós respiramos para sobreviver?', 'Nitrogênio', 'Oxigênio', 'Hélio', 'Dióxido de Carbono', 'B', 'Fácil'),
('O que representa o símbolo "O" na tabela periódica?', 'Ouro', 'Osmio', 'Oxigênio', 'Ozônio', 'C', 'Fácil'),
('Qual é o estado físico do gelo?', 'Líquido', 'Gasoso', 'Sólido', 'Plasmático', 'C', 'Fácil'),
('O sal de cozinha é composto principalmente por qual substância?', 'Cloreto de Sódio', 'Bicarbonato de Sódio', 'Sulfato de Magnésio', 'Carbonato de Cálcio', 'A', 'Fácil'),
('Qual é o símbolo químico do elemento Carbono?', 'Ca', 'C', 'Car', 'Co', 'B', 'Fácil'),
('Qual destas opções é uma mistura homogênea?', 'Água e óleo', 'Água e sal dissolvido', 'Areia e água', 'Salada de frutas', 'B', 'Fácil'),
('Qual é o elemento mais abundante no universo?', 'Oxigênio', 'Hélio', 'Hidrogênio', 'Carbono', 'C', 'Fácil'),
('Qual partícula do átomo possui carga elétrica positiva?', 'Elétron', 'Próton', 'Nêutron', 'Fóton', 'B', 'Fácil'),
('O que acontece com a água durante a evaporação?', 'Passa do sólido para o líquido', 'Passa do líquido para o gasoso', 'Passa do gasoso para o líquido', 'Passa do líquido para o sólido', 'B', 'Fácil'),
('Qual é o símbolo químico do Ouro?', 'Or', 'Au', 'Ou', 'Ag', 'B', 'Fácil'),
('Qual é o principal gás responsável pelo efeito estufa?', 'Oxigênio', 'Dióxido de Carbono', 'Nitrogênio', 'Hélio', 'B', 'Fácil'),
('Qual ferramenta de laboratório é usada para medir volumes de líquidos?', 'Proveta', 'Tubo de ensaio', 'Bico de Bunsen', 'Pinça', 'A', 'Fácil'),
('O que são átomos que ganham ou perdem elétrons?', 'Moléculas', 'Íons', 'Isótopos', 'Quarks', 'B', 'Fácil'),
('Qual é o pH de uma substância considerada neutra (como a água pura)?', '0', '5', '7', '14', 'C', 'Fácil'),
('Qual é o símbolo químico do Ferro?', 'Fe', 'Fr', 'Fo', 'Fi', 'A', 'Fácil'),
('Qual destas substâncias é considerada um ácido natural?', 'Suco de limão', 'Bicarbonato de sódio', 'Água sanitária', 'Sabonete', 'A', 'Fácil'),
('As colunas verticais da tabela periódica são chamadas de quê?', 'Períodos', 'Famílias ou Grupos', 'Linhas', 'Blocos', 'B', 'Fácil'),
('Qual elemento químico é essencial para a formação dos nossos ossos?', 'Ferro', 'Cálcio', 'Potássio', 'Sódio', 'B', 'Fácil'),
('Qual partícula atômica não possui carga elétrica?', 'Próton', 'Elétron', 'Nêutron', 'Pósitron', 'C', 'Fácil'),
('O que acontece na fusão da água?', 'Gelo vira vapor', 'Água líquida vira vapor', 'Gelo vira água líquida', 'Vapor vira gelo', 'C', 'Fácil'),
('Qual é o símbolo químico do Sódio?', 'So', 'Sd', 'Na', 'Nu', 'C', 'Fácil'),
('O que é o oxigênio líquido em termos de estados da matéria?', 'Uma substância simples', 'Uma mistura', 'Um elemento isolado', 'Um composto químico', 'A', 'Fácil'),
('Qual destas opções representa uma transformação química?', 'Rasgar um papel', 'Queimar uma folha de papel', 'Derreter gelo', 'Quebrar um copo de vidro', 'B', 'Fácil'),
('Qual o nome da menor parte de uma substância que mantém suas propriedades?', 'Célula', 'Mistura', 'Molécula', 'Átomo', 'D', 'Fácil'),

-- ============================================================================
-- QUESTÕES DIFÍCEIS (25 Perguntas)
-- ============================================================================
('Qual elemento possui o número atômico 11?', 'Oxigênio', 'Sódio', 'Carbono', 'Ferro', 'B', 'Difícil'),
('Qual o nome da ligação onde há compartilhamento de elétrons?', 'Iônica', 'Metálica', 'Covalente', 'Dipolo', 'C', 'Difícil'),
('Quem é considerado o pai da Tabela Periódica moderna?', 'Dalton', 'Mendeleev', 'Rutherford', 'Bohr', 'B', 'Difícil'),
('Qual dessas substâncias é um elemento transurânico?', 'Urânio', 'Plutônio', 'Chumbo', 'Mercúrio', 'B', 'Difícil'),
('O que afirma a Lei de Lavoisier sobre as reações químicas?', 'A massa aumenta', 'A energia se dissipa', 'Na natureza nada se cria, tudo se transforma', 'O volume é constante', 'C', 'Difícil'),
('Quantos elétrons o elemento Carbono possui em sua camada de valência?', '2', '4', '6', '8', 'B', 'Difícil'),
('Qual é a geometria molecular da molécula de água (H2O)?', 'Linear', 'Trigonal Plana', 'Angular', 'Tetraédrica', 'C', 'Difícil'),
('Qual o nome do processo de separação de misturas baseado na diferença de pontos de ebulição?', 'Filtração', 'Decantação', 'Destilação', 'Centrifugação', 'C', 'Difícil'),
('Qual dos seguintes gases é considerado um gás nobre?', 'Hidrogênio', 'Flúor', 'Árgon', 'Cloro', 'C', 'Difícil'),
('Qual o nome do fenômeno onde um mesmo elemento forma substâncias simples diferentes (ex: grafite e diamante)?', 'Isomeria', 'Alotropia', 'Ressonância', 'Isotopia', 'B', 'Difícil'),
('Uma solução com pH igual a 3 é classificada como:', 'Altamente básica', 'Levemente alcalina', 'Ácida', 'Neutra', 'C', 'Difícil'),
('Qual cientista propôs o modelo atômico conhecido como "pudim de passas"?', 'Dalton', 'Thomson', 'Rutherford', 'Bohr', 'B', 'Difícil'),
('O que indica o número de massa (A) de um átomo?', 'Apenas os prótons', 'Apenas os elétrons', 'A soma de prótons e nêutrons', 'A soma de prótons e elétrons', 'C', 'Difícil'),
('Qual tipo de radiação possui o maior poder de penetração na matéria?', 'Alfa (α)', 'Beta (β)', 'Gama (γ)', 'Raios-X', 'C', 'Difícil'),
('Qual o nome da propriedade que mede a tendência de um átomo de atrair elétrons em uma ligação?', 'Eletropositividade', 'Raio atômico', 'Eletronegatividade', 'Afinidade eletrônica', 'C', 'Difícil'),
('Qual o número de Avogadro, que representa 1 mol de entidades?', '6,02 x 10^23', '3,14 x 10^23', '9,81 x 10^23', '1,66 x 10^-24', 'A', 'Difícil'),
('O que caracteriza uma reação termoquímica exotérmica?', 'Absorção de calor', 'Liberação de calor', 'Ganho de elétrons', 'Diminuição da pressão', 'B', 'Difícil'),
('Qual é a fórmula molecular do ácido sulfúrico?', 'HCl', 'HNO3', 'H2SO4', 'H3PO4', 'C', 'Difícil'),
('Em uma cuba eletrolítica (eletrólise), o polo positivo é chamado de:', 'Cátodo', 'Ânodo', 'Eletrodo neutro', 'Ponte salina', 'B', 'Difícil'),
('Qual o nome da propriedade dos líquidos que gera resistência à sua expansão superficial?', 'Viscosidade', 'Densidade', 'Tensão superficial', 'Capilaridade', 'C', 'Difícil'),
('Qual é o único metal que se encontra em estado líquido em temperatura ambiente?', 'Gálio', 'Césio', 'Frâncio', 'Mercúrio', 'D', 'Difícil'),
('Átomos que possuem o mesmo número de nêutrons, mas números de prótons diferentes, são:', 'Isótopos', 'Isóbaros', 'Isótonos', 'Isômeros', 'C', 'Difícil'),
('Qual das seguintes forças intermoleculares é a mais forte?', 'Dipolo-induzido', 'Dipolo-dipolo', 'Ligações de Hidrogênio', 'Forças de London', 'C', 'Difícil'),
('O que acontece com o Nox (número de oxidação) de um elemento quando ele sofre uma redução?', 'Aumenta', 'Diminui', 'Fica zerado', 'Permanece constante', 'B', 'Difícil'),
('Qual é a hibridização do átomo de carbono que realiza apenas ligações simples?', 'sp', 'sp2', 'sp3', 'spd', 'C', 'Difícil');
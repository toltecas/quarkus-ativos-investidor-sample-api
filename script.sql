-- Table: public.Investidor

-- DROP TABLE IF EXISTS public."Investidor";

CREATE TABLE IF NOT EXISTS public."Investidor"
(
    cpf character(11) COLLATE pg_catalog."default" NOT NULL,
    nome character varying(100) COLLATE pg_catalog."default" NOT NULL,
    CONSTRAINT "Investidor_pkey" PRIMARY KEY (cpf)
);

-- Table: public.InvestidorAtivo

-- DROP TABLE IF EXISTS public."InvestidorAtivo";

CREATE TABLE IF NOT EXISTS public."InvestidorAtivo"
(
    codigoativo character varying(11) COLLATE pg_catalog."default" NOT NULL,
    cpf character(11) COLLATE pg_catalog."default" NOT NULL,
    quantidade integer NOT NULL,
    ativo boolean NOT NULL,
    CONSTRAINT "InvestidorAtivo_pkey" PRIMARY KEY (codigoativo),
    CONSTRAINT "FK_Investidor_Cpf" FOREIGN KEY (cpf)
        REFERENCES public."Investidor" (cpf) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
        NOT VALID
);

/*
INSERT INTO public."Investidor"(
	cpf, nome)
	VALUES ('11111111111', 'ALEX AMARAL');
	
INSERT INTO public."Investidor"(
	cpf, nome)
	VALUES ('11112222111', 'FELIPE SOARES');

INSERT INTO public."InvestidorAtivo"(
	codigoativo, cpf, quantidade, ativo)
	VALUES (?, ?, ?, ?);
*/


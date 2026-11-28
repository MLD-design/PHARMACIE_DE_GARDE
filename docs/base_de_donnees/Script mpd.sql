/*==============================================================*/
/* Nom de SGBD :  MySQL 5.0                                     */
/* Date de création :  27/11/2026 23:34:30                      */
/*==============================================================*/


drop table if exists Administrateur;

drop table if exists Citoyen;

drop table if exists Garde;

drop table if exists PermutationGarde;

drop table if exists Pharmacie;

drop table if exists Pharmacien;

drop table if exists Planning;

drop table if exists Signalement;

drop table if exists Utilisateur;

/*==============================================================*/
/* Table : Administrateur                                       */
/*==============================================================*/
create table Administrateur
(
   idAdmin              int not null,
   nom                  int,
   email                varchar(254),
   mdp                  varchar(254),
   primary key (idAdmin)
);

/*==============================================================*/
/* Table : Citoyen                                              */
/*==============================================================*/
create table Citoyen
(
   idAdmin              int not null,
   id                   int not null,
   idcitoyen            int not null,
   nom                  int,
   prenom               int,
   email                int,
   mdp                  int,
   primary key (idAdmin, id, idcitoyen)
);

/*==============================================================*/
/* Table : Garde                                                */
/*==============================================================*/
create table Garde
(
   idGarde              int not null,
   Pha_idAdmin          int not null,
   Uti_id               int not null,
   idAdmin              int,
   idPharmacie          int,
   dateDebut            datetime,
   dateFin              datetime,
   statut               bool,
   idplanning           int,
   primary key (idGarde)
);

/*==============================================================*/
/* Table : PermutationGarde                                     */
/*==============================================================*/
create table PermutationGarde
(
   idAdmin              int not null,
   Pha_idAdmin          int not null,
   Uti_id               int not null,
   id                   int not null,
   dateDemande          numeric(8,0),
   statut               varchar(254),
   motif                varchar(254),
   key AK_id (id),
   key AK_idpermutation (id)
);

/*==============================================================*/
/* Table : Pharmacie                                            */
/*==============================================================*/
create table Pharmacie
(
   idPharmacie          int not null,
   nom                  varchar(254),
   adresse              varchar(254),
   tel                  varchar(254),
   longitude            numeric(8,0),
   latitude             numeric(8,0),
   primary key (idPharmacie)
);

/*==============================================================*/
/* Table : Pharmacien                                           */
/*==============================================================*/
create table Pharmacien
(
   idAdmin              int not null,
   Uti_id               int not null,
   idPharmacie          int not null,
   Adm_idAdmin          int,
   Nom                  varchar(254),
   prenom               varchar(254),
   tel                  varchar(254),
   email                varchar(254),
   mdp                  varchar(254),
   primary key (idAdmin, Uti_id)
);

/*==============================================================*/
/* Table : Planning                                             */
/*==============================================================*/
create table Planning
(
   mois                 int,
   annee                int,
   dateCreation         datetime,
   idplanning           int,
   idAdmin              int,
   key AK_idPlanning (idplanning)
);

/*==============================================================*/
/* Table : Signalement                                          */
/*==============================================================*/
create table Signalement
(
   idPharmacie          int not null,
   Cit_idAdmin          int,
   Cit_id               int,
   idcitoyen            int,
   idAdmin              int not null,
   Uti_id               int not null,
   id                   int not null,
   Id                   datetime,
   description          varchar(254),
   statut               bool,
   key AK_idSigalement (id)
);

/*==============================================================*/
/* Table : Utilisateur                                          */
/*==============================================================*/
create table Utilisateur
(
   idAdmin              int not null,
   id                   int not null,
   nom                  varchar(254),
   prenom               varchar(254),
   email                varchar(254),
   mdp                  varchar(254),
   primary key (idAdmin, id),
   key AK_id (id)
);

alter table Citoyen add constraint FK_Generalisation_1 foreign key (idAdmin, id)
      references Utilisateur (idAdmin, id) on delete restrict on update restrict;

alter table Garde add constraint FK_contient foreign key (idplanning)
      references Planning (idplanning) on delete restrict on update restrict;

alter table Garde add constraint FK_enregistre foreign key (idAdmin)
      references Administrateur (idAdmin) on delete restrict on update restrict;

alter table Garde add constraint FK_estResponsableDe foreign key (Pha_idAdmin, Uti_id)
      references Pharmacien (idAdmin, Uti_id) on delete restrict on update restrict;

alter table Garde add constraint FK_possede foreign key (idPharmacie)
      references Pharmacie (idPharmacie) on delete restrict on update restrict;

alter table PermutationGarde add constraint FK_association12 foreign key (idAdmin)
      references Administrateur (idAdmin) on delete restrict on update restrict;

alter table PermutationGarde add constraint FK_effectue foreign key (Pha_idAdmin, Uti_id)
      references Pharmacien (idAdmin, Uti_id) on delete restrict on update restrict;

alter table Pharmacien add constraint FK_Generalisation_2 foreign key (idAdmin, Uti_id)
      references Utilisateur (idAdmin, id) on delete restrict on update restrict;

alter table Pharmacien add constraint FK_estReferent foreign key (idPharmacie)
      references Pharmacie (idPharmacie) on delete restrict on update restrict;

alter table Pharmacien add constraint FK_gere foreign key (Adm_idAdmin)
      references Administrateur (idAdmin) on delete restrict on update restrict;

alter table Planning add constraint FK_association8 foreign key (idAdmin)
      references Administrateur (idAdmin) on delete restrict on update restrict;

alter table Signalement add constraint FK_concerne foreign key (idPharmacie)
      references Pharmacie (idPharmacie) on delete restrict on update restrict;

alter table Signalement add constraint FK_concerne foreign key (idAdmin, Uti_id)
      references Pharmacien (idAdmin, Uti_id) on delete restrict on update restrict;

alter table Signalement add constraint FK_effectue foreign key (Cit_idAdmin, Cit_id, idcitoyen)
      references Citoyen (idAdmin, id, idcitoyen) on delete restrict on update restrict;

alter table Utilisateur add constraint FK_Generalisation_3 foreign key (idAdmin)
      references Administrateur (idAdmin) on delete restrict on update restrict;


CREATE SCHEMA IF NOT EXISTS cd;
DROP TABLE IF EXISTS cd.facilities CASCADE;
CREATE TABLE cd.facilities
(
    facid integer NOT NULL,
    name character varying(100) NOT NULL,
    membercost numeric NOT NULL,
    guestcost numeric NOT NULL,
    initialoutlay numeric NOT NULL,
    monthlymaintenance numeric NOT NULL,
    CONSTRAINT facilities_pk PRIMARY KEY (facid)
);

DROP TABLE IF EXISTS cd.members CASCADE;
CREATE TABLE cd.members
(
    memid integer NOT NULL,
    surname character varying(200) NOT NULL,
    firstname character varying(200) NOT NULL,
    address character varying(300) NOT NULL,
    zipcode integer NOT NULL,
    telephone character varying(20) NOT NULL,
    recommendedby integer,
    joindate timestamp NOT NULL,
    CONSTRAINT members_pk PRIMARY KEY (memid),
    CONSTRAINT fk_members_recommendedby FOREIGN KEY (recommendedby)
        REFERENCES cd.members(memid) ON DELETE SET NULL
);

DROP TABLE IF EXISTS cd.bookings CASCADE;
CREATE TABLE cd.bookings
(
    bookid integer NOT NULL,
    facid integer NOT NULL,
    memid integer NOT NULL,
    starttime timestamp NOT NULL,
    slots integer NOT NULL,
    CONSTRAINT bookings_pk PRIMARY KEY (bookid),
    CONSTRAINT fk_bookings_facid FOREIGN KEY (facid) REFERENCES cd.facilities(facid),
    CONSTRAINT fk_bookings_memid FOREIGN KEY (memid) REFERENCES cd.members(memid)
);

INSERT INTO cd.facilities (facid, name, membercost, guestcost, initialoutlay, monthlymaintenance) VALUES
(1, 'Tennis Court 1', 5.0, 25.0, 10000, 200),
(2, 'Tennis Court 2', 5.0, 25.0, 8000, 200),
(3, 'Badminton Court', 0.0, 15.5, 4000, 50),
(4, 'Massage Room 1', 35.0, 80.0, 4000, 3000),
(5, 'Massage Room 2', 35.0, 80.0, 4000, 3000),
(6, 'Squash Court', 3.5, 17.5, 5000, 80),
(7, 'Pool Table', 0.0, 5.0, 400, 15),
(8, 'Snooker Table', 0.0, 5.0, 450, 15),
(9, 'Table Tennis', 0.0, 5.0, 320, 10);

INSERT INTO cd.members (memid, surname, firstname, address, zipcode, telephone, recommendedby, joindate) VALUES
(0, 'GUEST', 'GUEST', 'GUEST', 0, '(000) 000-0000', NULL, '2012-07-01 00:00:00'),
(1, 'Smith', 'Darren', '89 Headphone Street', 3421, '555-555-5555', NULL, '2012-07-02 09:12:03'),
(2, 'Smith', 'Tracy', '23 Springfield Road', 5432, '555-444-3333', NULL, '2012-07-02 12:00:21'),
(3, 'Rownam', 'Tim', '224 Market Avenue', 1242, '555-111-2222', NULL, '2012-07-03 14:32:00'),
(4, 'Joplette', 'Janice', '23 Albert Street', 4512, '555-222-1111', 1, '2012-07-04 10:15:30'),
(5, 'Butters', 'Gerald', '12 Well Street', 8432, '555-999-8888', 1, '2012-07-09 11:20:00'),
(6, 'Tracy', 'Burton', '45 Station Road', 3421, '555-888-7777', NULL, '2012-07-15 08:45:12'),
(7, 'Dare', 'Nancy', '6 Cambridge Road', 5231, '555-777-6666', 2, '2012-07-20 16:10:00'),
(8, 'Boothe', 'Tim', '10 Clearview Lane', 9431, '555-666-5555', 2, '2012-07-25 13:00:00'),
(9, 'Stibbons', 'Ponder', '5 Fancy Way', 4321, '555-555-4444', 3, '2012-07-28 17:30:25'),
(10, 'Baker', 'Anne', '12 Cheltenham Crescent', 8432, '555-333-2222', 1, '2012-08-10 14:22:00');


INSERT INTO cd.bookings (bookid, facid, memid, starttime, slots) VALUES
(1, 1, 1, '2012-07-05 09:00:00', 3),
(2, 4, 0, '2012-07-05 13:00:00', 2),
(3, 3, 2, '2012-07-06 10:00:00', 4),
(4, 7, 4, '2012-07-06 16:00:00', 2),
(5, 1, 0, '2012-07-10 11:30:00', 3),
(6, 4, 3, '2012-07-10 14:00:00', 2),
(7, 2, 5, '2012-07-12 09:00:00', 6),
(8, 6, 0, '2012-07-15 15:00:00', 2),
(9, 4, 0, '2012-07-16 11:00:00', 4),
(10, 8, 6, '2012-07-18 18:00:00', 1),
(11, 1, 2, '2012-07-20 08:30:00', 3),
(12, 5, 0, '2012-07-20 12:00:00', 2),
(13, 3, 1, '2012-07-22 10:00:00', 2),
(14, 9, 7, '2012-07-25 14:00:00', 2),
(15, 4, 0, '2012-07-26 13:00:00', 6),
(16, 2, 8, '2012-07-28 16:00:00', 3),
(17, 7, 0, '2012-07-30 11:00:00', 2),
(18, 1, 3, '2012-08-01 09:00:00', 3),
(19, 4, 0, '2012-08-01 14:00:00', 4),
(20, 2, 0, '2012-08-01 17:00:00', 3),
(21, 3, 5, '2012-08-02 08:00:00', 2),
(22, 4, 1, '2012-08-02 12:00:00', 2),
(23, 5, 0, '2012-08-02 15:00:00', 4),
(24, 1, 9, '2012-08-03 10:30:00', 3),
(25, 6, 4, '2012-08-03 14:00:00', 4),
(26, 4, 0, '2012-08-04 09:00:00', 2),
(27, 8, 2, '2012-08-04 13:00:00', 3),
(28, 2, 0, '2012-08-04 16:30:00', 6),
(29, 1, 0, '2012-08-05 08:00:00', 3),
(30, 4, 6, '2012-08-05 11:00:00', 2),
(31, 7, 10, '2012-08-05 15:00:00', 1),
(32, 5, 0, '2012-08-10 10:00:00', 4),
(33, 3, 3, '2012-08-11 14:00:00', 6),
(34, 4, 0, '2012-08-15 09:00:00', 4),
(35, 1, 5, '2012-08-18 11:30:00', 3),
(36, 6, 0, '2012-08-20 16:00:00', 2),
(37, 2, 1, '2012-08-22 13:00:00', 3),
(38, 4, 0, '2012-08-25 10:00:00', 2),
(39, 5, 2, '2012-08-28 15:00:00', 2),
(40, 1, 0, '2012-08-31 12:00:00', 3);
/* РЈ РјРµРЅСЏ РґР»СЏ СЌС‚Рѕ Р·Р°РґР°РЅРёСЏ РµСЃС‚СЊ РїСЂРѕСЃС‚Рѕ РїСЂРµРєСЂР°СЃРЅС‹Р№ СЃР°РјРѕСЃС‚РѕСЏС‚РµР»СЊРЅРѕ СЃРѕСЃС‚Р°РІР»РµРЅРЅС‹Р№ Р·Р°РїСЂРѕСЃ
   Рё СЃР°РјРѕРµ СЃРјРµС€РЅРѕРµ С‡С‚Рѕ РІ С‚СЂРµРЅР°Р¶С‘СЂРµ РІС‹РґР°С‘С‚ РєСЂРµСЃС‚РёРє Рё РїСЂРё СЌС‚РѕРј Р°РЅР°Р»РѕРіРёС‡РЅС‹Р№ РІС‹РІРѕРґ РєР°Рє РІ РѕС‚РІРµС‚Рµ

        select mem.firstname, mem.surname, round(sum(bks.slots)/2.0, -1) as hours,
	        rank() over(order by round(sum(bks.slots)/2.0, -1) desc) as rank
	        from cd.members mem join cd.bookings bks on
		        mem.memid = bks.memid
	        group by mem.memid
	        order by 4, 1, 2;

    РќРѕ СЂР°Р· РЅСѓР¶РЅС‹ РІСЃРµ РіР°Р»РѕС‡РєРё РІ С‚СЂРµРЅР°Р¶С‘СЂРµ, РѕСЃС‚Р°РІР»СЋ Р·РґРµСЃСЊ РІРµСЂСЃРёСЋ РёР· РѕС„РёС†РёР°Р»СЊРЅРѕРіРѕ РѕС‚РІРµС‚Р°
*/

--Produce a list of members (including guests), along with the number of hours they've booked in facilities, rounded to the nearest ten hours. Rank them by this rounded figure, producing output of first name, surname, rounded hours, rank. Sort by rank, surname, and first name.

select firstname, surname,
	((sum(bks.slots)+10)/20)*10 as hours,
	rank() over (order by ((sum(bks.slots)+10)/20)*10 desc) as rank
	from cd.bookings bks
	inner join cd.members mems
		on bks.memid = mems.memid
	group by mems.memid
order by rank, surname, firstname;    

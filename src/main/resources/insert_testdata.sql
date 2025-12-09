INSERT INTO PersonalityType (type_name, description) VALUES
                                                         ('Steinzeit', 'Eine Ära, in der Überleben und Jagd im Vordergrund standen.'),
                                                         ('Mittelalter', 'Eine Zeit des Rittertums, der Burgen und religiöser Hingabe.'),
                                                         ('Antike', 'Das Zeitalter der großen Imperien und philosophischen Entdeckungen.'),
                                                         ('Moderne', 'Die Ära der Industrialisierung, Wissenschaft und fortschreitender Technologie.'),
                                                         ('Zukunft', 'Eine mögliche Zeit, die von Innovationen und technologischen Durchbrüchen geprägt sein wird.');

INSERT INTO Test (title, timeStamp) VALUES
                                        ('Welche Epoche der Menschheitsgeschichte passt zu dir?', EXTRACT(EPOCH FROM NOW()));

INSERT INTO Question (test_id, text) VALUES
                                         ((SELECT id FROM Test WHERE title = 'Welche Epoche der Menschheitsgeschichte passt zu dir?'), 'Wie verbringst du am liebsten deine Freizeit?'),
                                         ((SELECT id FROM Test WHERE title = 'Welche Epoche der Menschheitsgeschichte passt zu dir?'), 'Wie gehst du mit Herausforderungen um?'),
                                         ((SELECT id FROM Test WHERE title = 'Welche Epoche der Menschheitsgeschichte passt zu dir?'), 'Welche Art von Konflikten magst du am liebsten?'),
                                         ((SELECT id FROM Test WHERE title = 'Welche Epoche der Menschheitsgeschichte passt zu dir?'), 'Was motiviert dich am meisten bei der Arbeit?'),
                                         ((SELECT id FROM Test WHERE title = 'Welche Epoche der Menschheitsgeschichte passt zu dir?'), 'Wie wichtig ist dir die Zusammenarbeit mit anderen?');

INSERT INTO Answer (text, question_id) VALUES
                                           ('Abenteuer erleben', (SELECT id FROM Question WHERE text = 'Wie verbringst du am liebsten deine Freizeit?')),
                                           ('Bücher lesen und lernen', (SELECT id FROM Question WHERE text = 'Wie verbringst du am liebsten deine Freizeit?')),
                                           ('Mit Freunden und Familie Zeit verbringen', (SELECT id FROM Question WHERE text = 'Wie verbringst du am liebsten deine Freizeit?')),
                                           ('Neue Technologien ausprobieren', (SELECT id FROM Question WHERE text = 'Wie verbringst du am liebsten deine Freizeit?')),

                                           ('Mit direkter Konfrontation', (SELECT id FROM Question WHERE text = 'Wie gehst du mit Herausforderungen um?')),
                                           ('Durch strategisches Denken und Planung', (SELECT id FROM Question WHERE text = 'Wie gehst du mit Herausforderungen um?')),
                                           ('Durch Teamarbeit und Kooperation', (SELECT id FROM Question WHERE text = 'Wie gehst du mit Herausforderungen um?')),
                                           ('Mit kreativen und innovativen Lösungen', (SELECT id FROM Question WHERE text = 'Wie gehst du mit Herausforderungen um?')),

                                           ('Physische Auseinandersetzungen', (SELECT id FROM Question WHERE text = 'Welche Art von Konflikten magst du am liebsten?')),
                                           ('Komplexe politische oder gesellschaftliche Probleme', (SELECT id FROM Question WHERE text = 'Welche Art von Konflikten magst du am liebsten?')),
                                           ('Technologische Herausforderungen', (SELECT id FROM Question WHERE text = 'Welche Art von Konflikten magst du am liebsten?')),
                                           ('Kreative und abstrakte Probleme', (SELECT id FROM Question WHERE text = 'Welche Art von Konflikten magst du am liebsten?')),

                                           ('Die Möglichkeit, anderen zu helfen', (SELECT id FROM Question WHERE text = 'Was motiviert dich am meisten bei der Arbeit?')),
                                           ('Das Erreichen persönlicher Ziele', (SELECT id FROM Question WHERE text = 'Was motiviert dich am meisten bei der Arbeit?')),
                                           ('Die Chance, etwas Neues zu lernen', (SELECT id FROM Question WHERE text = 'Was motiviert dich am meisten bei der Arbeit?')),
                                           ('Die Freiheit, kreativ zu sein', (SELECT id FROM Question WHERE text = 'Was motiviert dich am meisten bei der Arbeit?')),

                                           ('Sehr wichtig, ich arbeite gerne im Team', (SELECT id FROM Question WHERE text = 'Wie wichtig ist dir die Zusammenarbeit mit anderen?')),
                                           ('Weniger wichtig, ich arbeite lieber alleine', (SELECT id FROM Question WHERE text = 'Wie wichtig ist dir die Zusammenarbeit mit anderen?')),
                                           ('Es kommt darauf an, was die Aufgabe erfordert', (SELECT id FROM Question WHERE text = 'Wie wichtig ist dir die Zusammenarbeit mit anderen?')),
                                           ('Ich bevorzuge es, alleine Entscheidungen zu treffen', (SELECT id FROM Question WHERE text = 'Wie wichtig ist dir die Zusammenarbeit mit anderen?'));

INSERT INTO answer_points (answer_id, personality_type_id, points) VALUES
-- Frage 1
((SELECT id FROM Answer WHERE text = 'Abenteuer erleben'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 10),
((SELECT id FROM Answer WHERE text = 'Abenteuer erleben'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 5),
((SELECT id FROM Answer WHERE text = 'Abenteuer erleben'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 4),
((SELECT id FROM Answer WHERE text = 'Abenteuer erleben'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 2),
((SELECT id FROM Answer WHERE text = 'Abenteuer erleben'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 3),

((SELECT id FROM Answer WHERE text = 'Bücher lesen und lernen'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 2),
((SELECT id FROM Answer WHERE text = 'Bücher lesen und lernen'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 4),
((SELECT id FROM Answer WHERE text = 'Bücher lesen und lernen'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 10),
((SELECT id FROM Answer WHERE text = 'Bücher lesen und lernen'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 4),
((SELECT id FROM Answer WHERE text = 'Bücher lesen und lernen'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 2),

((SELECT id FROM Answer WHERE text = 'Mit Freunden und Familie Zeit verbringen'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 6),
((SELECT id FROM Answer WHERE text = 'Mit Freunden und Familie Zeit verbringen'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 10),
((SELECT id FROM Answer WHERE text = 'Mit Freunden und Familie Zeit verbringen'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 4),
((SELECT id FROM Answer WHERE text = 'Mit Freunden und Familie Zeit verbringen'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 2),
((SELECT id FROM Answer WHERE text = 'Mit Freunden und Familie Zeit verbringen'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 2),

((SELECT id FROM Answer WHERE text = 'Neue Technologien ausprobieren'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 2),
((SELECT id FROM Answer WHERE text = 'Neue Technologien ausprobieren'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 2),
((SELECT id FROM Answer WHERE text = 'Neue Technologien ausprobieren'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 4),
((SELECT id FROM Answer WHERE text = 'Neue Technologien ausprobieren'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 10),
((SELECT id FROM Answer WHERE text = 'Neue Technologien ausprobieren'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 6),

-- Frage 2
((SELECT id FROM Answer WHERE text = 'Mit direkter Konfrontation'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 10),
((SELECT id FROM Answer WHERE text = 'Mit direkter Konfrontation'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 6),
((SELECT id FROM Answer WHERE text = 'Mit direkter Konfrontation'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 4),
((SELECT id FROM Answer WHERE text = 'Mit direkter Konfrontation'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 2),
((SELECT id FROM Answer WHERE text = 'Mit direkter Konfrontation'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 2),

((SELECT id FROM Answer WHERE text = 'Durch strategisches Denken und Planung'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 5),
((SELECT id FROM Answer WHERE text = 'Durch strategisches Denken und Planung'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 10),
((SELECT id FROM Answer WHERE text = 'Durch strategisches Denken und Planung'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 6),
((SELECT id FROM Answer WHERE text = 'Durch strategisches Denken und Planung'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 4),
((SELECT id FROM Answer WHERE text = 'Durch strategisches Denken und Planung'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 2),

((SELECT id FROM Answer WHERE text = 'Durch Teamarbeit und Kooperation'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 6),
((SELECT id FROM Answer WHERE text = 'Durch Teamarbeit und Kooperation'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 4),
((SELECT id FROM Answer WHERE text = 'Durch Teamarbeit und Kooperation'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 10),
((SELECT id FROM Answer WHERE text = 'Durch Teamarbeit und Kooperation'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 6),
((SELECT id FROM Answer WHERE text = 'Durch Teamarbeit und Kooperation'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 4),

((SELECT id FROM Answer WHERE text = 'Mit kreativen und innovativen Lösungen'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 2),
((SELECT id FROM Answer WHERE text = 'Mit kreativen und innovativen Lösungen'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 2),
((SELECT id FROM Answer WHERE text = 'Mit kreativen und innovativen Lösungen'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 4),
((SELECT id FROM Answer WHERE text = 'Mit kreativen und innovativen Lösungen'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 10),
((SELECT id FROM Answer WHERE text = 'Mit kreativen und innovativen Lösungen'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 6),

-- Frage 3
((SELECT id FROM Answer WHERE text = 'Physische Auseinandersetzungen'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 10),
((SELECT id FROM Answer WHERE text = 'Physische Auseinandersetzungen'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 6),
((SELECT id FROM Answer WHERE text = 'Physische Auseinandersetzungen'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 4),
((SELECT id FROM Answer WHERE text = 'Physische Auseinandersetzungen'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 2),
((SELECT id FROM Answer WHERE text = 'Physische Auseinandersetzungen'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 2),

((SELECT id FROM Answer WHERE text = 'Komplexe politische oder gesellschaftliche Probleme'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 5),
((SELECT id FROM Answer WHERE text = 'Komplexe politische oder gesellschaftliche Probleme'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 10),
((SELECT id FROM Answer WHERE text = 'Komplexe politische oder gesellschaftliche Probleme'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 6),
((SELECT id FROM Answer WHERE text = 'Komplexe politische oder gesellschaftliche Probleme'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 4),
((SELECT id FROM Answer WHERE text = 'Komplexe politische oder gesellschaftliche Probleme'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 2),

((SELECT id FROM Answer WHERE text = 'Technologische Herausforderungen'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 2),
((SELECT id FROM Answer WHERE text = 'Technologische Herausforderungen'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 4),
((SELECT id FROM Answer WHERE text = 'Technologische Herausforderungen'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 6),
((SELECT id FROM Answer WHERE text = 'Technologische Herausforderungen'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 10),
((SELECT id FROM Answer WHERE text = 'Technologische Herausforderungen'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 6),

((SELECT id FROM Answer WHERE text = 'Kreative und abstrakte Probleme'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 2),
((SELECT id FROM Answer WHERE text = 'Kreative und abstrakte Probleme'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 2),
((SELECT id FROM Answer WHERE text = 'Kreative und abstrakte Probleme'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 4),
((SELECT id FROM Answer WHERE text = 'Kreative und abstrakte Probleme'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 10),
((SELECT id FROM Answer WHERE text = 'Kreative und abstrakte Probleme'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 6),

-- Frage 4
((SELECT id FROM Answer WHERE text = 'Die Möglichkeit, anderen zu helfen'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 10),
((SELECT id FROM Answer WHERE text = 'Die Möglichkeit, anderen zu helfen'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 6),
((SELECT id FROM Answer WHERE text = 'Die Möglichkeit, anderen zu helfen'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 4),
((SELECT id FROM Answer WHERE text = 'Die Möglichkeit, anderen zu helfen'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 2),
((SELECT id FROM Answer WHERE text = 'Die Möglichkeit, anderen zu helfen'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 2),

((SELECT id FROM Answer WHERE text = 'Das Erreichen persönlicher Ziele'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 6),
((SELECT id FROM Answer WHERE text = 'Das Erreichen persönlicher Ziele'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 10),
((SELECT id FROM Answer WHERE text = 'Das Erreichen persönlicher Ziele'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 6),
((SELECT id FROM Answer WHERE text = 'Das Erreichen persönlicher Ziele'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 4),
((SELECT id FROM Answer WHERE text = 'Das Erreichen persönlicher Ziele'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 2),

((SELECT id FROM Answer WHERE text = 'Die Chance, etwas Neues zu lernen'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 2),
((SELECT id FROM Answer WHERE text = 'Die Chance, etwas Neues zu lernen'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 4),
((SELECT id FROM Answer WHERE text = 'Die Chance, etwas Neues zu lernen'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 10),
((SELECT id FROM Answer WHERE text = 'Die Chance, etwas Neues zu lernen'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 6),
((SELECT id FROM Answer WHERE text = 'Die Chance, etwas Neues zu lernen'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 4),

((SELECT id FROM Answer WHERE text = 'Die Freiheit, kreativ zu sein'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 2),
((SELECT id FROM Answer WHERE text = 'Die Freiheit, kreativ zu sein'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 2),
((SELECT id FROM Answer WHERE text = 'Die Freiheit, kreativ zu sein'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 4),
((SELECT id FROM Answer WHERE text = 'Die Freiheit, kreativ zu sein'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 10),
((SELECT id FROM Answer WHERE text = 'Die Freiheit, kreativ zu sein'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 6),

-- Frage 5
((SELECT id FROM Answer WHERE text = 'Sehr wichtig, ich arbeite gerne im Team'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 10),
((SELECT id FROM Answer WHERE text = 'Sehr wichtig, ich arbeite gerne im Team'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 6),
((SELECT id FROM Answer WHERE text = 'Sehr wichtig, ich arbeite gerne im Team'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 4),
((SELECT id FROM Answer WHERE text = 'Sehr wichtig, ich arbeite gerne im Team'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 2),
((SELECT id FROM Answer WHERE text = 'Sehr wichtig, ich arbeite gerne im Team'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 2),

((SELECT id FROM Answer WHERE text = 'Weniger wichtig, ich arbeite lieber alleine'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 5),
((SELECT id FROM Answer WHERE text = 'Weniger wichtig, ich arbeite lieber alleine'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 4),
((SELECT id FROM Answer WHERE text = 'Weniger wichtig, ich arbeite lieber alleine'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 6),
((SELECT id FROM Answer WHERE text = 'Weniger wichtig, ich arbeite lieber alleine'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 10),
((SELECT id FROM Answer WHERE text = 'Weniger wichtig, ich arbeite lieber alleine'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 6),


((SELECT id FROM Answer WHERE text = 'Es kommt darauf an, was die Aufgabe erfordert'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 4),
((SELECT id FROM Answer WHERE text = 'Es kommt darauf an, was die Aufgabe erfordert'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 6),
((SELECT id FROM Answer WHERE text = 'Es kommt darauf an, was die Aufgabe erfordert'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 4),
((SELECT id FROM Answer WHERE text = 'Es kommt darauf an, was die Aufgabe erfordert'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 6),
((SELECT id FROM Answer WHERE text = 'Es kommt darauf an, was die Aufgabe erfordert'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 4),

((SELECT id FROM Answer WHERE text = 'Ich bevorzuge es, alleine Entscheidungen zu treffen'), (SELECT id FROM PersonalityType WHERE type_name = 'Steinzeit'), 6),
((SELECT id FROM Answer WHERE text = 'Ich bevorzuge es, alleine Entscheidungen zu treffen'), (SELECT id FROM PersonalityType WHERE type_name = 'Mittelalter'), 2),
((SELECT id FROM Answer WHERE text = 'Ich bevorzuge es, alleine Entscheidungen zu treffen'), (SELECT id FROM PersonalityType WHERE type_name = 'Antike'), 6),
((SELECT id FROM Answer WHERE text = 'Ich bevorzuge es, alleine Entscheidungen zu treffen'), (SELECT id FROM PersonalityType WHERE type_name = 'Moderne'), 4),
((SELECT id FROM Answer WHERE text = 'Ich bevorzuge es, alleine Entscheidungen zu treffen'), (SELECT id FROM PersonalityType WHERE type_name = 'Zukunft'), 6);

INSERT INTO PersonalityType (type_name, description) VALUES
                                                         ('Impressionismus', 'Du bist spontan und liebst es, den Moment zu genießen. Du hast ein Auge für das Detail und siehst die Schönheit in den kleinen Dingen.'),
                                                         ('Surrealismus', 'Deine Gedankenwelt ist grenzenlos. Du bist kreativ und neigst dazu, Dinge auf ungewöhnliche Weise zu betrachten.'),
                                                         ('Kubismus', 'Du bist analytisch und hast ein Talent dafür, die Welt aus verschiedenen Blickwinkeln zu betrachten. Ordnung und Struktur sind dir wichtig.'),
                                                         ('Barock', 'Du hast eine Vorliebe für das Dramatische und Opulente. Du genießt das Leben in vollen Zügen und strebst nach intensiven Erlebnissen.'),
                                                         ('Renaissance', 'Du schätzt Harmonie, Symmetrie und Tradition. Du bist ein ausgeglichener Mensch, der sowohl die Künste als auch die Wissenschaften zu schätzen weiß.');

INSERT INTO Test (title, timeStamp) VALUES
                                        ('Welcher Kunststil passt zu deiner Persönlichkeit?', EXTRACT(EPOCH FROM NOW()));

INSERT INTO Question (test_id, text) VALUES
                                         ((SELECT id FROM Test WHERE title = 'Welcher Kunststil passt zu deiner Persönlichkeit?'), 'Wie drückst du dich am liebsten kreativ aus?'),
                                         ((SELECT id FROM Test WHERE title = 'Welcher Kunststil passt zu deiner Persönlichkeit?'), 'Welche Farben sprechen dich am meisten an?'),
                                         ((SELECT id FROM Test WHERE title = 'Welcher Kunststil passt zu deiner Persönlichkeit?'), 'Wie würdest du dein Leben am liebsten gestalten?');

-- Frage 1
INSERT INTO Answer (question_id, text) VALUES
                                           ((SELECT id FROM Question WHERE text = 'Wie drückst du dich am liebsten kreativ aus?'), 'Durch Malerei oder Zeichnen'),
                                           ((SELECT id FROM Question WHERE text = 'Wie drückst du dich am liebsten kreativ aus?'), 'Durch Schreiben oder Dichten'),
                                           ((SELECT id FROM Question WHERE text = 'Wie drückst du dich am liebsten kreativ aus?'), 'Durch Design oder Architektur'),
                                           ((SELECT id FROM Question WHERE text = 'Wie drückst du dich am liebsten kreativ aus?'), 'Durch Musik oder Tanz');

INSERT INTO answer_points (answer_id, personality_type_id, points) VALUES

((SELECT id FROM Answer WHERE text = 'Durch Malerei oder Zeichnen'), (SELECT id FROM PersonalityType WHERE type_name = 'Impressionismus'), 10),
((SELECT id FROM Answer WHERE text = 'Durch Malerei oder Zeichnen'), (SELECT id FROM PersonalityType WHERE type_name = 'Surrealismus'), 4),
((SELECT id FROM Answer WHERE text = 'Durch Malerei oder Zeichnen'), (SELECT id FROM PersonalityType WHERE type_name = 'Kubismus'), 2),
((SELECT id FROM Answer WHERE text = 'Durch Malerei oder Zeichnen'), (SELECT id FROM PersonalityType WHERE type_name = 'Barock'), 6),
((SELECT id FROM Answer WHERE text = 'Durch Malerei oder Zeichnen'), (SELECT id FROM PersonalityType WHERE type_name = 'Renaissance'), 4),

((SELECT id FROM Answer WHERE text = 'Durch Schreiben oder Dichten'), (SELECT id FROM PersonalityType WHERE type_name = 'Impressionismus'), 4),
((SELECT id FROM Answer WHERE text = 'Durch Schreiben oder Dichten'), (SELECT id FROM PersonalityType WHERE type_name = 'Surrealismus'), 10),
((SELECT id FROM Answer WHERE text = 'Durch Schreiben oder Dichten'), (SELECT id FROM PersonalityType WHERE type_name = 'Kubismus'), 6),
((SELECT id FROM Answer WHERE text = 'Durch Schreiben oder Dichten'), (SELECT id FROM PersonalityType WHERE type_name = 'Barock'), 2),
((SELECT id FROM Answer WHERE text = 'Durch Schreiben oder Dichten'), (SELECT id FROM PersonalityType WHERE type_name = 'Renaissance'), 4),

((SELECT id FROM Answer WHERE text = 'Durch Design oder Architektur'), (SELECT id FROM PersonalityType WHERE type_name = 'Impressionismus'), 2),
((SELECT id FROM Answer WHERE text = 'Durch Design oder Architektur'), (SELECT id FROM PersonalityType WHERE type_name = 'Surrealismus'), 4),
((SELECT id FROM Answer WHERE text = 'Durch Design oder Architektur'), (SELECT id FROM PersonalityType WHERE type_name = 'Kubismus'), 10),
((SELECT id FROM Answer WHERE text = 'Durch Design oder Architektur'), (SELECT id FROM PersonalityType WHERE type_name = 'Barock'), 4),
((SELECT id FROM Answer WHERE text = 'Durch Design oder Architektur'), (SELECT id FROM PersonalityType WHERE type_name = 'Renaissance'), 6),

((SELECT id FROM Answer WHERE text = 'Durch Musik oder Tanz'), (SELECT id FROM PersonalityType WHERE type_name = 'Impressionismus'), 6),
((SELECT id FROM Answer WHERE text = 'Durch Musik oder Tanz'), (SELECT id FROM PersonalityType WHERE type_name = 'Surrealismus'), 2),
((SELECT id FROM Answer WHERE text = 'Durch Musik oder Tanz'), (SELECT id FROM PersonalityType WHERE type_name = 'Kubismus'), 4),
((SELECT id FROM Answer WHERE text = 'Durch Musik oder Tanz'), (SELECT id FROM PersonalityType WHERE type_name = 'Barock'), 10),
((SELECT id FROM Answer WHERE text = 'Durch Musik oder Tanz'), (SELECT id FROM PersonalityType WHERE type_name = 'Renaissance'), 2);

-- Frage 2
INSERT INTO Answer (question_id, text) VALUES
                                           ((SELECT id FROM Question WHERE text = 'Welche Farben sprechen dich am meisten an?'), 'Pastell- und sanfte Töne'),
                                           ((SELECT id FROM Question WHERE text = 'Welche Farben sprechen dich am meisten an?'), 'Leuchtende und kräftige Farben'),
                                           ((SELECT id FROM Question WHERE text = 'Welche Farben sprechen dich am meisten an?'), 'Geometrische und klare Farben'),
                                           ((SELECT id FROM Question WHERE text = 'Welche Farben sprechen dich am meisten an?'), 'Dunkle und kontrastreiche Farben');

INSERT INTO answer_points (answer_id, personality_type_id, points) VALUES

((SELECT id FROM Answer WHERE text = 'Pastell- und sanfte Töne'), (SELECT id FROM PersonalityType WHERE type_name = 'Impressionismus'), 10),
((SELECT id FROM Answer WHERE text = 'Pastell- und sanfte Töne'), (SELECT id FROM PersonalityType WHERE type_name = 'Surrealismus'), 4),
((SELECT id FROM Answer WHERE text = 'Pastell- und sanfte Töne'), (SELECT id FROM PersonalityType WHERE type_name = 'Kubismus'), 2),
((SELECT id FROM Answer WHERE text = 'Pastell- und sanfte Töne'), (SELECT id FROM PersonalityType WHERE type_name = 'Barock'), 6),
((SELECT id FROM Answer WHERE text = 'Pastell- und sanfte Töne'), (SELECT id FROM PersonalityType WHERE type_name = 'Renaissance'), 4),

((SELECT id FROM Answer WHERE text = 'Leuchtende und kräftige Farben'), (SELECT id FROM PersonalityType WHERE type_name = 'Impressionismus'), 4),
((SELECT id FROM Answer WHERE text = 'Leuchtende und kräftige Farben'), (SELECT id FROM PersonalityType WHERE type_name = 'Surrealismus'), 10),
((SELECT id FROM Answer WHERE text = 'Leuchtende und kräftige Farben'), (SELECT id FROM PersonalityType WHERE type_name = 'Kubismus'), 6),
((SELECT id FROM Answer WHERE text = 'Leuchtende und kräftige Farben'), (SELECT id FROM PersonalityType WHERE type_name = 'Barock'), 2),
((SELECT id FROM Answer WHERE text = 'Leuchtende und kräftige Farben'), (SELECT id FROM PersonalityType WHERE type_name = 'Renaissance'), 4),

((SELECT id FROM Answer WHERE text = 'Geometrische und klare Farben'), (SELECT id FROM PersonalityType WHERE type_name = 'Impressionismus'), 2),
((SELECT id FROM Answer WHERE text = 'Geometrische und klare Farben'), (SELECT id FROM PersonalityType WHERE type_name = 'Surrealismus'), 4),
((SELECT id FROM Answer WHERE text = 'Geometrische und klare Farben'), (SELECT id FROM PersonalityType WHERE type_name = 'Kubismus'), 10),
((SELECT id FROM Answer WHERE text = 'Geometrische und klare Farben'), (SELECT id FROM PersonalityType WHERE type_name = 'Barock'), 4),
((SELECT id FROM Answer WHERE text = 'Geometrische und klare Farben'), (SELECT id FROM PersonalityType WHERE type_name = 'Renaissance'), 6),

((SELECT id FROM Answer WHERE text = 'Dunkle und kontrastreiche Farben'), (SELECT id FROM PersonalityType WHERE type_name = 'Impressionismus'), 6),
((SELECT id FROM Answer WHERE text = 'Dunkle und kontrastreiche Farben'), (SELECT id FROM PersonalityType WHERE type_name = 'Surrealismus'), 2),
((SELECT id FROM Answer WHERE text = 'Dunkle und kontrastreiche Farben'), (SELECT id FROM PersonalityType WHERE type_name = 'Kubismus'), 4),
((SELECT id FROM Answer WHERE text = 'Dunkle und kontrastreiche Farben'), (SELECT id FROM PersonalityType WHERE type_name = 'Barock'), 10),
((SELECT id FROM Answer WHERE text = 'Dunkle und kontrastreiche Farben'), (SELECT id FROM PersonalityType WHERE type_name = 'Renaissance'), 2);

-- Frage 3
INSERT INTO Answer (question_id, text) VALUES
                                           ((SELECT id FROM Question WHERE text = 'Wie würdest du dein Leben am liebsten gestalten?'), 'Frei und ungezwungen, mit vielen neuen Eindrücken'),
                                           ((SELECT id FROM Question WHERE text = 'Wie würdest du dein Leben am liebsten gestalten?'), 'Kreativ und mit einem Hauch von Fantasie'),
                                           ((SELECT id FROM Question WHERE text = 'Wie würdest du dein Leben am liebsten gestalten?'), 'Strukturiert und organisiert, mit klaren Zielen'),
                                           ((SELECT id FROM Question WHERE text = 'Wie würdest du dein Leben am liebsten gestalten?'), 'Opulent und eindrucksvoll, mit viel Leidenschaft');

INSERT INTO answer_points (answer_id, personality_type_id, points) VALUES

((SELECT id FROM Answer WHERE text = 'Frei und ungezwungen, mit vielen neuen Eindrücken'), (SELECT id FROM PersonalityType WHERE type_name = 'Impressionismus'), 10),
((SELECT id FROM Answer WHERE text = 'Frei und ungezwungen, mit vielen neuen Eindrücken'), (SELECT id FROM PersonalityType WHERE type_name = 'Surrealismus'), 4),
((SELECT id FROM Answer WHERE text = 'Frei und ungezwungen, mit vielen neuen Eindrücken'), (SELECT id FROM PersonalityType WHERE type_name = 'Kubismus'), 2),
((SELECT id FROM Answer WHERE text = 'Frei und ungezwungen, mit vielen neuen Eindrücken'), (SELECT id FROM PersonalityType WHERE type_name = 'Barock'), 6),
((SELECT id FROM Answer WHERE text = 'Frei und ungezwungen, mit vielen neuen Eindrücken'), (SELECT id FROM PersonalityType WHERE type_name = 'Renaissance'), 4),

((SELECT id FROM Answer WHERE text = 'Kreativ und mit einem Hauch von Fantasie'), (SELECT id FROM PersonalityType WHERE type_name = 'Impressionismus'), 4),
((SELECT id FROM Answer WHERE text = 'Kreativ und mit einem Hauch von Fantasie'), (SELECT id FROM PersonalityType WHERE type_name = 'Surrealismus'), 10),
((SELECT id FROM Answer WHERE text = 'Kreativ und mit einem Hauch von Fantasie'), (SELECT id FROM PersonalityType WHERE type_name = 'Kubismus'), 6),
((SELECT id FROM Answer WHERE text = 'Kreativ und mit einem Hauch von Fantasie'), (SELECT id FROM PersonalityType WHERE type_name = 'Barock'), 2),
((SELECT id FROM Answer WHERE text = 'Kreativ und mit einem Hauch von Fantasie'), (SELECT id FROM PersonalityType WHERE type_name = 'Renaissance'), 4),

((SELECT id FROM Answer WHERE text = 'Strukturiert und organisiert, mit klaren Zielen'), (SELECT id FROM PersonalityType WHERE type_name = 'Impressionismus'), 2),
((SELECT id FROM Answer WHERE text = 'Strukturiert und organisiert, mit klaren Zielen'), (SELECT id FROM PersonalityType WHERE type_name = 'Surrealismus'), 4),
((SELECT id FROM Answer WHERE text = 'Strukturiert und organisiert, mit klaren Zielen'), (SELECT id FROM PersonalityType WHERE type_name = 'Kubismus'), 10),
((SELECT id FROM Answer WHERE text = 'Strukturiert und organisiert, mit klaren Zielen'), (SELECT id FROM PersonalityType WHERE type_name = 'Barock'), 4),
((SELECT id FROM Answer WHERE text = 'Strukturiert und organisiert, mit klaren Zielen'), (SELECT id FROM PersonalityType WHERE type_name = 'Renaissance'), 6),

((SELECT id FROM Answer WHERE text = 'Opulent und eindrucksvoll, mit viel Leidenschaft'), (SELECT id FROM PersonalityType WHERE type_name = 'Impressionismus'), 6),
((SELECT id FROM Answer WHERE text = 'Opulent und eindrucksvoll, mit viel Leidenschaft'), (SELECT id FROM PersonalityType WHERE type_name = 'Surrealismus'), 2),
((SELECT id FROM Answer WHERE text = 'Opulent und eindrucksvoll, mit viel Leidenschaft'), (SELECT id FROM PersonalityType WHERE type_name = 'Kubismus'), 4),
((SELECT id FROM Answer WHERE text = 'Opulent und eindrucksvoll, mit viel Leidenschaft'), (SELECT id FROM PersonalityType WHERE type_name = 'Barock'), 10),
((SELECT id FROM Answer WHERE text = 'Opulent und eindrucksvoll, mit viel Leidenschaft'), (SELECT id FROM PersonalityType WHERE type_name = 'Renaissance'), 2);

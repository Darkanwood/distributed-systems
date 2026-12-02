-module(maxItm).
-export([maxitem/1, maxitem/2]).

%Funktion 1 
maxitem([]) ->
    io:format("Wert: ~p~n", [0]),
    0;   
  
maxitem([H | T]) ->
    io:format("Tail: ~p, Head: ~p~n", [T,H]),
    maxitem(T, H).
    

% HIlfsfunktion

%Funktion 2
maxitem([], Max) ->
    io:format("Wert: ~p~n", [Max]),
    Max;
    


maxitem([H | T], Max) when H > Max ->
    io:format("Head: ~p, Tail: ~p~n", [H,T]),
    maxitem(T,H);
    


maxitem([ _ | T], Max) ->
    io:format("Tail: ~p, Max: ~p~n", [T,Max]),
    maxitem(T, Max).
        

-module(ex7).
-export([convert/2]).


convert(Amount, inch) ->
    {cm, Amount * 2.54};

convert(Amount, cm) ->
    {inch, Amount / 2.54}.
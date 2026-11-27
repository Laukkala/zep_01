/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */


package com.teragrep.zep_01.interpreter;

import jakarta.json.Json;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Returns the given statement after a delay. Delay can be configured via {@link Properties} with key "delay"
 */
public class DelayedEchoInterpreter extends Interpreter {

  private final EchoInterpreter interpreter;
  private final String delay;
  private final AtomicBoolean canceled;
  public DelayedEchoInterpreter(Properties properties) {
    super(properties);
    this.interpreter = new EchoInterpreter(properties);
    this.delay = properties.get("delay").toString();
    this.canceled = new AtomicBoolean(false);
  }

  @Override
  public void open() throws InterpreterException {
    interpreter.open();
  }

  @Override
  public void close() throws InterpreterException {
    interpreter.close();
  }

  @Override
  public InterpreterResult interpret(String st, InterpreterContext context) throws InterpreterException {
      try {
          Thread.sleep(Long.parseLong(delay));
      } catch (InterruptedException interruptedException) {
          throw new InterpreterException("Delay interrupted!",interruptedException);
      } catch (NumberFormatException numberFormatException) {
        throw new InterpreterException("Misconfigured delay! Expected an integer value, but was: "+delay);
      }
      final InterpreterResult rv;
      if(!canceled.get()){
        rv = interpreter.interpret(st,context);
      }
      else {
        rv = new InterpreterResult(InterpreterResult.Code.ERROR,"Interpreter execution was canceled!");
      }
      return rv;
  }

  @Override
  public void cancel(InterpreterContext context) throws InterpreterException {
      canceled.set(true);
      interpreter.cancel(context);
  }

  @Override
  public FormType getFormType() {
    return FormType.NATIVE;
  }

  @Override
  public int getProgress(InterpreterContext context) {
    return 0;
  }

  @Override
  public String formatDataset(final String noteId, final String paragraphId, final String options) {
    return Json.createObjectBuilder().add("data","consider yourself reformatted").add("type",InterpreterResult.Type.TEXT.label).build().toString();
  }
}
